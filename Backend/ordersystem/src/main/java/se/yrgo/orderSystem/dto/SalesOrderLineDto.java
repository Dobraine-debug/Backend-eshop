package se.yrgo.orderSystem.dto;

import java.math.BigDecimal;

public class SalesOrderLineDto {
    private Long id;
    private Long articleId;
    private int quantity;
    private String name;
    private BigDecimal unitPrice;

    public SalesOrderLineDto() {}

    public SalesOrderLineDto(Long id, Long articleId, int quantity, String name, BigDecimal unitPrice) {
        this.id = id;
        this.articleId = articleId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.name = name;
    }

    public Long getId() {
        return id;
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
