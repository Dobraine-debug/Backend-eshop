package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.PurchaseOrderDto;
import se.yrgo.orderSystem.dto.PurchaseOrderSummaryDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;
import se.yrgo.orderSystem.service.PurchaseOrderLineService;
import se.yrgo.orderSystem.service.PurchaseOrderService;
import se.yrgo.orderSystem.service.SupplierService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class PurchaseOrderController {
    private PurchaseOrderService purchaseOrderService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }

    public record OrderLineRequest(Long articleId, int quantity) {}
    public record CreatePurchaseOrderRequest(Long employeeId, Long supplierId, List<OrderLineRequest> orderLines) {}

    @PostMapping(value = "/purchase-orders")
    public ResponseEntity<PurchaseOrderDto> createPurchaseOrder(@RequestBody CreatePurchaseOrderRequest request) {
        try {
            PurchaseOrderDto response = purchaseOrderService.createPurchaseOrder(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/purchase-orders")
    public ResponseEntity<List<PurchaseOrderSummaryDto>> getAllPurchaseOrders() {
        List<PurchaseOrderSummaryDto> orderList = purchaseOrderService.getAll();
        return ResponseEntity.ok(orderList);
    }

    @GetMapping("/purchase-orders/{id}")
    public ResponseEntity<PurchaseOrderDto> getById(@PathVariable Long id) {
        try {
            PurchaseOrderDto response = purchaseOrderService.getById(id);
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(value = "/purchase-orders", params = "employeeId")
    public ResponseEntity<List<PurchaseOrderSummaryDto>> getByEmployeeId(@RequestParam Long employeeId) {
        List<PurchaseOrderSummaryDto> orderList = purchaseOrderService.getByEmployeeId(employeeId);
        return ResponseEntity.ok(orderList);
    }

    @GetMapping(value = "/purchase-orders", params = "supplierId")
    public ResponseEntity<List<PurchaseOrderSummaryDto>> getBySupplierId(@RequestParam Long supplierId) {
        List<PurchaseOrderSummaryDto> orderList = purchaseOrderService.getBySupplierId(supplierId);
        return ResponseEntity.ok(orderList);
    }

    @GetMapping(value = "/purchase-orders", params = "date")
    public ResponseEntity<List<PurchaseOrderSummaryDto>> getByOrderDate(@RequestParam LocalDate date) {
        List<PurchaseOrderSummaryDto> orderList = purchaseOrderService.getByOrderDate(date);
        return ResponseEntity.ok(orderList);
    }

    @PutMapping("/purchase-orders/{id}/status")
    public ResponseEntity<String> updateStatus(@RequestParam OrderStatus status, @PathVariable Long id) {
        try {
            int updated = purchaseOrderService.updateStatus(status, id);
            return ResponseEntity.ok(updated + " orders updated.");
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
