package se.yrgo.orderSystem.controller;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.domain.SalesOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.SalesOrderLineDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;
import se.yrgo.orderSystem.service.SalesOrderLineService;
import se.yrgo.orderSystem.service.SalesOrderService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
public class SalesOrderLineController {
    private final SalesOrderLineService lineService;

    public SalesOrderLineController(SalesOrderLineService lineService) {
        this.lineService = lineService;
    }

    @PostMapping("/sales-order-lines")
    public ResponseEntity<SalesOrderLineDto> createSalesOrderLine(@RequestParam Long salesOrderId,
                                                                  @RequestParam Long articleId,
                                                                  @RequestParam int quantity) {

        try {
            SalesOrderLineDto response = lineService.createSalesOrderLine(salesOrderId, articleId, quantity);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/sales-order-lines/{id}")
    public ResponseEntity<SalesOrderLineDto> getById(@PathVariable Long id) {
        try {
            SalesOrderLineDto response = lineService.getById(id);
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/sales-order-lines/quantities/{articleId}")
    public ResponseEntity<Long> totalQuantityForAnArticle(@PathVariable Long articleId) {
        Long totalQuantity = lineService.getTotalQuantitiesForAnArticle(articleId);
        return ResponseEntity.ok(totalQuantity);
    }

    @GetMapping("/sales-order-lines/quantities")
    public ResponseEntity<List<ArticleQuantityDto>> quantityProjection() {
        List<ArticleQuantityDto> articles = lineService.getTotalQuantitiesPerArticle();
        return ResponseEntity.ok(articles);
    }
}
