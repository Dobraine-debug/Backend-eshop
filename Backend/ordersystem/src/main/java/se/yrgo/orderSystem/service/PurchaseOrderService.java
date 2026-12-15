package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.controller.PurchaseOrderController;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.dto.PurchaseOrderDto;
import se.yrgo.orderSystem.dto.PurchaseOrderSummaryDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PurchaseOrderService {
    PurchaseOrderDto createPurchaseOrder(PurchaseOrderController.CreatePurchaseOrderRequest request);
    List<PurchaseOrderSummaryDto> getAll();
    PurchaseOrderDto getById(Long id);
    List<PurchaseOrderSummaryDto> getByEmployeeId(Long employeeId);
    List<PurchaseOrderSummaryDto> getBySupplierId(Long supplierId);
    List<PurchaseOrderSummaryDto> getByOrderDate(LocalDate date);
    int updateStatus(OrderStatus status, Long id);
}
