package se.yrgo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import se.yrgo.domain.Customer;
import se.yrgo.service.CustomerService;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) { this.customerService = customerService; }

    @GetMapping
    public List<Customer> getAllCustomer() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/search/{id}")
    public Customer getById(@PathVariable Long id) {
        return customerService.searchCustomerById(id);
    }

    @GetMapping("/search/name")
        public List<Customer> getByName(@RequestParam String name) {
        return customerService.searchCustomerByName(name);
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
}
