package se.yrgo.store.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class CustomerDetailsService implements UserDetailsService {
    private final RestClient customerClient;

    public CustomerDetailsService(@Value("${customers.url}") String url) {
        this.customerClient = RestClient.builder().baseUrl(url).build();
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        System.out.println("LOOKUP CALLED FOR " + email);
        try {
            CustomerLogin c = customerClient.get()
                    .uri("/customers/by-email?email={e}", email)
                    .retrieve()
                    .body(CustomerLogin.class);
            System.out.println("GOT: " + c);
            return User.withUsername(c.email())
                    .password(c.password())
                    .roles("CUSTOMER")
                    .build();
        } catch (RestClientException e) {
            throw new UsernameNotFoundException(email);
        }
    }

public record CustomerLogin(Long id, String email, String password){}
}

