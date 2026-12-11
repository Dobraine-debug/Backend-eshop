package se.yrgo.store.controllers.ordercontrollers;

public class OrderLineForm {
    Long articleId;
    int quantity;

    public OrderLineForm() {
    }

    public OrderLineForm(Long articleId, int quantity) {
        this.articleId = articleId;
        this.quantity = quantity;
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
}
