package se.yrgo.store.controllers.ordercontrollers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestClient;

import java.util.List;

@Controller
public class SupplierController {
    private final RestClient restClient;

    public SupplierController(){
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8085")
                .build();
    }

    @GetMapping("/suppliers")
    public String showSuppliers(Model model) {
        List<Supplier> suppliers = restClient.get()
                .uri("/suppliers")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        model.addAttribute("suppliers", suppliers);
        return "order-templates/suppliers";
    }
}
