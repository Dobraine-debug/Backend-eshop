package se.yrgo.orderSystem.dto;

public class ArticleQuantityDto {
    private Long articleId;
    private Long quantity;

    public ArticleQuantityDto() {}

    public ArticleQuantityDto(Long articleId, Long quantity) {
        this.articleId = articleId;
        this.quantity = quantity;
    }

    public Long getArticleId() {
        return articleId;
    }

    public Long getQuantity() {
        return quantity;
    }
}
