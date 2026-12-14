package se.yrgo.store.controllers.ordercontrollers;

public class PurchaseOrderLine {
    private Long articleId;
    private int quantity;
    private Long id;

    public PurchaseOrderLine() {}

    public PurchaseOrderLine(Long articleId, int quantity, Long id) {
        this.articleId = articleId;
        this.quantity = quantity;
        this.id = id;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
