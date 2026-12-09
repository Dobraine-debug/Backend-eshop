package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.PurchaseOrderDto;
import se.yrgo.orderSystem.dto.PurchaseOrderSummaryDto;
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

    @PostMapping(value = "/purchase-orders", params = {"employeeId", "supplierId"})
    public ResponseEntity<PurchaseOrderDto> createPurchaseOrder(@RequestParam Long employeeId,
                                                                @RequestParam Long supplierId) {

        // Check that the supplier exists
        Optional<Supplier> maybeSupplier = supplierService.getById(supplierId);
        if (maybeSupplier.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Supplier supplier = maybeSupplier.get();

        // Check that the employee exists
        // Optional<Employee> maybeEmployee = service.getById(employeeId)
        if (employeeId == null) {
            return ResponseEntity.notFound().build();
        }

        PurchaseOrder order = new PurchaseOrder();

        LocalDate orderDate = LocalDate.now();
        LocalDate eta = orderDate.plusDays(7);

        order.setEmployeeId(employeeId);
        order.setSupplier(supplier);
        order.setOrderDate(orderDate);
        order.setEta(eta);
        order.setStatus(OrderStatus.ORDERED);

        PurchaseOrder savedOrder = purchaseOrderService.createPurchaseOrder(order);

        PurchaseOrderDto response = new PurchaseOrderDto(
                savedOrder.getId(),
                savedOrder.getEmployeeId(),
                savedOrder.getSupplier().getId(),
                savedOrder.getOrderDate(),
                savedOrder.getEta(),
                savedOrder.getStatus(),
                new ArrayList<>()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/purchase-orders")
    public ResponseEntity<List<PurchaseOrderSummaryDto>> getAllPurchaseOrders() {

        // Use purchase order summary dto (don't show the details aka order lines)
        List<PurchaseOrderSummaryDto> orderList = purchaseOrderService.getAll()
                .stream()
                .map(order -> new PurchaseOrderSummaryDto(
                        order.getId(),
                        order.getEmployeeId(),
                        order.getSupplier().getId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getStatus())).toList();

        return ResponseEntity.ok(orderList);
    }

    @GetMapping("/purchase-orders/{id}")
    public ResponseEntity<PurchaseOrderDto> getById(@PathVariable Long id) {

        // Here we use the "normal" Dto to get even the details, i.e., lines
        Optional<PurchaseOrder> maybeOrder = purchaseOrderService.getById(id);
        if (maybeOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        PurchaseOrder order = maybeOrder.get();

        PurchaseOrderDto response = new PurchaseOrderDto(
                order.getId(),
                order.getEmployeeId(),
                order.getSupplier().getId(),
                order.getOrderDate(),
                order.getEta(),
                order.getStatus(),
                order.getPurchaseOrderLineList()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/purchase-orders", params = "employeeId")
    public ResponseEntity<List<PurchaseOrderSummaryDto>> getByEmployeeId(@RequestParam Long employeeId) {
        List<PurchaseOrder> orderList = purchaseOrderService.getByEmployeeId(employeeId);

        // use the summary dto, so no details (lines) as shown.
        List<PurchaseOrderSummaryDto> response = orderList.stream()
                .map(order -> new PurchaseOrderSummaryDto(
                        order.getId(),
                        order.getEmployeeId(),
                        order.getSupplier().getId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getStatus())).toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/purchase-orders", params = "supplierId")
    public ResponseEntity<List<PurchaseOrderSummaryDto>> getBySupplierId(@RequestParam Long supplierId) {
        List<PurchaseOrder> orderList = purchaseOrderService.getBySupplierId(supplierId);

        // use the summary dto, so no details (lines) as shown.
        List<PurchaseOrderSummaryDto> response = orderList.stream()
                .map(order -> new PurchaseOrderSummaryDto(
                        order.getId(),
                        order.getEmployeeId(),
                        order.getSupplier().getId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getStatus())).toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/purchase-orders", params = "date")
    public ResponseEntity<List<PurchaseOrderSummaryDto>> getByOrderDate(@RequestParam LocalDate date) {
        List<PurchaseOrder> orderList = purchaseOrderService.getByOrderDate(date);

        // use the summary dto, so no details (lines) as shown.
        List<PurchaseOrderSummaryDto> response = orderList.stream()
                .map(order -> new PurchaseOrderSummaryDto(
                        order.getId(),
                        order.getEmployeeId(),
                        order.getSupplier().getId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getStatus())).toList();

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
