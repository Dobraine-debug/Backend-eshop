package se.yrgo.orderSystem.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.orderSystem.data.PurchaseOrderLineRepository;
import se.yrgo.orderSystem.data.PurchaseOrderRepository;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.PurchaseOrderLineDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderLineServiceImpl implements PurchaseOrderLineService {
    private final PurchaseOrderLineRepository lineRepository;
    private final PurchaseOrderRepository orderRepository;
    private final RestClient warehouseClient = RestClient.create("http://host.docker.internal:8090");

    public PurchaseOrderLineServiceImpl(PurchaseOrderLineRepository lineRepository, PurchaseOrderRepository orderRepository) {
        this.lineRepository = lineRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public PurchaseOrderLineDto createPurchaseOrderLine(Long purchaseOrderId,
                                                        Long articleId,
                                                        int quantity) throws NotFoundException, IllegalArgumentException, ResponseStatusException {

        // Validate the order
        Optional<PurchaseOrder> maybeOrder = orderRepository.findById(purchaseOrderId);
        if (maybeOrder.isEmpty()) {
            throw new NotFoundException("Order " + purchaseOrderId + " not found!");
        }
        PurchaseOrder order = maybeOrder.get();

        // Contact warehouse for the article, check that the service works and that the product exists
        try {
            warehouseClient.get()
                    .uri("/warehouse/product/{product}", articleId)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound | HttpServerErrorException.InternalServerError e) {
            throw new NotFoundException("Product " + articleId + " not found");
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Warehouse service is not available");
        }

        // Validate quantity
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be zero or less");
        }

        PurchaseOrderLine orderLine = new PurchaseOrderLine();
        orderLine.setArticleId(articleId);
        orderLine.setQuantity(quantity);
        orderLine.setPurchaseOrder(order);

        PurchaseOrderLine savedOrderLine = lineRepository.save(orderLine);

        order.addPurchaseOrderLine(savedOrderLine);

        PurchaseOrderLineDto dto = new PurchaseOrderLineDto(
                savedOrderLine.getId(),
                savedOrderLine.getArticleId(),
                savedOrderLine.getQuantity()
        );

        return dto;
    }

    @Override
    public PurchaseOrderLineDto getById(Long id) throws NotFoundException {
        Optional<PurchaseOrderLine> maybeOrderLine = lineRepository.findById(id);
        if (maybeOrderLine.isEmpty()) {
            throw new NotFoundException("OrderLine " + id + " not found.");
        }
        PurchaseOrderLine orderLine = maybeOrderLine.get();

        PurchaseOrderLineDto dto = new PurchaseOrderLineDto(
                orderLine.getId(),
                orderLine.getArticleId(),
                orderLine.getQuantity());

        return dto;
    }

    @Override
    public List<ArticleQuantityDto> getTotalQuantitiesPerArticle() {
        return lineRepository.findTotalQuantitiesPerArticle()
                .stream()
                .map(article -> new ArticleQuantityDto(
                        article.getArticleId(),
                        article.getTotalQuantity())).toList();
    }

    @Override
    public Long getTotalQuantitiesForAnArticle(Long articleId) {
        Long quantity = lineRepository.findTotalQuantitiesForAnArticle(articleId);
        if (quantity == null) {
            return 0L;
        }
        return quantity;
    }
}
