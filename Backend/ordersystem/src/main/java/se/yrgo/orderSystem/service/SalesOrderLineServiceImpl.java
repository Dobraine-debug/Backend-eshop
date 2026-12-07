package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.data.ArticleQuantityProjection;
import se.yrgo.orderSystem.data.SalesOrderLineRepository;
import se.yrgo.orderSystem.domain.SalesOrderLine;

import java.util.List;
import java.util.Optional;

@Service
public class SalesOrderLineServiceImpl implements SalesOrderLineService {
    private final SalesOrderLineRepository repository;

    public SalesOrderLineServiceImpl(SalesOrderLineRepository repository) {
        this.repository = repository;
    }

    @Override
    public SalesOrderLine createSalesOrderLine(SalesOrderLine salesOrderLine) {
        return repository.save(salesOrderLine);
    }

    @Override
    public Optional<SalesOrderLine> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Long getTotalQuantitiesForAnArticle(Long articleId) {
        return repository.findTotalQuantitiesForAnArticle(articleId);
    }

    @Override
    public List<ArticleQuantityProjection> getTotalQuantitiesPerArticle() {
        return repository.findTotalQuantitiesPerArticle();
    }
}
