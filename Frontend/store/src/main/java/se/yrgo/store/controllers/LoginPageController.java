package se.yrgo.store.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import se.yrgo.store.dto.CustomerRequest;

import java.util.List;

@Controller
public class LoginPageController {
    private final RestClient customerClient;
    private final UserDetailsService userDetailsService;
    private final SecurityContextRepository securityContextRepo = new HttpSessionSecurityContextRepository();
    private final RestClient warehouseClient;

    public LoginPageController(@Value("${customers.url}") String customerUrl,
                               UserDetailsService userDetailsService,
                               @Value("http://localhost:8090") String warehouseUrl) {
        this.customerClient = RestClient.builder().baseUrl(customerUrl).build();
        this.userDetailsService = userDetailsService;
        this.warehouseClient = RestClient.builder().baseUrl(warehouseUrl).build();
    }

    public List<Category> getCategories() {
        return warehouseClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }


    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("categories", getCategories());
        return "customer/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String address,
                           @RequestParam String email,
                           @RequestParam String password,
                           HttpServletRequest request,
                           HttpServletResponse response,
                           Model model) {
        try {
            customerClient.post()
                    .uri("/customers")
                    .body(new CustomerRequest(name, address, email, password))
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientResponseException e) {
            model.addAttribute("error", "Registration failed. Email may already be in use.");
            return "customer/register";
        }

        UserDetails user = userDetailsService.loadUserByUsername(email);
        UsernamePasswordAuthenticationToken auth = UsernamePasswordAuthenticationToken.authenticated(user, null, user.getAuthorities());
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);
        securityContextRepo.saveContext(context, request, response);

        return "redirect:store/profile/customer-info";
    }
}

