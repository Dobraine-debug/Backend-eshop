package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.data.ArticleQuantityProjection;
import se.yrgo.orderSystem.data.PurchaseOrderLineRepository;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderLineServiceImpl implements PurchaseOrderLineService {

    private final PurchaseOrderLineRepository repository;

    public PurchaseOrderLineServiceImpl(PurchaseOrderLineRepository repository) {
        this.repository = repository;
    }

    @Override
    public PurchaseOrderLine createPurchaseOrderLine(PurchaseOrderLine purchaseOrderLine) {
        return repository.save(purchaseOrderLine);
    }

    @Override
    public Optional<PurchaseOrderLine> getById(Long id) {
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
