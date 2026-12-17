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
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.store.controllers.Category;
import se.yrgo.store.controllers.orderdtos.OrderForm;
import se.yrgo.store.controllers.orderdtos.OrderLineForm;
import se.yrgo.store.controllers.orderdtos.PurchaseOrderDto;
import se.yrgo.store.dto.EmployeeView;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class PurchaseOrderController {
    private final RestClient restClient;
    private final RestClient employeeClient;

    public record OrderLineRequest(Long articleId, int quantity) {
    }

    public record CreatePurchaseOrderRequest(Long employeeId, Long supplierId, List<OrderLineRequest> orderLines) {
    }

    public PurchaseOrderController() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8085")
                .build();
        this.employeeClient = RestClient.builder()
                .baseUrl("http://localhost:8083")
                .build();
    }

    @GetMapping("/store/profile/outgoing-orders")
    public String showPurchases(Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        List<PurchaseOrderDto> purchases = restClient.get()
                .uri("/purchase-orders")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });

        model.addAttribute("purchases", purchases);
        return "outgoing-orders";
    }

    @GetMapping(value = "/store/profile/outgoing-orders", params = "id")
    public String getById(@RequestParam(required = false) Long id, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        try {
            PurchaseOrderDto purchases = restClient.get()
                    .uri("/purchase-orders/" + id)
                    .retrieve()
                    .body(PurchaseOrderDto.class);
            model.addAttribute("purchases", List.of(purchases));
        } catch (HttpClientErrorException.NotFound e) {
            List<PurchaseOrderDto> purchases = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchases", purchases);
            model.addAttribute("errorMessage", "Order not found.");
        }
        return "outgoing-orders";
    }

    @GetMapping(value = "/store/profile/outgoing-orders", params = "supplierId")
    public String getBySupplierId(@RequestParam(required = false) Long supplierId, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        if (supplierId != null) {
            List<PurchaseOrderDto> purchases = restClient.get()
                    .uri("/purchase-orders?supplierId={supplierId}", supplierId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("purchases", purchases);

        } else {
            List<PurchaseOrderDto> purchases = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchases", purchases);
        }

        return "outgoing-orders";
    }

    @GetMapping(value = "/store/profile/outgoing-orders", params = "employeeId")
    public String getByEmployeeId(@RequestParam(required = false) Long employeeId, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        if (employeeId != null) {
            List<PurchaseOrderDto> purchases = restClient.get()
                    .uri("/purchase-orders?employeeId={employeeId}", employeeId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("purchases", purchases);

        } else {
            List<PurchaseOrderDto> purchases = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchases", purchases);
        }

        return "outgoing-orders";
    }

    @GetMapping(value = "/store/profile/outgoing-orders", params = "date")
    public String getByOrderDate(@RequestParam(required = false) LocalDate date, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        if (date != null) {
            List<PurchaseOrderDto> purchases = restClient.get()
                    .uri("/purchase-orders?date={date}", date)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("purchases", purchases);
        } else {
            List<PurchaseOrderDto> purchases = restClient.get()
                    .uri("/purchase-orders")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            model.addAttribute("purchases", purchases);
        }

        return "outgoing-orders";
    }

    @GetMapping(value = "/store/profile/create-order")
    public String showCreatePurchasePage(Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        // When we go to create purchase website, we create a new order form object.
        model.addAttribute("orderForm", new OrderForm());
        return "create-order";
    }

    @PostMapping(value = "/store/profile/add-to-cart")
    public String addToCart(@ModelAttribute("orderForm") OrderForm form, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        if (form.getNewArticleId() == null) {
            model.addAttribute("errorMessage", "Please, enter a product ID.");
            return "create-order";
        }

        if (form.getNewQuantity() <= 0) {
            model.addAttribute("errorMessage", "Quantity must be greater than zero.");
            return "create-order";
        }

        OrderLineForm line = new OrderLineForm(form.getNewArticleId(), form.getNewQuantity());
        form.addLine(line);
        form.setNewArticleId(null);
        form.setNewQuantity(0);
        return "create-order";
    }

    @PostMapping(value = "/store/profile/delete-cart-row")
    public String deleteCartRow(@ModelAttribute("orderForm") OrderForm form, @RequestParam int rowIndex, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        form.removeLine(rowIndex);

        return "create-order";
    }

    @PostMapping(value = "/store/profile/create-order")
    public String createNewPurchase(@ModelAttribute("orderForm") OrderForm form, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);

        PurchaseOrder purchaseOrder;
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        String name = authentication.getName();
        EmployeeView employee = employeeClient.get().
                uri("/employees/user/" + name)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        Long employeeId = employee.id();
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
            return "create-order";
        } catch (ResponseStatusException e) {
            model.addAttribute("errorMessage", "Order service currently not available.");
            return "create-order";
        }

        model.addAttribute("purchaseOrder", purchaseOrder);
        return "redirect:/store/profile/outgoing-orders";
    }

    @PostMapping(value = "/store/profile/outgoing-orders", params = {"status", "id"})
    public String updateStatus(@RequestParam OrderStatus status, @RequestParam Long id, Model model) {
        String search = "";
        //model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);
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
            model.addAttribute("errorMessage", "Order not found.");
            return "outgoing-orders";
        }

        restClient.put()
                .uri("/purchase-orders/{id}/status?status={status}", id, status)
                .retrieve()
                .toBodilessEntity();

        return "redirect:/store/profile/outgoing-orders";
    }

    public List<Category> getCategories() {
        return restClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }
}
