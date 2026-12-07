package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SalesOrderService {
    SalesOrder createSalesOrder(SalesOrder salesOrder);
    List<SalesOrder> getAll();
    Optional<SalesOrder> getById(Long id);
    List<SalesOrder> getByCustomerId(Long id);
    List<SalesOrder> getByOrderDate(LocalDate date);
    int updateStatus(OrderStatus status, Long id);
}
