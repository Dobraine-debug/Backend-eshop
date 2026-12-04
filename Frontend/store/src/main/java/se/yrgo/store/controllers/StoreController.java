package se.yrgo.store.controllers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;

import java.util.List;

@Controller
public class StoreController {
    private final RestClient restClient;

    public StoreController(){
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8090")
                .build();
    }

    @RequestMapping("/store")
    public String getStore(Model model) {
        List<Category> categories = restClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        model.addAttribute("categories", categories);
        return "store";
    }

    @RequestMapping("/store/category/{category}")
    public String searchByCategory(@PathVariable String category, Model model){
        List<Category> categories = restClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        List<Product> products = restClient.get()
                .uri("/warehouse/category/" + category)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        model.addAttribute("products", products);
        model.addAttribute("categoryName", category);
        model.addAttribute("categories", categories);
        return "category";
    }

    @RequestMapping("/store/subcategory/{subcategory}")
    public String searchBySubcategory(@PathVariable String subcategory, Model model){
        List<Category> categories = restClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        List<Product> products = restClient.get()
                .uri("/warehouse/subcategory/" + subcategory)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        model.addAttribute("products", products);
        model.addAttribute("subcategoryName", subcategory);
        model.addAttribute("categories", categories);
        return "subcategory";
    }


}
