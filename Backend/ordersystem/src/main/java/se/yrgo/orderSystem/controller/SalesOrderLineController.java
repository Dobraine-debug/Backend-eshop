package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.domain.SalesOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.SalesOrderLineDto;
import se.yrgo.orderSystem.service.SalesOrderLineService;
import se.yrgo.orderSystem.service.SalesOrderService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
public class SalesOrderLineController {
    private final SalesOrderLineService lineService;
    private final SalesOrderService orderService;

    public SalesOrderLineController(SalesOrderLineService lineService, SalesOrderService orderService) {
        this.lineService = lineService;
        this.orderService = orderService;
    }

    @PostMapping("/sales-order-lines")
    public ResponseEntity<SalesOrderLineDto> createSalesOrderLine(@RequestParam Long salesOrderId,
                                                                  @RequestParam Long articleId,
                                                                  @RequestParam int quantity) {

        Optional<SalesOrder> maybeSalesOrder = orderService.getById(salesOrderId);

        if (maybeSalesOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        SalesOrder salesOrder = maybeSalesOrder.get();

        SalesOrderLine line = new SalesOrderLine();
        line.setArticleId(articleId);
        line.setQuantity(quantity);
        // The price is set in the OrderLineService by calling Warehouse service.

        // Connect both sides of the relationship
        salesOrder.addSalesOrderLine(line);

        // Save the new order line
        SalesOrderLine savedLine = lineService.createSalesOrderLine(line);

        // Calculate and update order total
        BigDecimal articleUnitPrice = new BigDecimal(line.getQuantity());
        BigDecimal linePrice = line.getUnitPrice().multiply(articleUnitPrice);
        salesOrder.setTotalPrice(salesOrder.getTotalPrice().add(linePrice));

        // Save the updated order
        orderService.createSalesOrder(salesOrder);

        SalesOrderLineDto response = new SalesOrderLineDto(
                savedLine.getId(),
                savedLine.getArticleId(),
                savedLine.getQuantity(),
                savedLine.getUnitPrice());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/sales-order-lines/{id}")
    public ResponseEntity<SalesOrderLineDto> getById(@PathVariable Long id) {
        Optional<SalesOrderLine> maybeOrderLine = lineService.getById(id);

        if (maybeOrderLine.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        SalesOrderLine salesLine = maybeOrderLine.get();

        SalesOrderLineDto response = new SalesOrderLineDto(
                salesLine.getId(),
                salesLine.getArticleId(),
                salesLine.getQuantity(),
                salesLine.getUnitPrice());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/sales-order-lines/quantities")
    public ResponseEntity<List<ArticleQuantityDto>> quantityProjection() {
        List<ArticleQuantityDto> articles = lineService.getTotalQuantitiesPerArticle()
                .stream()
                .map(article -> new ArticleQuantityDto(
                        article.getArticleId(),
                        article.getTotalQuantity())).toList();

        return ResponseEntity.ok(articles);
    }

    @GetMapping("/sales-order-lines/quantities/{articleId}")
    public ResponseEntity<Long> totalQuantityForAnArticle(@PathVariable Long articleId) {
        Long totalQuantity = lineService.getTotalQuantitiesForAnArticle(articleId);

        if (totalQuantity == null) {
            return ResponseEntity.ok(0L);
        }

        return ResponseEntity.ok(totalQuantity);
    }
}
