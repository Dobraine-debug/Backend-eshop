package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.controller.SalesOrderController;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.dto.SalesOrderDto;
import se.yrgo.orderSystem.dto.SalesOrderSummaryDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SalesOrderService {
    SalesOrderDto createSalesOrder(SalesOrderController.CreateSalesOrderRequest request);
    List<SalesOrderSummaryDto> getAll();
    SalesOrderDto getById(Long id);
    List<SalesOrderSummaryDto> getByCustomerId(Long id);
    List<SalesOrderSummaryDto> getByOrderDate(LocalDate date);
    int updateStatus(OrderStatus status, Long id);
}
