package se.yrgo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import se.yrgo.domain.Customer;
import se.yrgo.service.CustomerService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) { this.customerService = customerService; }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return customerService.searchCustomerById(id);
    }

    @GetMapping
        public List<Customer> getByName(@RequestParam(required = false) String name) {
        return customerService.getCustomerByName(name);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer create(@RequestBody Customer customer) {
        return customerService.createNewCustomer(customer);
    }

    @PutMapping("/update/{id}")
    public Customer update(@PathVariable Long id, @RequestBody Customer customer) {
        return customerService.updateCustomerInfo(id, customer);
    }

    @GetMapping("/by-email")
    public Optional<Customer> getByEmail(@RequestParam String email) {
        return customerService.findByEmail(email);
    }
}
