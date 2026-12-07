package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.data.SupplierRepository;
import se.yrgo.orderSystem.domain.Supplier;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository repository;

    public SupplierServiceImpl(SupplierRepository repository) {
        this.repository = repository;
    }

    @Override
    public Supplier createSupplier(Supplier supplier) {
        return repository.save(supplier);
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        return repository.findAll();
    }

    @Override
    public Optional<Supplier> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Supplier> getByName(String name) {
        return repository.findByName(name);
    }
}
