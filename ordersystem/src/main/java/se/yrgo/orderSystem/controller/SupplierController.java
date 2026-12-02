package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.SupplierDto;
import se.yrgo.orderSystem.service.SupplierService;

import java.util.List;

@RestController
public class SupplierController {
    private SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    // Skapa en leverantör
    @PostMapping("/suppliers")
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

    @GetMapping("/suppliers/{id}")
    public ResponseEntity<Supplier> getById(@RequestParam Long id) {

    }
}
