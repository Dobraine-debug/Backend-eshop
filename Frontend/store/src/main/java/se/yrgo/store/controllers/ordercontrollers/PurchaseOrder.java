package se.yrgo.store.controllers.ordercontrollers;

import java.time.LocalDate;
import java.util.List;

public class PurchaseOrder {
    private Long id;
    private Long employeeId;
    private Long supplierId;
    private LocalDate orderDate;
    private LocalDate eta;
    private OrderStatus status;
    private List<PurchaseOrderLine> purchaseOrderLineList;

    public PurchaseOrder() {}

    public PurchaseOrder(Long employeeId, Long supplierId, LocalDate orderDate, LocalDate eta, OrderStatus status, List<PurchaseOrderLine> purchaseOrderLineList) {
        this.employeeId = employeeId;
        this.supplierId = supplierId;
        this.orderDate = orderDate;
        this.eta = eta;
        this.status = status;
        this.purchaseOrderLineList = purchaseOrderLineList;
    }

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public LocalDate getEta() {
        return eta;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<PurchaseOrderLine> getPurchaseOrderLineList() {
        return purchaseOrderLineList;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public void setEta(LocalDate eta) {
        this.eta = eta;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setPurchaseOrderLineList(List<PurchaseOrderLine> purchaseOrderLineList) {
        this.purchaseOrderLineList = purchaseOrderLineList;
    }
}
