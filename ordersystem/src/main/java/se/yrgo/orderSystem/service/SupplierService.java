package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.SupplierDto;

import java.util.List;
import java.util.Optional;

@Service
public interface SupplierService {
    Supplier createSupplier(Supplier supplier);
    List<SupplierDto> getAllSuppliers();

    Optional<Supplier> getById(Long id);
}
