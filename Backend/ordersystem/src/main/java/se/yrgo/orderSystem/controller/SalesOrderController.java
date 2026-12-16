package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.dto.SalesOrderDto;
import se.yrgo.orderSystem.dto.SalesOrderSummaryDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;
import se.yrgo.orderSystem.service.SalesOrderService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class SalesOrderController {
    private final SalesOrderService salesOrderService;

    public SalesOrderController(SalesOrderService salesOrderService) {
        this.salesOrderService = salesOrderService;
    }

    public record OrderLineRequest(Long articleId, int quantity, String name) {}
    public record CreateSalesOrderRequest(Long customerId, List<SalesOrderController.OrderLineRequest> orderLines) {}

    @PostMapping(value = "/sales-orders")
    public ResponseEntity<SalesOrderDto> createSalesOrder(@RequestBody CreateSalesOrderRequest request) {

        try {
            SalesOrderDto response = salesOrderService.createSalesOrder(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/sales-orders")
    public ResponseEntity<List<SalesOrderSummaryDto>> getAllSalesOrders() {
        List<SalesOrderSummaryDto> orderList = salesOrderService.getAll();
        return ResponseEntity.ok(orderList);
    }

    @GetMapping("/sales-orders/{id}")
    public ResponseEntity<SalesOrderDto> getById(@PathVariable Long id) {
        try {
            SalesOrderDto response = salesOrderService.getById(id);
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(value = "/sales-orders", params = "customerId")
    public ResponseEntity<List<SalesOrderSummaryDto>> getByCustomerId(@RequestParam Long customerId) {
        List<SalesOrderSummaryDto> response = salesOrderService.getByCustomerId(customerId);
        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/sales-orders", params = "date")
    public ResponseEntity<List<SalesOrderSummaryDto>> getByOrderDate(@RequestParam LocalDate date) {
        List<SalesOrderSummaryDto> response = salesOrderService.getByOrderDate(date);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/sales-orders/{id}/status")
    public ResponseEntity<String> updateStatus(@RequestParam OrderStatus status, @PathVariable Long id) {
        try {
            int updated = salesOrderService.updateStatus(status, id);
            return ResponseEntity.ok(updated + " orders updated");
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
