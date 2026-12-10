package se.yrgo.service;

import se.yrgo.domain.Customer;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface CustomerService {
    List<Customer> getCustomerByName(String name);
    Customer searchCustomerById(Long id);
    Customer createNewCustomer(Customer customer);
    Customer updateCustomerInfo(Long id, Customer updatedCustomer);
    Optional<Customer> findByEmail(String email);
}
