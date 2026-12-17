package se.yrgo.store.controllers.customer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;
import se.yrgo.store.controllers.Category;
import se.yrgo.store.dto.CustomerOrderView;
import se.yrgo.store.service.CustomerDetailsService;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/store")
public class CustomerOrderController {
    private final RestClient customerClient;
    private final RestClient invoiceClient;
    private final RestClient orderClient;
    private final RestClient warehouseClient;
    private final CustomerDetailsService detailsService;

    public CustomerOrderController(@Value("${customers.url}") String customersUrl,
                                   @Value("${invoice.url}") String invoiceUrl,
                                   @Value("http://localhost:8085") String orderUrl,
                                   @Value("http://localhost:8090") String warehouseUrl,
                                   CustomerDetailsService detailsService) {
        this.customerClient = RestClient.builder().baseUrl(customersUrl).build();
        this.invoiceClient = RestClient.builder().baseUrl(invoiceUrl).build();
        this.orderClient = RestClient.builder().baseUrl(orderUrl).build();
        this.warehouseClient = RestClient.builder().baseUrl(warehouseUrl).build();
        this.detailsService = detailsService;
    }

    public List<Category> getCategories() {
        return warehouseClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    @GetMapping("/profile/order-status")
    public String activeOrders(Principal principal, Model model) {
        CustomerDetailsService.CustomerLogin customer = customerClient.get()
                .uri("/customers/by-email?email={e}", principal.getName())
                .retrieve()
                .body(CustomerDetailsService.CustomerLogin.class);

        List<CustomerOrderView> orders = orderClient.get()
                .uri("/sales-orders?customerId={id}", customer.id())
                .retrieve()
                .body(new ParameterizedTypeReference<List<CustomerOrderView>>() {
                });

        List<CustomerOrderView> activeOrders = orders.stream()
                .filter(o -> !"CANCELLED".equals(o.status()) && !"DELIVERED".equals(o.status()))
                .toList();
        model.addAttribute("orders", activeOrders);
        model.addAttribute("categories", getCategories());
        return "order-status";
    }

    @GetMapping("/profile/order-history")
    public String inActiveOrders(Principal principal, Model model) {
        CustomerDetailsService.CustomerLogin customer = customerClient.get()
                .uri("/customers/by-email?email={e}", principal.getName())
                .retrieve()
                .body(CustomerDetailsService.CustomerLogin.class);

        List<CustomerOrderView> orders = orderClient.get()
                .uri("/sales-orders?customerId={id}", customer.id())
                .retrieve()
                .body(new ParameterizedTypeReference<List<CustomerOrderView>>() {
                });

        List<CustomerOrderView> inactiveOrders = orders.stream()
                .filter(o -> !"ORDERED".equals(o.status()) && !"SHIPPED".equals(o.status()))
                .toList();

        model.addAttribute("orders", inactiveOrders);
        model.addAttribute("categories", getCategories());
        return "order-history";
    }

    @GetMapping("/profile/customer-info")
    public String customerInfo(Authentication authentication, Model model) {
        boolean employee = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_EMPLOYEE"));

        String displayName = authentication.getName();

        if (employee) {
            CustomerDetailsService.EmployeeLogin e = detailsService.findByUsername(authentication.getName());
            if (e != null && e.username() != null) displayName = e.name();
        } else {
            CustomerDetailsService.CustomerLogin c = customerClient.get()
                    .uri("/customers/by-email?email={e}", authentication.getName())
                    .retrieve()
                    .body(CustomerDetailsService.CustomerLogin.class);
            if (c != null && c.name() != null) displayName = c.name();
        }
        model.addAttribute("displayname", displayName);
        model.addAttribute("categories", getCategories());

        return "customer-info";
    }
}
