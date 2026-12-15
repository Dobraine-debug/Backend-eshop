package se.yrgo.store.controllers.ordercontrollers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.store.controllers.orderdtos.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class PurchaseOrderController {
    private final RestClient restClient;

    public record OrderLineRequest(Long articleId, int quantity) {
    }

    public record CreatePurchaseOrderRequest(Long employeeId, Long supplierId, List<OrderLineRequest> orderLines) {
    }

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

        try {
            PurchaseOrder purchases = restClient.get()
                    .uri("/purchase-orders/{id}", id)
                    .retrieve()
                    .body(PurchaseOrder.class);
            model.addAttribute("purchases", List.of(purchases));
        } catch (HttpClientErrorException.NotFound e) {
            List<PurchaseOrder> purchases = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchases", purchases);
            model.addAttribute("errorMessage", "Purchase order not found");
        }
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

    @GetMapping(value = "/create-purchase")
    public String showCreatePurchasePage(Model model) {
        // When we go to create purchase website, we create a new order form object.
        model.addAttribute("orderForm", new OrderForm());
        return "order-templates/create-purchase";
    }

    @PostMapping(value = "/add-to-cart")
    public String addToCart(@ModelAttribute("orderForm") OrderForm form, Model model) {

        if (form.getNewArticleId() == null) {
            model.addAttribute("errorMessage", "Please, enter a product ID.");
            return "order-templates/create-purchase";
        }

        if (form.getNewQuantity() <= 0) {
            model.addAttribute("errorMessage", "Quantity must be greater than zero.");
            return "order-templates/create-purchase";
        }

        OrderLineForm line = new OrderLineForm(form.getNewArticleId(), form.getNewQuantity());
        form.addLine(line);
        form.setNewArticleId(null);
        form.setNewQuantity(0);
        return "order-templates/create-purchase";
    }

    @PostMapping(value = "/delete-cart-row")
    public String deleteCartRow(@ModelAttribute("orderForm") OrderForm form, @RequestParam int rowIndex, Model model) {
        form.removeLine(rowIndex);

        return "order-templates/create-purchase";
    }

    @PostMapping(value = "/create-purchase")
    public String createNewPurchase(@ModelAttribute("orderForm") OrderForm form, Model model) {

        PurchaseOrder purchaseOrder;
        Long employeeId = form.getEmployeeId();
        Long supplierId = form.getSupplierId();
        List<OrderLineRequest> lines = new ArrayList<>();

        for (OrderLineForm line : form.getLines()) {
            lines.add(new OrderLineRequest(line.getArticleId(), line.getQuantity()));
        }

        CreatePurchaseOrderRequest request = new CreatePurchaseOrderRequest(
                employeeId,
                supplierId,
                lines);

        try {
            purchaseOrder = restClient.post()
                    .uri("/purchase-orders")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .body(PurchaseOrder.class);
        } catch (HttpClientErrorException e) {
            model.addAttribute("errorMessage", "Something went wrong while creating a new order. Please, try again.");
            return "order-templates/create-purchase";
        } catch (ResponseStatusException e) {
            model.addAttribute("errorMessage", "Order service currently not available.");
            return "order-templates/create-purchase";
        }

        model.addAttribute("purchaseOrder", purchaseOrder);
        return "redirect:/purchases";
    }

    @PostMapping(value = "/purchases", params = {"status", "id"})
    public String updateStatus(@RequestParam OrderStatus status, @RequestParam Long id, Model model) {
        try {
            restClient.get()
                    .uri("/purchase-orders/{id}", id)
                    .retrieve()
                    .body(PurchaseOrder.class);
        } catch (HttpClientErrorException.NotFound e) {
            List<PurchaseOrder> purchase = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchase", purchase);
            model.addAttribute("errorMessage", "Purchase order not found");
            return "order-templates/purchases";
        }

        restClient.put()
                .uri("/purchase-orders/{id}/status?status={status}", id, status)
                .retrieve()
                .toBodilessEntity();

        return "redirect:/purchases";
    }
}
