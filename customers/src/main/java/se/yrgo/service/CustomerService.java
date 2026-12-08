package se.yrgo.service;

import se.yrgo.domain.Customer;
import java.util.List;

public interface CustomerService {
    List<Customer> getCustomerByName(String name);
    Customer searchCustomerById(Long id);
    Customer createNewCustomer(Customer customer);
    Customer updateCustomerInfo(Long id, Customer updatedCustomer);
}
