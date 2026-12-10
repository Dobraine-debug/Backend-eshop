package se.yrgo.store.controllers.ordercontrollers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.List;

@Controller
public class PurchaseOrderController {
    private final RestClient restClient;

    public PurchaseOrderController() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8085")
                .build();
    }

    @GetMapping("/purchases")
    public String showPurchases(Model model) {
        List<PurchaseOrder> purchases = restClient.get()
                .uri("/purchase-orders")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });

        model.addAttribute("purchases", purchases);
        return "order-templates/purchases";
    }

    @GetMapping(value = "/purchases", params = "id")
    public String getById(@RequestParam(required = false) Long id, Model model) {
        PurchaseOrder purchases = restClient.get()
                .uri("/purchase-orders/{id}", id)
                .retrieve()
                .body(PurchaseOrder.class);

        model.addAttribute("purchases", List.of(purchases));

        return "order-templates/purchases";
    }

    @GetMapping(value = "/purchases", params = "supplierId")
    public String getBySupplierId(@RequestParam(required = false) Long supplierId, Model model) {

        if (supplierId != null) {
            List<PurchaseOrder> purchases = restClient.get()
                    .uri("/purchase-orders?supplierId={supplierId}", supplierId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("purchases", purchases);

        } else {
            List<PurchaseOrder> purchases = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchases", purchases);
        }

        return "order-templates/purchases";
    }

    @GetMapping(value = "/purchases", params = "employeeId")
    public String getByEmployeeId(@RequestParam(required = false) Long employeeId, Model model) {

        if (employeeId != null) {
            List<PurchaseOrder> purchases = restClient.get()
                    .uri("/purchase-orders?employeeId={employeeId}", employeeId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("purchases", purchases);

        } else {
            List<PurchaseOrder> purchases = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchases", purchases);
        }

        return "order-templates/purchases";
    }

    @GetMapping(value = "/purchases", params = "date")
    public String getByOrderDate(@RequestParam(required = false) LocalDate date, Model model) {

        if (date != null) {
            List<PurchaseOrder> purchases = restClient.get()
                    .uri("/purchase-orders?date={date}", date)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("purchases", purchases);
        } else {
            List<PurchaseOrder> purchases = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchases", purchases);
        }

        return "order-templates/purchases";
    }
}
