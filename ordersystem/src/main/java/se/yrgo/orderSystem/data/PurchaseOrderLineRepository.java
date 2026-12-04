package se.yrgo.orderSystem.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;

import java.util.List;

public interface PurchaseOrderLineRepository extends JpaRepository<PurchaseOrderLine, Long> {
    @Query("SELECT SUM(p.quantity) FROM PurchaseOrderLine p WHERE p.articleId = :articleId ")
    Long findTotalQuantitiesForAnArticle(@Param("articleId") Long articleId);

    @Query("SELECT p.articleId AS articleId, SUM(p.quantity) AS totalQuantity FROM PurchaseOrderLine p GROUP BY p.articleId")
    List<ArticleQuantityProjection> findTotalQuantitiesPerArticle();
}
