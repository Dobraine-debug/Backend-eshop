package se.yrgo.orderSystem.dto;

import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;
import se.yrgo.orderSystem.domain.Supplier;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class PurchaseOrderDto {
    private Long id;
    private Supplier supplier;
    private LocalDate orderDate;
    private LocalDate eta;
    private BigDecimal totalPrice;
    private OrderStatus status;

    private List<PurchaseOrderLine> purchaseOrderLineList;

    public PurchaseOrderDto() {
    }

    public PurchaseOrderDto(Long id, Supplier supplier, LocalDate orderDate, LocalDate eta, BigDecimal totalPrice, OrderStatus status, List<PurchaseOrderLine> purchaseOrderLineList) {
        this.id = id;
        this.supplier = supplier;
        this.orderDate = orderDate;
        this.eta = eta;
        this.totalPrice = totalPrice;
        this.status = status;
        this.purchaseOrderLineList = purchaseOrderLineList;
    }

    public Long getId() {
        return id;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public LocalDate getEta() {
        return eta;
    }

    public List<PurchaseOrderLine> getPurchaseOrderLineList() {
        return purchaseOrderLineList;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setEta(LocalDate eta) {
        this.eta = eta;
    }

    public void setPurchaseOrderLineList(List<PurchaseOrderLine> purchaseOrderLineList) {
        this.purchaseOrderLineList = purchaseOrderLineList;
    }
}
