package se.yrgo.store.controllers.customer;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import se.yrgo.store.controllers.Category;
import se.yrgo.store.controllers.Product;
import se.yrgo.store.controllers.orderdtos.SalesCart;
import se.yrgo.store.controllers.orderdtos.SalesCartLine;
import se.yrgo.store.dto.CustomerOrderView;
import se.yrgo.store.dto.InvoiceRequest;
import se.yrgo.store.dto.InvoiceView;
import se.yrgo.store.service.CustomerDetailsService;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/store")
public class CustomerOrderController {
    private final RestClient customerClient;
    private final RestClient invoiceClient;
    private final RestClient orderClient;
    private final RestClient warehouseClient;
    private final CustomerDetailsService detailsService;
    private final SalesCart cart;

    public CustomerOrderController(@Value("${customers.url}") String customersUrl,
                                   @Value("${invoice.url}") String invoiceUrl,
                                   @Value("http://localhost:8085") String orderUrl,
                                   @Value("http://localhost:8090") String warehouseUrl,
                                   CustomerDetailsService detailsService,
                                   SalesCart cart) {
        this.customerClient = RestClient.builder().baseUrl(customersUrl).build();
        this.invoiceClient = RestClient.builder().baseUrl(invoiceUrl).build();
        this.orderClient = RestClient.builder().baseUrl(orderUrl).build();
        this.warehouseClient = RestClient.builder().baseUrl(warehouseUrl).build();
        this.detailsService = detailsService;
        this.cart = cart;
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

    @PostMapping("/cart/purchase")
    public String purchase(Principal principal, HttpSession session, RedirectAttributes redirect) {
        if (cart.isEmpty()) {
            redirect.addFlashAttribute("error", "The cart is empty.");
            return "redirect:/store/cart";
        }

        CustomerDetailsService.CustomerLogin customer = customerClient.get()
                .uri("/customers/by-email?email={e}", principal.getName())
                .retrieve()
                .body(CustomerDetailsService.CustomerLogin.class);

        try {
            BigDecimal total = BigDecimal.ZERO;
            for (SalesCartLine line : cart.getLines()) {
                Product p = warehouseClient.get()
                        .uri("/warehouse/product/" + line.articleId())
                        .retrieve()
                        .body(Product.class);
                total = total.add(BigDecimal.valueOf(p.getPrice()).multiply(BigDecimal.valueOf(line.quantity())));
            }

            invoiceClient.post()
                    .uri("/invoices")
                    .body(new InvoiceRequest(customer.id(), total, LocalDate.now(), "PENDING"))
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientResponseException e) {
            System.out.println("PURCHASE FAILED " + e.getStatusCode() + " " + e.getResponseBodyAsString());
            redirect.addFlashAttribute("error", "Could not complete purchase.");
            return "redirect:/store/cart";
        } catch (RestClientException e) {
            System.out.println("PURCHASE FAILED " + e.getMessage());
            redirect.addFlashAttribute("error", "Could not complete purchase.");
            return "redirect:/store/cart";
        }
        cart.clear();
        return "redirect:/customer/invoices";
    }
}
