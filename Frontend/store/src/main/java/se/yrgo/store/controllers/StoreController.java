package se.yrgo.store.controllers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
                .baseUrl("http://host.docker.internal:8090")
                .build();
    }

    private boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || AnonymousAuthenticationToken.class.
                isAssignableFrom(authentication.getClass())) {
            return false;
        }
        return authentication.isAuthenticated();
    }

    @RequestMapping("/store")
    public String getStore(Model model) {
        String search = "";
        model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);
        return "store";
    }

    @RequestMapping("/store/category/{category}")
    public String searchByCategory(@PathVariable String category, Model model){
        List<Product> products = restClient.get()
                .uri("/warehouse/category/" + category)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        model.addAttribute("products", products);
        model.addAttribute("categoryName", category);
        model.addAttribute("categories", getCategories());
        return "category";
    }

    @RequestMapping("/store/subcategory/{subcategory}")
    public String searchBySubcategory(@PathVariable String subcategory, Model model){
        List<Product> products = restClient.get()
                .uri("/warehouse/subcategory/" + subcategory)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
        model.addAttribute("products", products);
        model.addAttribute("subcategoryName", subcategory);
        model.addAttribute("categories", getCategories());
        return "subcategory";
    }
    @RequestMapping("/store/product/{id}")
    public String getProduct(@PathVariable String id, Model model){
        Long productId = Long.valueOf(id);
        Product product = restClient.get()
                .uri("/warehouse/product/" + productId)
                .retrieve()
                .body(Product.class);
        model.addAttribute("product", product);
        model.addAttribute("categories", getCategories());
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
        model.addAttribute("products", products);
        model.addAttribute("categories", getCategories());
        model.addAttribute("searchText", searchText);
        return "search";

    }
    @RequestMapping("/store/profile/customer-info")
    public String getCustomerInfo(Model model){
        Authentication authentication = getUser();
        assert authentication != null;
        String name = authentication.getName();
        model.addAttribute("categories", getCategories());
        return "customer-info";
    }
    @RequestMapping("/store/profile/order-status")
    public String getOrders(Model model){
        Authentication authentication = getUser();
        assert authentication != null;
        String name = authentication.getName();
        model.addAttribute("categories", getCategories());
        return "order-status";
    }

    @RequestMapping("/store/profile/order-history")
    public String getOldOrders(Model model) {
        Authentication authentication = getUser();
        assert authentication != null;
        String name = authentication.getName();
        model.addAttribute("categories", getCategories());
        return "order-history";
    }

    @RequestMapping("/store/profile/customer-orders")
    public String getCustomerOrders(Model model){
        model.addAttribute("categories", getCategories());
        return "customer-orders";
    }

    @RequestMapping("/store/profile/outgoing-orders")
    public String getOutgoingOrders(Model model){
        model.addAttribute("categories", getCategories());
        return "outgoing-orders";
    }

    @RequestMapping("/store/profile/create-order")
    public String createOrder(Model model){
        model.addAttribute("categories", getCategories());
        return "create-order";
    }

    public Authentication getUser(){
        return SecurityContextHolder.getContext().getAuthentication();
    }

    public List<Category> getCategories(){
        return restClient.get()
                .uri("/warehouse/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }
    @RequestMapping("/store/cart")
    public String getCart(Model model){
        String search = "";
        model.addAttribute("categories", getCategories());
        model.addAttribute("search", search);
        return "cart";

    }
}
