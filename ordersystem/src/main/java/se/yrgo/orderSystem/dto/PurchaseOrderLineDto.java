package se.yrgo.orderSystem.dto;

import java.math.BigDecimal;

public class PurchaseOrderLineDto {
    private Long id;
    private Long articleId;
    private int quantity;
    private BigDecimal unitPrice;

    public PurchaseOrderLineDto() {
    }

    public PurchaseOrderLineDto(Long id, Long articleId, int quantity, BigDecimal unitPrice) {
        this.id = id;
        this.articleId = articleId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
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

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}
