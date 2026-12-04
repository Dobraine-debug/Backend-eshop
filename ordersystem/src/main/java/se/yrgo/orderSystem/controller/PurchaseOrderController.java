package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.PurchaseOrderDto;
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
    private SupplierService supplierService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService, SupplierService supplierService) {
        this.purchaseOrderService = purchaseOrderService;
        this.supplierService = supplierService;
    }

    @PostMapping(value = "/purchase-orders", params = "supplierId")
    public ResponseEntity<PurchaseOrderDto> createPurchaseOrder(@RequestParam Long supplierId) {

        Optional<Supplier> maybeSupplier = supplierService.getById(supplierId);

        if (maybeSupplier.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Supplier supplier = maybeSupplier.get();

        PurchaseOrder order = new PurchaseOrder();

        LocalDate orderDate = LocalDate.now();
        LocalDate eta = orderDate.plusDays(7);

        order.setSupplier(supplier);
        order.setOrderDate(orderDate);
        order.setEta(eta);
        // The total price is accumulated by each order line, that adds itself to the order.
        order.setTotalPrice(BigDecimal.ZERO);
        order.setStatus(OrderStatus.ORDERED);

        PurchaseOrder savedOrder = purchaseOrderService.createPurchaseOrder(order);

        PurchaseOrderDto response = new PurchaseOrderDto(
                savedOrder.getId(),
                savedOrder.getSupplier(),
                savedOrder.getOrderDate(),
                savedOrder.getEta(),
                savedOrder.getTotalPrice(),
                savedOrder.getStatus(),
                new ArrayList<>()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/purchase-orders")
    public ResponseEntity<List<PurchaseOrderDto>> getAllPurchaseOrders() {
        List<PurchaseOrderDto> orderList = purchaseOrderService.getAll()
                .stream()
                .map(order -> new PurchaseOrderDto(
                        order.getId(),
                        order.getSupplier(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus(),
                        new ArrayList<>())).toList();

        return ResponseEntity.ok(orderList);
    }

    @GetMapping("/purchase-orders/{id}")
    public ResponseEntity<PurchaseOrderDto> getById(@PathVariable Long id) {
        Optional<PurchaseOrder> maybeOrder = purchaseOrderService.getById(id);
        if (maybeOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        PurchaseOrder order = maybeOrder.get();

        PurchaseOrderDto response = new PurchaseOrderDto(
                order.getId(),
                order.getSupplier(),
                order.getOrderDate(),
                order.getEta(),
                order.getTotalPrice(),
                order.getStatus(),
                order.getPurchaseOrderLineList()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/purchase-orders", params = "supplierId")
    public ResponseEntity<List<PurchaseOrderDto>> getBySupplierId(@RequestParam Long supplierId) {
        List<PurchaseOrder> orderList = purchaseOrderService.getBySupplierId(supplierId);

        List<PurchaseOrderDto> response = orderList.stream()
                .map(order -> new PurchaseOrderDto(
                        order.getId(),
                        order.getSupplier(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus(),
                        order.getPurchaseOrderLineList())).toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/purchase-orders", params = "date")
    public ResponseEntity<List<PurchaseOrderDto>> getByOrderDate(@RequestParam LocalDate date) {
        List<PurchaseOrder> orderList = purchaseOrderService.getByOrderDate(date);

        List<PurchaseOrderDto> response = orderList.stream()
                .map(order -> new PurchaseOrderDto(
                        order.getId(),
                        order.getSupplier(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus(),
                        order.getPurchaseOrderLineList())).toList();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/purchase-orders/{id}/status")
    public ResponseEntity<String> updateStatus(@RequestParam OrderStatus status, @PathVariable Long id) {
        Optional<PurchaseOrder> maybeOrder = purchaseOrderService.getById(id);

        if (maybeOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        int updated = purchaseOrderService.updateStatus(status, id);

        return ResponseEntity.ok(updated + " orders updated.");
    }
}
