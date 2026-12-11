package se.yrgo.orderSystem.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.data.ArticleQuantityProjection;
import se.yrgo.orderSystem.data.PurchaseOrderLineRepository;
import se.yrgo.orderSystem.data.PurchaseOrderRepository;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.PurchaseOrderDto;
import se.yrgo.orderSystem.dto.PurchaseOrderLineDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderLineServiceImpl implements PurchaseOrderLineService {

    private final PurchaseOrderLineRepository lineRepository;
    private final PurchaseOrderRepository orderRepository;

    public PurchaseOrderLineServiceImpl(PurchaseOrderLineRepository lineRepository, PurchaseOrderRepository orderRepository) {
        this.lineRepository = lineRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public PurchaseOrderLineDto createPurchaseOrderLine(Long purchaseOrderId,
                                                        Long articleId,
                                                        int quantity) throws NotFoundException {
        Optional<PurchaseOrder> maybeOrder = orderRepository.findById(purchaseOrderId);
        if (maybeOrder.isEmpty()) {
            throw new NotFoundException("Order " + purchaseOrderId + " not found!");
        }
        PurchaseOrder order = maybeOrder.get();

        // Check that the article exists.
        // Optional<Article> maybeArticle = service.getById(articleId)
        if (articleId == null) {
            throw new NotFoundException("Article " + articleId + " not found!");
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
