package se.yrgo.orderSystem.dto;

public class PurchaseOrderLineDto {
    private Long id;
    private Long articleId;
    private int quantity;

    public PurchaseOrderLineDto() {
    }

    public PurchaseOrderLineDto(Long id, Long articleId, int quantity) {
        this.id = id;
        this.articleId = articleId;
        this.quantity = quantity;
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
}
