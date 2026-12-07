package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.data.SalesOrderRepository;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class SalesOrderServiceImpl implements SalesOrderService {
    private final SalesOrderRepository repository;

    public SalesOrderServiceImpl(SalesOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public SalesOrder createSalesOrder(SalesOrder salesOrder) {
        return repository.save(salesOrder);
    }

    @Override
    public List<SalesOrder> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<SalesOrder> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<SalesOrder> getByCustomerId(Long id) {
        return repository.findByCustomerId(id);
    }

    @Override
    public List<SalesOrder> getByOrderDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }

    @Override
    public int updateStatus(OrderStatus status, Long id) {
        return repository.updateOrderStatus(status, id);
    }
}
