package se.yrgo.orderSystem.service;

import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.SupplierDto;

import java.util.List;
import java.util.Optional;

public interface SupplierService {
    SupplierDto createSupplier(String name, String phone, String email, String address);
    List<SupplierDto> getAllSuppliers();
    SupplierDto getById(Long id);
    List<SupplierDto> getByName(String name);
}
