package se.yrgo.store.controllers.ordercontrollers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import se.yrgo.store.controllers.orderdtos.Supplier;

import java.util.List;

@Controller
public class SupplierController {
    private final RestClient restClient;

    public SupplierController() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8085")
                .build();
    }

    @GetMapping("/suppliers")
    public String showSuppliers(Model model) {
        List<Supplier> suppliers = restClient.get()
                .uri("/suppliers")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
        model.addAttribute("suppliers", suppliers);
        return "order-templates/suppliers";
    }

    @GetMapping(value = "/suppliers", params = "id")
    public String getSupplierById(@RequestParam(required = false) Long id, Model model) {

        try {
            Supplier supplier = restClient.get()
                    .uri("/suppliers/{id}", id)
                    .retrieve()
                    .body(Supplier.class);

            model.addAttribute("suppliers", List.of(supplier));
        } catch (HttpClientErrorException.NotFound e) {
            List<Supplier> suppliers = restClient.get()
                    .uri("/suppliers")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("suppliers", suppliers);
            model.addAttribute("errorMessage", "Supplier not found.");
        }

        return "order-templates/suppliers";
    }

    @GetMapping(value = "/suppliers", params = "name")
    public String getSupplierByName(@RequestParam(required = false) String name, Model model) {
        if (name != null) {
            List<Supplier> suppliers = restClient.get()
                    .uri("/suppliers?name={name}", name)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("suppliers", suppliers);
        } else {
            List<Supplier> suppliers = restClient.get()
                    .uri("/suppliers")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            model.addAttribute("suppliers", suppliers);
        }

        return "order-templates/suppliers";
    }

}
