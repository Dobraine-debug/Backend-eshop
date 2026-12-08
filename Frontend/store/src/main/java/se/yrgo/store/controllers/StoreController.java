package se.yrgo.store.controllers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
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
        String search = "";
        model.addAttribute("categories", categories);
        model.addAttribute("search", search);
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
    @RequestMapping("/store/product/{id}")
    public String getProduct(@PathVariable String id, Model model){
        List<Category> categories = restClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        Long productId = Long.valueOf(id);
        Product product = restClient.get()
                .uri("/warehouse/product/" + productId)
                .retrieve()
                .body(Product.class);
        model.addAttribute("product", product);
        model.addAttribute("categories", categories);
        return "product";
    }

    @RequestMapping(value = "/store/search", method = RequestMethod.POST)
    public String searchProducts(@RequestParam("search") String searchText, Model model){
        List<Product> products = new ArrayList<>();
        if(searchText != null && !searchText.isEmpty()){
             products = restClient.get()
                    .uri("/warehouse/search/" + searchText.toLowerCase().trim())
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});
        }
        List<Category> categories = restClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        model.addAttribute("products", products);
        model.addAttribute("categories", categories);
        model.addAttribute("searchText", searchText);
        return "search";

    }


}
