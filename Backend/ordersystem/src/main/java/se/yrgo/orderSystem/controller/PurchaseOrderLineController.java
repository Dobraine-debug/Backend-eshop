package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.PurchaseOrderLineDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;
import se.yrgo.orderSystem.service.PurchaseOrderLineService;
import se.yrgo.orderSystem.service.PurchaseOrderService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
public class PurchaseOrderLineController {
    private final PurchaseOrderLineService lineService;

    public PurchaseOrderLineController(PurchaseOrderLineService lineService) {
        this.lineService = lineService;
    }

    @PostMapping("/purchase-order-lines")
    public ResponseEntity<PurchaseOrderLineDto> createPurchaseOrderLine(@RequestParam Long purchaseOrderId,
                                                                        @RequestParam Long articleId,
                                                                        @RequestParam int quantity) {
        try {
            PurchaseOrderLineDto response = lineService.createPurchaseOrderLine(purchaseOrderId, articleId, quantity);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/purchase-order-lines/{id}")
    public ResponseEntity<PurchaseOrderLineDto> getById(@PathVariable Long id) {
        try {
            PurchaseOrderLineDto response = lineService.getById(id);
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/purchase-order-lines/quantities")
    public ResponseEntity<List<ArticleQuantityDto>> quantityProjection() {
        List<ArticleQuantityDto> articles = lineService.getTotalQuantitiesPerArticle();
        return ResponseEntity.ok(articles);
    }

    @GetMapping("/purchase-order-lines/quantities/{articleId}")
    public ResponseEntity<Long> totalQuantityForAnArticle(@PathVariable Long articleId) {
        Long totalQuantity = lineService.getTotalQuantitiesForAnArticle(articleId);
        return ResponseEntity.ok(totalQuantity);
    }
}
