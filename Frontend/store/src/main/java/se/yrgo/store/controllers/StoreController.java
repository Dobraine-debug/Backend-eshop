package se.yrgo.store.controllers;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;

import java.lang.reflect.GenericArrayType;
import java.util.Arrays;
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
}
