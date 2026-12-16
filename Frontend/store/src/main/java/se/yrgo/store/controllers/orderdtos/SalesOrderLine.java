package se.yrgo.store.controllers.orderdtos;

public class SalesOrderLine {
    private Long articleId;
    private int quantity;
    private String name;
    private Long id;

    public SalesOrderLine() {}

    public SalesOrderLine(Long articleId, int quantity, Long id, String name) {
        this.articleId = articleId;
        this.quantity = quantity;
        this.id = id;
        this.name = name;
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

    public String getName() { return name;}

    public void setName(String name) { this.name = name; }
}
