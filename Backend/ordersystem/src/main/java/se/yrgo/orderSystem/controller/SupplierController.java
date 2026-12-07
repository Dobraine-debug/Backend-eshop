package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.SupplierDto;
import se.yrgo.orderSystem.service.SupplierService;

import java.util.List;
import java.util.Optional;

@RestController
public class SupplierController {
    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    // Skapa en leverantör
    @PostMapping(value = "/suppliers", params = {"name", "phone", "email", "address"})
    public ResponseEntity<SupplierDto> createSupplier(@RequestParam String name,
                                                      @RequestParam String phone,
                                                      @RequestParam String email,
                                                      @RequestParam String address) {
        Supplier supplier = new Supplier();
        supplier.setName(name);
        supplier.setPhone(phone);
        supplier.setEmail(email);
        supplier.setAddress(address);

        Supplier saved = supplierService.createSupplier(supplier);

        SupplierDto response = new SupplierDto(
                saved.getId(),
                saved.getName(),
                saved.getPhone(),
                saved.getEmail(),
                saved.getAddress());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Hämta alla leverantörer
    @GetMapping("/suppliers")
    public ResponseEntity<List<SupplierDto>> getAllSuppliers() {
        List<SupplierDto> suppliers = supplierService.getAllSuppliers().stream().map(supplier -> new SupplierDto(
                supplier.getId(),
                supplier.getName(),
                supplier.getPhone(),
                supplier.getEmail(),
                supplier.getAddress())).toList();

        return ResponseEntity.ok(suppliers);
    }

    // Hämta en leverantör by id
    @GetMapping("/suppliers/{id}")
    public ResponseEntity<SupplierDto> getById(@PathVariable Long id) {
        Optional<Supplier> supplierOpt = supplierService.getById(id);

        if (supplierOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Supplier supplier = supplierOpt.get();
        SupplierDto response = new SupplierDto(
                supplier.getId(),
                supplier.getName(),
                supplier.getPhone(),
                supplier.getEmail(),
                supplier.getAddress()
        );

        return ResponseEntity.ok(response);
    }

    // Hämnta en leverantör by namn
    @GetMapping(value = "/suppliers", params = "name")
    public ResponseEntity<List<SupplierDto>> getByName(@RequestParam String name) {
        List<Supplier> supplierOpt = supplierService.getByName(name);

        if (supplierOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<SupplierDto> response = supplierOpt.stream().map(supplier -> new SupplierDto(
                supplier.getId(),
                supplier.getName(),
                supplier.getPhone(),
                supplier.getEmail(),
                supplier.getAddress())).toList();

        return ResponseEntity.ok(response);
    }
}
