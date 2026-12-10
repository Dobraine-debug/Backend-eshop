package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.domain.Supplier;

import java.util.List;
import java.util.Optional;

public interface SupplierService {
    Supplier createSupplier(Supplier supplier);
    List<Supplier> getAllSuppliers();
    Optional<Supplier> getById(Long id);
    List<Supplier> getByName(String name);
}
