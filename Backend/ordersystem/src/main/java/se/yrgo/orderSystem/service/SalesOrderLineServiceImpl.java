package se.yrgo.orderSystem.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.orderSystem.data.SalesOrderLineRepository;
import se.yrgo.orderSystem.data.SalesOrderRepository;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.domain.SalesOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.ProductDto;
import se.yrgo.orderSystem.dto.SalesOrderLineDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class SalesOrderLineServiceImpl implements SalesOrderLineService {
    private final SalesOrderLineRepository lineRepository;
    private final SalesOrderRepository orderRepository;
    private final RestClient warehouseClient = RestClient.create("http://host.docker.internal:8090");

    public SalesOrderLineServiceImpl(SalesOrderLineRepository lineRepository, SalesOrderRepository orderRepository) {
        this.lineRepository = lineRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public SalesOrderLineDto createSalesOrderLine(Long salesOrderId, Long articleId, int quantity, String name) throws NotFoundException, IllegalArgumentException {
        Optional<SalesOrder> maybeSalesOrder = orderRepository.findById(salesOrderId);
        if (maybeSalesOrder.isEmpty()) {
            throw new NotFoundException("Order " + salesOrderId + " not found.");
        }

        SalesOrder order = maybeSalesOrder.get();
        ProductDto productDto;

        // Contact warehouse service and check that the article exists
        try {
            productDto = warehouseClient.get()
                    .uri("/warehouse/product/{product}", articleId)
                    .retrieve()
                    .body(ProductDto.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new NotFoundException("Product " + articleId + " not found.");
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Warehouse service is not available");
        }

        // Validate quantity
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be zero or less.");
        }

        double unitPrice = productDto.getPrice();

        SalesOrderLine orderLine = new SalesOrderLine();
        orderLine.setSalesOrder(order);
        orderLine.setArticleId(articleId);
        orderLine.setQuantity(quantity);
        orderLine.setName(name);
        orderLine.setUnitPrice(BigDecimal.valueOf(unitPrice));

        SalesOrderLine savedSalesOrderLine = lineRepository.save(orderLine);

        // Connect both sides of the relationship
        order.addSalesOrderLine(savedSalesOrderLine);

        // Calculate and update the order total
        BigDecimal articleQuantity = new BigDecimal(orderLine.getQuantity());
        BigDecimal totalLinePrice = orderLine.getUnitPrice().multiply(articleQuantity);
        order.setTotalPrice(order.getTotalPrice().add(totalLinePrice));
        // Save the updated order
        orderRepository.save(order);

        SalesOrderLineDto dto = new SalesOrderLineDto(
                savedSalesOrderLine.getId(),
                savedSalesOrderLine.getArticleId(),
                savedSalesOrderLine.getQuantity(),
                savedSalesOrderLine.getName(),
                savedSalesOrderLine.getUnitPrice());

        return dto;
    }

    @Override
    public SalesOrderLineDto getById(Long id) throws NotFoundException {
        Optional<SalesOrderLine> maybeOrderLine = lineRepository.findById(id);
        if (maybeOrderLine.isEmpty()) {
            throw new NotFoundException("Order line " + id + " not found.");
        }

        SalesOrderLine line = maybeOrderLine.get();
        SalesOrderLineDto dto = new SalesOrderLineDto(
                line.getId(),
                line.getArticleId(),
                line.getQuantity(),
                line.getName(),
                line.getUnitPrice());

        return dto;
    }

    @Override
    public Long getTotalQuantitiesForAnArticle(Long articleId) {
        Long totalQuantity = lineRepository.findTotalQuantitiesForAnArticle(articleId);
        if (totalQuantity == null) {
            return 0L;
        }

        return totalQuantity;
    }

    @Override
    public List<ArticleQuantityDto> getTotalQuantitiesPerArticle() {
        return lineRepository.findTotalQuantitiesPerArticle()
                .stream()
                .map(article -> new ArticleQuantityDto(
                        article.getArticleId(),
                        article.getTotalQuantity())).toList();
    }
}
