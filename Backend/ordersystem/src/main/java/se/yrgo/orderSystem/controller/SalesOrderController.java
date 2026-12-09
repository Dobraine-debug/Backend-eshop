package se.yrgo.orderSystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.dto.SalesOrderDto;
import se.yrgo.orderSystem.dto.SalesOrderSummaryDto;
import se.yrgo.orderSystem.service.SalesOrderService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class SalesOrderController {
    private SalesOrderService salesOrderService;

    public SalesOrderController(SalesOrderService salesOrderService) {
        this.salesOrderService = salesOrderService;
    }

    @PostMapping(value = "/sales-orders", params = "customerId")
    public ResponseEntity<SalesOrderDto> createSalesOrder(@RequestParam Long customerId) {

        SalesOrder order = new SalesOrder();

        // Set the dates automatically by the system
        LocalDate orderDate = LocalDate.now();
        LocalDate eta = orderDate.plusDays(7);

        // The total price is accumulated by each order line, that adds itself to the order.
        order.setTotalPrice(BigDecimal.ZERO);
        order.setCustomerId(customerId);
        order.setOrderDate(orderDate);
        order.setEta(eta);
        order.setStatus(OrderStatus.ORDERED);

        SalesOrder savedOrder = salesOrderService.createSalesOrder(order);

        SalesOrderDto response = new SalesOrderDto(
                savedOrder.getId(),
                savedOrder.getCustomerId(),
                savedOrder.getOrderDate(),
                savedOrder.getEta(),
                savedOrder.getTotalPrice(),
                savedOrder.getStatus(),
                new ArrayList<>()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/sales-orders")
    public ResponseEntity<List<SalesOrderSummaryDto>> getAllSalesOrders() {

        // Use summary Dto to not get details (line list)
        List<SalesOrderSummaryDto> orderList = salesOrderService.getAll()
                .stream()
                .map(order -> new SalesOrderSummaryDto(
                        order.getId(),
                        order.getCustomerId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus())).toList();

        return ResponseEntity.ok(orderList);
    }

    @GetMapping("/sales-orders/{id}")
    public ResponseEntity<SalesOrderDto> getById(@PathVariable Long id) {
        Optional<SalesOrder> maybeOrder = salesOrderService.getById(id);
        if (maybeOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        SalesOrder order = maybeOrder.get();

        SalesOrderDto response = new SalesOrderDto(
                order.getId(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getEta(),
                order.getTotalPrice(),
                order.getStatus(),
                order.getSalesOrderLineList()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/sales-orders", params = "customerId")
    public ResponseEntity<List<SalesOrderSummaryDto>> getByCustomerId(@RequestParam Long customerId) {
        List<SalesOrder> orderList = salesOrderService.getByCustomerId(customerId);

        // Use summary dto to not get details (line l ist)
        List<SalesOrderSummaryDto> response = orderList.stream()
                .map(order -> new SalesOrderSummaryDto(
                        order.getId(),
                        order.getCustomerId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus())).toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/sales-orders", params = "date")
    public ResponseEntity<List<SalesOrderSummaryDto>> getByOrderDate(@RequestParam LocalDate date) {
        List<SalesOrder> orderList = salesOrderService.getByOrderDate(date);

        List<SalesOrderSummaryDto> response = orderList.stream()
                .map(order -> new SalesOrderSummaryDto(
                        order.getId(),
                        order.getCustomerId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus())).toList();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/sales-orders/{id}/status")
    public ResponseEntity<String> updateStatus(@RequestParam OrderStatus status, @PathVariable Long id) {
        Optional<SalesOrder> maybeOrder = salesOrderService.getById(id);

        if (maybeOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        int updated = salesOrderService.updateStatus(status, id);

        return ResponseEntity.ok(updated + " orders updated.");
    }
}
