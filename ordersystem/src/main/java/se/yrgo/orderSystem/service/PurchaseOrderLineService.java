package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.data.ArticleQuantityProjection;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;

import java.util.List;
import java.util.Optional;

public interface PurchaseOrderLineService {
    PurchaseOrderLine createPurchaseOrderLine(PurchaseOrderLine purchaseOrderLine);
    Optional<PurchaseOrderLine> getById(Long id);
    Long getTotalQuantitiesForAnArticle(Long articleId);
    List<ArticleQuantityProjection> getTotalQuantitiesPerArticle();
}
