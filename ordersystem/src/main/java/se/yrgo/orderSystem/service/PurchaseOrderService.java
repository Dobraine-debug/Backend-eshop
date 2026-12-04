package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.PurchaseOrder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PurchaseOrderService {
    PurchaseOrder createPurchaseOrder(PurchaseOrder purchaseOrder);
    List<PurchaseOrder> getAll();
    Optional<PurchaseOrder> getById(Long id);
    List<PurchaseOrder> getByEmployeeId(Long employeeId);
    List<PurchaseOrder> getBySupplierId(Long supplierId);
    List<PurchaseOrder> getByOrderDate(LocalDate date);
    int updateStatus(OrderStatus status, Long id);
}
