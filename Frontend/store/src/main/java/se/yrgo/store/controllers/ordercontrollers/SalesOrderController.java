package se.yrgo.store.controllers.ordercontrollers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import se.yrgo.store.controllers.orderdtos.OrderStatus;
import se.yrgo.store.controllers.orderdtos.SalesOrder;

import java.time.LocalDate;
import java.util.List;

@Controller
public class SalesOrderController {
    private final RestClient restClient;

    public SalesOrderController() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8085")
                .build();
    }

    @GetMapping("/store/profile/customer-orders")
    public String showSales(Model model) {
        List<SalesOrder> sales = restClient.get()
                .uri("/sales-orders")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
        model.addAttribute("sales", sales);
        return "customer-orders";
    }

    @GetMapping(value = "/store/profile/customer-orders", params = "id")
    public String getById(@RequestParam(required = false) Long id, Model model) {

        try {
            SalesOrder sales = restClient.get()
                    .uri("/sales-orders/{id}", id)
                    .retrieve()
                    .body(SalesOrder.class);
            model.addAttribute("sales", List.of(sales));
        } catch (HttpClientErrorException.NotFound e) {
            List<SalesOrder> sales = restClient.get()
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

        if (customerId != null) {
            List<SalesOrder> sales = restClient.get()
                    .uri("/sales-orders?customerId={customerId}", customerId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("sales", sales);

        } else {
            List<SalesOrder> sales = restClient.get()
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

        if (date != null) {
            List<SalesOrder> sales = restClient.get()
                    .uri("/sales-orders?date={date}", date)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("sales", sales);
        } else {
            List<SalesOrder> sales = restClient.get()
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
        try {
            restClient.get()
                    .uri("/sales-orders/{id}", id)
                    .retrieve()
                    .body(SalesOrder.class);
        } catch (HttpClientErrorException.NotFound e) {
            List<SalesOrder> sales = restClient.get()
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
}
