package se.yrgo.orderSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.SupplierDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;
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

        SupplierDto response = supplierService.createSupplier(name, phone, email, address);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Hämta alla leverantörer
    @GetMapping("/suppliers")
    public ResponseEntity<List<SupplierDto>> getAllSuppliers() {
        List<SupplierDto> suppliers = supplierService.getAllSuppliers();
        return ResponseEntity.ok(suppliers);
    }

    // Hämta en leverantör by id
    @GetMapping("/suppliers/{id}")
    public ResponseEntity<SupplierDto> getById(@PathVariable Long id) {
        try {
            SupplierDto response = supplierService.getById(id);
            return ResponseEntity.ok(response);
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Hämnta en leverantör by namn
    @GetMapping(value = "/suppliers", params = "name")
    public ResponseEntity<List<SupplierDto>> getByName(@RequestParam String name) {
        List<SupplierDto> suppliers = supplierService.getByName(name);
        return ResponseEntity.ok(suppliers);
    }
}
