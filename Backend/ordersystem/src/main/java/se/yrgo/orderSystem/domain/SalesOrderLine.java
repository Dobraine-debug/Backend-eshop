package se.yrgo.orderSystem.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class SalesOrderLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sales_order")
    @JsonIgnore
    private SalesOrder salesOrder;

    private Long articleId;
    private int quantity;
    private String name;
    private BigDecimal unitPrice = BigDecimal.ZERO;

    public SalesOrderLine() {
    }

    public SalesOrderLine(Long articleId, int quantity, BigDecimal unitPrice, String name) {
        this.articleId = articleId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public SalesOrder getSalesOrder() {
        return salesOrder;
    }

    public Long getArticleId() {
        return articleId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public String getName(){ return name;}

    public void setSalesOrder(SalesOrder salesOrder) {
        this.salesOrder = salesOrder;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setName(String name) { this.name = name;}
}
