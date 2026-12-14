package se.yrgo.store.controllers;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import se.yrgo.store.dto.CustomerRequest;
import se.yrgo.store.dto.CustomerView;
import se.yrgo.store.dto.EmployeeView;

import java.util.List;

@Controller
@RequestMapping("/employee")
public class EmployeePagesController {
    private final RestClient employeeClient;
    private final RestClient customerClient;

    public EmployeePagesController(@Value("${customers.url}")String customersUrl,
                                   @Value("${employee.url}")String employeeUrl) {
        this.employeeClient = RestClient.builder().baseUrl(employeeUrl).build();
        this.customerClient = RestClient.builder().baseUrl(customersUrl).build();
    }

    @GetMapping
    public String showEmployee(Model model) {
        List<EmployeeView> employees = employeeClient.get()
                .uri("/employees")
                .retrieve()
                .body(new ParameterizedTypeReference<List<EmployeeView>>() {});
        model.addAttribute("employees", employees);
        return "employee/employee-start-page";
    }

    @PostMapping("/select")
    public String selectEmployee(@RequestParam Long employeeId, HttpSession session) {
        session.setAttribute("employeeId", employeeId);
        return "redirect:/employee/customers";
    }

    @GetMapping("/customers")
    public String customers(HttpSession session, Model model) {
        if (session.getAttribute("employeeId") == null) return "redirect:/employee";
        List<CustomerView> customers = customerClient.get()
                .uri("/customers")
                .retrieve()
                .body(new ParameterizedTypeReference<List<CustomerView>>() {});
        model.addAttribute("customers", customers);
        return "employee/customers";
    }

    @GetMapping("/customers/new")
    public String newCustomer() {
        return "employee/customer-form";
    }

    @PostMapping("/customers")
    public String registerNewCustomer(@RequestParam String name, String address, String email, String password) {
        customerClient.post()
                .uri("/customers")
                .body(new CustomerRequest(name, address, email, password))
                .retrieve()
                .toBodilessEntity();
        return "redirect:/employee/customers";
    }

    @GetMapping("/customers/{id}/edit")
    public String editCustomerInfo(@PathVariable Long id, Model model) {
        CustomerView customer = customerClient.get()
                .uri("/customers/{id}", id)
                .retrieve()
                .body(CustomerView.class);
        model.addAttribute("customer", customer);
        return "employee/customer-form";
    }

    @PostMapping("/customers/{id}")
    public String updateCustomerInfo(@PathVariable Long id, @RequestParam String name, String address, String email, String password) {
        customerClient.put()
                .uri("/customers/update/{id}", id)
                .body(new CustomerRequest(name, address, email, password))
                .retrieve()
                .toBodilessEntity();
        return  "redirect:/employee/customers";
    }
}
