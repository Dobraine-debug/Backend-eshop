package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.PurchaseOrderLineDto;
import se.yrgo.orderSystem.service.PurchaseOrderLineService;
import se.yrgo.orderSystem.service.PurchaseOrderService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
public class PurchaseOrderLineController {
    private final PurchaseOrderLineService lineService;
    private final PurchaseOrderService orderService;

    public PurchaseOrderLineController(PurchaseOrderLineService lineService, PurchaseOrderService orderService) {
        this.lineService = lineService;
        this.orderService = orderService;
    }

    @PostMapping("/purchase-order-lines")
    public ResponseEntity<PurchaseOrderLineDto> createPurchaseOrderLine(@RequestParam Long purchaseOrderId,
                                                                        @RequestParam Long articleId,
                                                                        @RequestParam int quantity) {

        Optional<PurchaseOrder> maybePurchaseOrder = orderService.getById(purchaseOrderId);

        if (maybePurchaseOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        PurchaseOrder purchaseOrder = maybePurchaseOrder.get();

        PurchaseOrderLine line = new PurchaseOrderLine();
        line.setArticleId(articleId);
        line.setQuantity(quantity);
        // The price is set in the OrderlineService by calling Warehouse service.

        // Connect both sides of the relationship
        purchaseOrder.addPurchaseOrderLine(line);

        // Save the new order line
        PurchaseOrderLine savedLine = lineService.createPurchaseOrderLine(line);

        // Calculate and update order total
        BigDecimal articleUnitPrice = new BigDecimal(line.getQuantity());
        BigDecimal linePrice = line.getUnitPrice().multiply(articleUnitPrice);
        purchaseOrder.setTotalPrice(purchaseOrder.getTotalPrice().add(linePrice));

        // Save updated order
        orderService.createPurchaseOrder(purchaseOrder);

        PurchaseOrderLineDto response = new PurchaseOrderLineDto(
                savedLine.getId(),
                savedLine.getArticleId(),
                savedLine.getQuantity(),
                savedLine.getUnitPrice());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/purchase-order-lines/{id}")
    public ResponseEntity<PurchaseOrderLineDto> getById(@PathVariable Long id) {
        Optional<PurchaseOrderLine> maybeOrderLine = lineService.getById(id);

        if (maybeOrderLine.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        PurchaseOrderLine orderLine = maybeOrderLine.get();

        PurchaseOrderLineDto response = new PurchaseOrderLineDto(
                orderLine.getId(),
                orderLine.getArticleId(),
                orderLine.getQuantity(),
                orderLine.getUnitPrice()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/purchase-order-lines/quantities")
    public ResponseEntity<List<ArticleQuantityDto>> quantityProjection() {
        List<ArticleQuantityDto> articles = lineService.getTotalQuantitiesPerArticle()
                .stream()
                .map(article -> new ArticleQuantityDto(
                        article.getArticleId(),
                        article.getTotalQuantity())).toList();

        return ResponseEntity.ok(articles);
    }

    @GetMapping("/purchase-order-lines/quantities/{articleId}")
    public ResponseEntity<Long> totalQuantityForAnArticle(@PathVariable Long articleId) {
        Long totalQuantity = lineService.getTotalQuantitiesForAnArticle(articleId);

        if (totalQuantity == null) {
            return ResponseEntity.ok(0L);
        }

        return ResponseEntity.ok(totalQuantity);
    }
}
