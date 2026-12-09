package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.data.ArticleQuantityProjection;
import se.yrgo.orderSystem.domain.SalesOrderLine;
import java.util.Optional;
import java.util.List;

public interface SalesOrderLineService {
    SalesOrderLine createSalesOrderLine(SalesOrderLine salesOrderLine);
    Optional<SalesOrderLine> getById(Long id);
    Long getTotalQuantitiesForAnArticle(Long articleId);
    List<ArticleQuantityProjection> getTotalQuantitiesPerArticle();
}
