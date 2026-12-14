package se.yrgo.store.controllers.ordercontrollers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import se.yrgo.store.controllers.orderdtos.OrderForm;
import se.yrgo.store.controllers.orderdtos.OrderLineForm;
import se.yrgo.store.controllers.orderdtos.PurchaseOrder;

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

        if (id != null) {
            PurchaseOrder purchases = restClient.get()
                    .uri("/purchase-orders/{id}", id)
                    .retrieve()
                    .body(PurchaseOrder.class);
            model.addAttribute("purchases", List.of(purchases));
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
        model.addAttribute("orderForm", new OrderForm());
        return "order-templates/create-purchase";
    }

    @PostMapping(value = "/add-to-cart")
    public String addToCart(@ModelAttribute("orderForm") OrderForm form, Model model) {
        // TODO: Validation

        OrderLineForm line = new OrderLineForm(form.getNewArticleId(), form.getNewQuantity());
        form.addLine(line);
        form.setNewArticleId(null);
        form.setNewQuantity(0);
        return "order-templates/create-purchase";
    }

    @PostMapping(value = "/create-purchase")
    public String createNewPurchase(@ModelAttribute("orderForm") OrderForm form, Model model, RedirectAttributes redirect) {
        // TODO: Validation:
        // supplier id must be valid, otherwise crashes (backend takes care of this already...)

        List<OrderLineRequest> lines = new ArrayList<>();
        for (OrderLineForm line : form.getLines()) {
            lines.add(new OrderLineRequest(line.getArticleId(), line.getQuantity()));
        }
        CreatePurchaseOrderRequest request = new CreatePurchaseOrderRequest(
                form.getEmployeeId(),
                form.getSupplierId(),
                lines);

        PurchaseOrder purchaseOrder = restClient.post()
                .uri("/purchase-orders")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(PurchaseOrder.class);

        // send back the order just created so that the user knows
        model.addAttribute("purchaseOrder", purchaseOrder);

        if (purchaseOrder != null) {
            model.addAttribute("message", purchaseOrder);
        }

        return "redirect:/purchases";
    }
}
