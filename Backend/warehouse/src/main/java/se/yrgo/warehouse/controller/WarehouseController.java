package se.yrgo.warehouse.controller;

import se.yrgo.warehouse.data.dto.CategoryDto;
import se.yrgo.warehouse.data.dto.ProductDto;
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

    public WarehouseController(WarehouseService service) {
        this.service = service;
    }

    @GetMapping("/products")
    List<Product> getProducts() {
        return service.getAllProducts();
    }

    @PostMapping("/products")
    ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product newProduct = service.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

    @GetMapping("/categories")
    List<CategoryDto> getCategories() {
        List<Category> results = service.getAllCategories();
        List<CategoryDto> categories = new ArrayList<>();
        for (Category result : results) {
            CategoryDto newCategory = new CategoryDto();
            newCategory.setName(result.getName());
            List<SubcategoryDto> subcategories = new ArrayList<>();
            List<SubCategory> subs = result.getSubcategories();
            for (SubCategory sub : subs) {
                SubcategoryDto newSub = new SubcategoryDto(sub.getName());
                subcategories.add(newSub);
            }
            newCategory.setSubcategories(subcategories);
            categories.add(newCategory);
        }
        return categories;
    }

    @PostMapping("/categories")
    ResponseEntity<Category> createCategory(@RequestBody Category category) {
        Category newCategory = service.createCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCategory);
    }

    @GetMapping("/subcategories")
    List<SubCategory> getSubCategories() {
        return service.getAllSubCategories();
    }

    @PostMapping("/subcategories")
    ResponseEntity<SubCategory> createCategory(@RequestBody SubCategory subCategory) {
        SubCategory newSubCategory = service.createSubCategory(subCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(newSubCategory);
    }

    @GetMapping("/connect-category")
    void connect(@RequestParam Long categoryId, @RequestParam Long subCategoryId) {
        Optional<Category> optCategory = service.getCategory(categoryId);
        Optional<SubCategory> optSubCategory = service.getSubCategory(subCategoryId);
        Category category = optCategory.get();
        SubCategory subCategory = optSubCategory.get();
        subCategory.setCategory(category);
        service.createSubCategory(subCategory);
    }

    @GetMapping("/category/{category}")
    List<ProductDto> getProductsByCategory(@PathVariable String category) {
        List<Product> results = service.findProductByCategory(category);
        List<ProductDto> products = new ArrayList<>();
        for (Product result : results) {
            ProductDto product = new ProductDto();
            product.setId(result.getId());
            product.setName(result.getName());
            product.setCategory(result.getCategory().getName());
            product.setSubcategory(result.getSubcategory().getName());
            product.setPrice(result.getPrice());
            product.setShelf(result.getShelf().getId().toString());
            product.setInStock(result.getInStock());
            product.setDescription(result.getDescription());
            products.add(product);
        }
        return products;
    }

    @GetMapping("/subcategory/{subcategory}")
    List<ProductDto> getProductsBySubcategory(@PathVariable String subcategory) {
        List<Product> results = service.findProductBySubcategory(subcategory);
        List<ProductDto> products = new ArrayList<>();
        for (Product result : results) {
            ProductDto product = new ProductDto();
            product.setId(result.getId());
            product.setName(result.getName());
            product.setCategory(result.getCategory().getName());
            product.setSubcategory(result.getSubcategory().getName());
            product.setPrice(result.getPrice());
            product.setShelf(result.getShelf().getId().toString());
            product.setInStock(result.getInStock());
            product.setDescription(result.getDescription());
            products.add(product);
        }
        return products;
    }

    @GetMapping("product/{product}")
    ProductDto getProduct(@PathVariable Long product) {
        Product result = service.findProductById(product)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product with id " + product + " not found"));
        ProductDto dto = new ProductDto();
        dto.setId(result.getId());
        dto.setName(result.getName());
        dto.setCategory(result.getCategory().getName());
        dto.setSubcategory(result.getSubcategory().getName());
        dto.setPrice(result.getPrice());
        dto.setShelf(result.getShelf().getId().toString());
        dto.setInStock(result.getInStock());
        dto.setDescription(result.getDescription());
        return dto;
    }

    @GetMapping("/search/{searchText}")
    List<ProductDto> searchProducts(@PathVariable String searchText) {
        List<Product> results = service.searchProducts(searchText);
        List<ProductDto> products = new ArrayList<>();
        for (Product result : results) {
            ProductDto product = new ProductDto();
            product.setId(result.getId());
            product.setName(result.getName());
            product.setCategory(result.getCategory().getName());
            product.setSubcategory(result.getSubcategory().getName());
            product.setPrice(result.getPrice());
            product.setShelf(result.getShelf().getId().toString());
            product.setInStock(result.getInStock());
            product.setDescription(result.getDescription());
            products.add(product);
        }
        return products;
    }

    @GetMapping("/product-list")
    List<String> getProductList() {
        List<Product> results = service.getAllProducts();
        List<String> products = new ArrayList<>();
        for (Product result : results) {
            String line = result.getId() + " - " + result.getName();
            products.add(line);
        }
        return products;
    }
}
