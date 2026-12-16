package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.data.ArticleQuantityProjection;
import se.yrgo.orderSystem.domain.SalesOrderLine;
import se.yrgo.orderSystem.dto.ArticleQuantityDto;
import se.yrgo.orderSystem.dto.SalesOrderLineDto;

import java.util.Optional;
import java.util.List;

public interface SalesOrderLineService {
    SalesOrderLineDto createSalesOrderLine(Long orderId, Long articleId, int quantity, String name);
    SalesOrderLineDto getById(Long id);
    Long getTotalQuantitiesForAnArticle(Long articleId);
    List<ArticleQuantityDto> getTotalQuantitiesPerArticle();
}
