package se.yrgo.orderSystem.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.domain.SalesOrderLine;

import java.util.List;

public interface SalesOrderLineRepository extends JpaRepository<SalesOrderLine, Long> {
    @Query("SELECT SUM(s.quantity) FROM SalesOrderLine s WHERE s.articleId = :articleId")
    Long findTotalQuantitiesForAnArticle(@Param("articleId") Long articleId);

    @Query("SELECT s.articleId AS articleId, SUM(s.quantity) AS totalQuantity FROM SalesOrderLine  s GROUP BY s.articleId")
    List<ArticleQuantityProjection> findTotalQuantitiesPerArticle();

    List<SalesOrderLine> findAllBySalesOrder(SalesOrder salesOrder);

    List<SalesOrderLine> findAllBySalesOrder_Id(Long salesOrderId);
}
