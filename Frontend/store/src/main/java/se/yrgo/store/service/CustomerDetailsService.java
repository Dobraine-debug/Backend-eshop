package se.yrgo.store.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import se.yrgo.store.dto.CustomerView;

import java.util.Optional;

@Service
public class CustomerDetailsService implements UserDetailsService {
    private final RestClient customerClient;
    private final RestClient employeeClient;

    public CustomerDetailsService(@Value("${customers.url}") String customerUrl,
                                  @Value("${employee.url}")String employeeUrl) {
        this.customerClient = RestClient.builder().baseUrl(customerUrl).build();
        this.employeeClient = RestClient.builder().baseUrl(employeeUrl).build();
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        System.out.println("LOOKUP CALLED FOR " + email);
        try {
            Optional<CustomerLogin> c = customerClient.get()
                    .uri("/customers/by-email?email={e}", email)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});
            Optional<EmployeeLogin> e = employeeClient.get()
                        .uri("/employees/user/" + email)
                        .retrieve()
                        .body(new ParameterizedTypeReference<>() {});
            if(!c.isEmpty()){
                CustomerLogin customer = c.get();
                return User.withUsername(customer.email())
                        .password(customer.password())
                        .roles("CUSTOMER")
                        .build();
            }
            else if(!e.isEmpty()){
                EmployeeLogin employee = e.get();
                return User.withUsername(employee.username())
                        .password(employee.password())
                        .roles("EMPLOYEE")
                        .build();
            }
            else{
                throw new UsernameNotFoundException(email);
            }
        } catch (RestClientException e) {
            throw new UsernameNotFoundException(email);
        }
    }

    public EmployeeLogin findByUsername(String username) {
        return employeeClient.get()
                .uri("employees/user/{username}", username)
                .retrieve()
                .body(EmployeeLogin.class);
    }

public record CustomerLogin(Long id, String name, String email, String password){}
    public record EmployeeLogin(Long id, String name, String username, String password){}
}

