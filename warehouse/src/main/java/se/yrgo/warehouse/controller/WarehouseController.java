package se.yrgo.warehouse.controller;

import se.yrgo.warehouse.data.dto.CategoryDto;
import se.yrgo.warehouse.data.dto.SubcategoryDto;
import se.yrgo.warehouse.domain.Category;
import se.yrgo.warehouse.domain.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.warehouse.domain.SubCategory;
import se.yrgo.warehouse.service.WarehouseService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/warehouse")
public class WarehouseController {
    private final WarehouseService service;

    public WarehouseController(WarehouseService service){this.service = service;}

    @GetMapping("/products")
    List<Product> getProducts(){
        return service.getAllProducts();
    }
    @PostMapping("/products")
    ResponseEntity<Product> createProduct(@RequestBody Product product){
        Product newProduct = service.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }
    @GetMapping("/categories")
    List<CategoryDto> getCategories(){
        List<Category> results = service.getAllCategories();
        List<CategoryDto> categories = new ArrayList<>();
        for(Category result : results){
            CategoryDto newCategory = new CategoryDto();
            newCategory.setName(result.getName());
            List<SubcategoryDto> subcategories = new ArrayList<>();
            List<SubCategory> subs = result.getSubcategories();
            for(SubCategory sub : subs){
                SubcategoryDto newSub = new SubcategoryDto(sub.getName());
                subcategories.add(newSub);
            }
            newCategory.setSubcategories(subcategories);
            categories.add(newCategory);
        }
        return categories;
    }
    @PostMapping("/categories")
    ResponseEntity<Category> createCategory(@RequestBody Category category){
        Category newCategory = service.createCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCategory);
    }
    @GetMapping("/subcategories")
    List<SubCategory> getSubCategories(){
        return service.getAllSubCategories();
    }
    @PostMapping("/subcategories")
    ResponseEntity<SubCategory> createCategory(@RequestBody SubCategory subCategory){
        SubCategory newSubCategory = service.createSubCategory(subCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(newSubCategory);
    }
    @GetMapping("/connect-category")
    void connect(@RequestParam Long categoryId, @RequestParam Long subCategoryId){
        Optional<Category> optCategory = service.getCategory(categoryId);
        Optional<SubCategory> optSubCategory = service.getSubCategory(subCategoryId);
        Category category = optCategory.get();
        SubCategory subCategory = optSubCategory.get();
        subCategory.setCategory(category);
        service.createSubCategory(subCategory);
    }
}
