package se.yrgo.store.controllers.ordercontrollers;

public class PurchaseOrderLine {
    private Long id;
    private Long purchaseOrderid;
    private Long articleId;
    private int quantity;

    public PurchaseOrderLine() {}

    public PurchaseOrderLine(Long purchaseOrderid, Long articleId, int quantity) {
        this.purchaseOrderid = purchaseOrderid;
        this.articleId = articleId;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public Long getPurchaseOrderid() {
        return purchaseOrderid;
    }

    public Long getArticleId() {
        return articleId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPurchaseOrderid(Long purchaseOrderid) {
        this.purchaseOrderid = purchaseOrderid;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
