package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.data.ArticleQuantityProjection;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.PurchaseOrderLineDto;

import java.util.List;
import java.util.Optional;

public interface PurchaseOrderLineService {
    PurchaseOrderLineDto createPurchaseOrderLine(Long purchaseOrderId,
                                                 Long articleId,
                                                 int quantity);
    PurchaseOrderLineDto getById(Long id);
    List<ArticleQuantityDto> getTotalQuantitiesPerArticle();
    Long getTotalQuantitiesForAnArticle(Long articleId);
}
