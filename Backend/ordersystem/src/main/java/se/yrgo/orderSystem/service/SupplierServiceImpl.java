package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.data.SupplierRepository;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.SupplierDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository repository;

    public SupplierServiceImpl(SupplierRepository repository) {
        this.repository = repository;
    }

    @Override
    public SupplierDto createSupplier(String name, String phone, String email, String address) {

        Supplier supplier = new Supplier();
        supplier.setName(name);
        supplier.setPhone(phone);
        supplier.setEmail(email);
        supplier.setAddress(address);

        repository.save(supplier);

        SupplierDto dto = new SupplierDto(
                supplier.getId(),
                supplier.getName(),
                supplier.getPhone(),
                supplier.getEmail(),
                supplier.getAddress());

        return dto;
    }

    @Override
    public List<SupplierDto> getAllSuppliers() {
        return repository.findAll()
                .stream()
                .map(supplier -> new SupplierDto(
                        supplier.getId(),
                        supplier.getName(),
                        supplier.getPhone(),
                        supplier.getEmail(),
                        supplier.getAddress())).toList();
    }

    @Override
    public SupplierDto getById(Long id) {
        Optional<Supplier> maybeSupplier = repository.findById(id);

        if (maybeSupplier.isEmpty()) {
            throw new NotFoundException("Supplier " + id + " not found.");
        }

        Supplier supplier = maybeSupplier.get();

        SupplierDto dto = new SupplierDto(
                supplier.getId(),
                supplier.getName(),
                supplier.getPhone(),
                supplier.getEmail(),
                supplier.getAddress()
        );
        return dto;
    }

    @Override
    public List<SupplierDto> getByName(String name) {
        return repository.findByName(name)
                .stream()
                .map(supplier -> new SupplierDto(
                        supplier.getId(),
                        supplier.getName(),
                        supplier.getPhone(),
                        supplier.getEmail(),
                        supplier.getAddress())).toList();
    }
}
