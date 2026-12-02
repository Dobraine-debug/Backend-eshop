package se.yrgo.orderSystem.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class SalesOrderLine {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sales_order")
    @JsonIgnore
    private SalesOrder salesOrder;

    private Long articleId;
    private int quantity;

    public SalesOrderLine() {
    }

    public SalesOrderLine(Long articleId, int quantity) {
        this.articleId = articleId;
        this.quantity = quantity;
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

    public void setSalesOrder(SalesOrder salesOrder) {
        this.salesOrder = salesOrder;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
