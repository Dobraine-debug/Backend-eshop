package se.yrgo.orderSystem.dto;

import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrderLine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SalesOrderSummaryDto {
    private Long id;
    private Long customerId;
    private LocalDate orderDate;
    private LocalDate eta;
    private BigDecimal totalPrice;
    private OrderStatus status;
    private List<SalesOrderLine> orderLine;

    public SalesOrderSummaryDto() {}

    public SalesOrderSummaryDto(Long id, Long customerId, LocalDate orderDate, LocalDate eta, BigDecimal totalPrice, OrderStatus status,
    List<SalesOrderLine> orderLine) {
        this.id = id;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.eta = eta;
        this.totalPrice = totalPrice;
        this.status = status;
        this.orderLine = orderLine;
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

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<SalesOrderLine> getOrderLine(){return orderLine;}

    public void setId(Long id) {
        this.id = id;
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

    public void setOrderLine(List<SalesOrderLine> orderLine) { this.orderLine = orderLine;}
}
