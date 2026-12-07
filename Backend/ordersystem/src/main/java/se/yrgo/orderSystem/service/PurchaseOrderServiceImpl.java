package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.data.PurchaseOrderRepository;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.PurchaseOrder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {
    private final PurchaseOrderRepository repository;

    public PurchaseOrderServiceImpl(PurchaseOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public PurchaseOrder createPurchaseOrder(PurchaseOrder purchaseOrder) {
        return repository.save(purchaseOrder);
    }

    @Override
    public List<PurchaseOrder> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<PurchaseOrder> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<PurchaseOrder> getByEmployeeId(Long employeeId) {
        return repository.findByEmployeeId(employeeId);
    }

    @Override
    public List<PurchaseOrder> getBySupplierId(Long supplierId) {
        return repository.findBySupplierId(supplierId);
    }

    @Override
    public List<PurchaseOrder> getByOrderDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }

    @Override
    public int updateStatus(OrderStatus status, Long id) {
        return repository.updateOrderStatus(status, id);
    }
}
