package se.yrgo.store.controllers.orderdtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SalesOrderDto {
    private Long id;
    private Long customerId;
    private LocalDate orderDate;
    private LocalDate eta;
    private BigDecimal totalPrice;
    private OrderStatus status;
    private List<SalesOrderLine> salesOrderLineList;

    public SalesOrderDto() {}

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public LocalDate getEta() {
        return eta;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<SalesOrderLine> getSalesOrderLineList() {
        return salesOrderLineList;
    }
    
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public void setEta(LocalDate eta) {
        this.eta = eta;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setSalesOrderLineList(List<SalesOrderLine> salesOrderLineList) {
        this.salesOrderLineList = salesOrderLineList;
    }
}
