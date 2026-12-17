package se.yrgo.store.controllers.ordercontrollers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import se.yrgo.store.controllers.Category;
import se.yrgo.store.controllers.Product;
import se.yrgo.store.controllers.orderdtos.*;
import se.yrgo.store.dto.CustomerView;
import se.yrgo.store.dto.EmployeeView;
import se.yrgo.store.dto.InvoiceRequest;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class SalesOrderController {
    private final RestClient restClient;
    private final RestClient customerClient;
    private final RestClient warehouseClient;
    private final SalesCart cart;
    private final RestClient invoiceClient;

    public record OrderLineRequest(Long articleId, int quantity, String name) {
    }

    public record CreateSalesOrderRequest(Long customerId, List<SalesOrderController.OrderLineRequest> orderLines) {
    }

    public SalesOrderController(SalesCart cart) {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8085")
                .build();
        this.customerClient = RestClient.builder()
                .baseUrl("http://localhost:8081")
                .build();
        this.warehouseClient = RestClient.builder()
                .baseUrl("http://localhost:8090")
                .build();
        this.cart = cart;
        this.invoiceClient = RestClient.builder().baseUrl("http://localhost:8082").build();
    }

    @GetMapping("/store/profile/customer-orders")
    public String showSales(Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);
        List<SalesOrderDto> sales = restClient.get()
                .uri("/sales-orders")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
        model.addAttribute("sales", sales);
        return "customer-orders";
    }

    @GetMapping(value = "/store/profile/customer-orders", params = "id")
    public String getById(@RequestParam(required = false) Long id, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);
        
        try {
            SalesOrder sales = restClient.get()
                    .uri("/sales-orders/{id}", id)
                    .retrieve()
                    .body(SalesOrder.class);
            model.addAttribute("sales", List.of(sales));
        } catch (HttpClientErrorException.NotFound e) {
            List<SalesOrderDto> sales = restClient.get()
                    .uri("/sales-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("sales", sales);
            model.addAttribute("errorMessage", "Order not found.");
        }
        return "customer-orders";
    }

    @GetMapping(value = "/store/profile/customer-orders", params = "customerId")
    public String getByCustomerId(@RequestParam(required = false) Long customerId, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);
        
        if (customerId != null) {
            List<SalesOrderDto> sales = restClient.get()
                    .uri("/sales-orders?customerId={customerId}", customerId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("sales", sales);

        } else {
            List<SalesOrderDto> sales = restClient.get()
                    .uri("/sales-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("sales", sales);
        }

        return "customer-orders";
    }

    @GetMapping(value = "/store/profile/customer-orders", params = "date")
    public String getByOrderDate(@RequestParam(required = false) LocalDate date, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);
        
        if (date != null) {
            List<SalesOrderDto> sales = restClient.get()
                    .uri("/sales-orders?date={date}", date)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("sales", sales);
        } else {
            List<SalesOrderDto> sales = restClient.get()
                    .uri("/sales-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("sales", sales);
        }

        return "customer-orders";
    }

    // TODO: no id given gives error! Fix!

    @PostMapping(value = "/store/profile/customer-orders", params = {"status", "id"})
    public String updateStatus(@RequestParam OrderStatus status, @RequestParam Long id, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        try {
            restClient.get()
                    .uri("/sales-orders/{id}", id)
                    .retrieve()
                    .body(SalesOrder.class);
        } catch (HttpClientErrorException.NotFound e) {
            List<SalesOrderDto> sales = restClient.get()
                    .uri("/sales-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("sales", sales);
            model.addAttribute("errorMessage", "Order not found.");
            return "customer-orders";
        }

        restClient.put()
                .uri("/sales-orders/{id}/status?status={status}", id, status)
                .retrieve()
                .toBodilessEntity();

        return "redirect:/store/profile/customer-orders";
    }

    @RequestMapping("/store/cart")
    public String getCart(Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        model.addAttribute("cart", cart);

        return "cart";
    }

    @PostMapping("/store/add-to-cart")
    public String addToCart(@RequestParam("articleId") Long articleId, @RequestParam("quantity") int quantity, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        Product product = warehouseClient.get()
                .uri("warehouse/product/" + articleId)
                .retrieve()
                .body(Product.class);

        cart.addToCart(articleId, product.getName(), quantity);

        return "redirect:/store/product/" + articleId;
    }

    @PostMapping("/store/remove-from-cart")
    public String removeFromCart(@RequestParam int rowIndex, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        cart.remove(rowIndex);

        return "redirect:/store/cart";
    }

    @PostMapping("/store/create-sales-order")
    public String createSalesOrder(Model model, RedirectAttributes redirectAttributes) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        List<SalesOrderController.OrderLineRequest> lines = new ArrayList<>();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        String name = authentication.getName();
        for (SalesCartLine line : cart.getLines()) {
            lines.add(new SalesOrderController.OrderLineRequest(line.articleId(), line.quantity(), line.name()));
        }

        try {
            CustomerView customer = customerClient.get()
                    .uri("/customers/by-email?email=" + name)
                    .retrieve()
                    .body(CustomerView.class);

            SalesOrderController.CreateSalesOrderRequest request = new SalesOrderController.CreateSalesOrderRequest(
                    customer.id(),
                    lines);

            restClient.post()
                    .uri("/sales-orders")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .body(SalesOrderDto.class);
            invoiceClient.post()
                    .uri("/invoices")
                    .body(new InvoiceRequest(customer.id(), salesOrder.getTotalPrice(), LocalDate.now(), "PENDING"))
                    .retrieve()
                    .toBodilessEntity();

        } catch (HttpClientErrorException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Something went wrong while creating a new order. Please, try again.");
            return "redirect:/store/cart";
        } catch (RestClientException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Order services are currently unavailable. Please try again.");
            return "redirect:/store/cart";
        }

        redirectAttributes.addFlashAttribute("successMessage", "Order created successfully.");
        cart.clear();
        return "redirect:/customer/invoices";
    }

    public List<Category> getCategories() {
        return restClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }
}
