package se.yrgo.orderSystem.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class SalesOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;
    private LocalDate orderDate;
    private LocalDate eta;
    private BigDecimal totalPrice = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @OneToMany(mappedBy = "salesOrder", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SalesOrderLine> salesOrderLineList = new ArrayList<>();

    public SalesOrder() {
    }

    public SalesOrder(Long customerId, LocalDate orderDate, LocalDate eta, BigDecimal totalPrice) {
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.eta = eta;
        this.status = OrderStatus.ORDERED;
        this.totalPrice = totalPrice;
    }

    public void addSalesOrderLine(SalesOrderLine salesOrderLine) {
        this.salesOrderLineList.add(salesOrderLine);
        salesOrderLine.setSalesOrder(this);
    }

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

    public OrderStatus getStatus() {
        return status;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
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

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }
}
