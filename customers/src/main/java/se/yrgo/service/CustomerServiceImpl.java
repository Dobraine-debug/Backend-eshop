package se.yrgo.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import se.yrgo.data.CustomerRepository;
import se.yrgo.domain.Customer;
import se.yrgo.exception.CustomerNotFoundException;
import se.yrgo.exception.EmailAlreadyExistsException;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {
    private CustomerRepository customerRepo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public CustomerServiceImpl(CustomerRepository customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Override
    public List<Customer> getCustomerByName(String name) {
        if (name == null || name.isBlank()) {
            return customerRepo.findAll();
        }
        return customerRepo.findByNameContainingIgnoreCase(name.trim());
    }

    @Override
    public Customer searchCustomerById(Long id) {
        return customerRepo.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    @Override
    public Customer createNewCustomer(Customer customer) {
        if (customerRepo.existsByEmail(customer.getEmail())) {
            throw new EmailAlreadyExistsException(customer.getEmail());
        } customer.setPassword(encoder.encode(customer.getPassword()));
        return customerRepo.save(customer);
    }

    @Override
    public Customer updateCustomerInfo(Long id, Customer updatedCustomer) {
        Customer customer = customerRepo.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        if (updatedCustomer.getEmail() != null) {
            customerRepo.findByEmail(updatedCustomer.getEmail())
                    .filter(otherCustomer -> !otherCustomer.getId().equals(id))
                    .ifPresent(otherCustomer -> {
                        throw new EmailAlreadyExistsException(updatedCustomer.getEmail());
                    });
            customer.setEmail(updatedCustomer.getEmail());
        }

        if (updatedCustomer.getName() != null) customer.setName(updatedCustomer.getName());
        if (updatedCustomer.getAddress() != null) customer.setAddress(updatedCustomer.getAddress());

        return customerRepo.save(customer);

    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        return customerRepo.findByEmail(email);
    }
}
