package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.data.SalesOrderLineRepository;
import se.yrgo.orderSystem.data.SalesOrderRepository;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.domain.SalesOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.SalesOrderLineDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class SalesOrderLineServiceImpl implements SalesOrderLineService {
    private final SalesOrderLineRepository lineRepository;
    private final SalesOrderRepository orderRepository;

    public SalesOrderLineServiceImpl(SalesOrderLineRepository lineRepository, SalesOrderRepository orderRepository) {
        this.lineRepository = lineRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public SalesOrderLineDto createSalesOrderLine(Long salesOrderId, Long articleId, int quantity) throws NotFoundException, IllegalArgumentException {
        Optional<SalesOrder> maybeSalesOrder = orderRepository.findById(salesOrderId);
        if (maybeSalesOrder.isEmpty()) {
            throw new NotFoundException("Order " + salesOrderId + " not found.");
        }

        SalesOrder order = maybeSalesOrder.get();

        // TODO: Check that the article exists
        if (articleId == null) {
            throw new NotFoundException("Product " + articleId + " not found.");
        }

        // Check that quantity is not zero or less
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity cannot be zero or less.");
        }

        SalesOrderLine orderLine = new SalesOrderLine();
        orderLine.setSalesOrder(order);
        orderLine.setArticleId(articleId);
        orderLine.setQuantity(quantity);

        SalesOrderLine savedSalesOrderLine = lineRepository.save(orderLine);

        // Connect both sides of the relationship
        order.addSalesOrderLine(savedSalesOrderLine);

        // TODO: get the unit price from warehouse service
        // orderLine.setUnitPrice();

        // TODO: calculate and update the order total
        BigDecimal articleUnitPrice = new BigDecimal(orderLine.getQuantity());
        BigDecimal linePrice = orderLine.getUnitPrice().multiply(articleUnitPrice);
        order.setTotalPrice(order.getTotalPrice().add(linePrice));
        // Save the updated order
        orderRepository.save(order);

        SalesOrderLineDto dto = new SalesOrderLineDto(
                savedSalesOrderLine.getId(),
                savedSalesOrderLine.getArticleId(),
                savedSalesOrderLine.getQuantity(),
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
