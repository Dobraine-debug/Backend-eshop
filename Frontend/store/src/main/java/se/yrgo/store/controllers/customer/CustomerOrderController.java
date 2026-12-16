package se.yrgo.store.controllers.customer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;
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

    public CustomerOrderController(@Value("${customers.url}") String customersUrl,
                                   @Value("${invoice.url}") String invoiceUrl,
                                   @Value("http://localhost:8085") String orderUrl) {
        this.customerClient = RestClient.builder().baseUrl(customersUrl).build();
        this.invoiceClient = RestClient.builder().baseUrl(invoiceUrl).build();
        this.orderClient = RestClient.builder().baseUrl(orderUrl).build();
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
                .body(new ParameterizedTypeReference<List<CustomerOrderView>>() {});

        List<CustomerOrderView> activeOrders = orders.stream()
                .filter(o -> !"CANCELLED".equals(o.status()) && !"DELIVERED".equals(o.status()))
                .toList();
        model.addAttribute("orders", activeOrders);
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
                .body(new ParameterizedTypeReference<List<CustomerOrderView>>() {});

        List<CustomerOrderView> inactiveOrders = orders.stream()
                .filter(o -> !"ORDERED".equals(o.status()) && !"SHIPPED".equals(o.status()))
                .toList();

        model.addAttribute("orders", inactiveOrders);
        return  "order-history";
    }
}
