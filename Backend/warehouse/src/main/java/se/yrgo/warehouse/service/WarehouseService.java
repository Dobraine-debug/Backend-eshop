package se.yrgo.warehouse.service;

import se.yrgo.warehouse.domain.Category;
import se.yrgo.warehouse.domain.Product;
import se.yrgo.warehouse.domain.SubCategory;

import java.util.List;
import java.util.Optional;

public interface WarehouseService {
    List<Product> getAllProducts();
    Product searchProduct(String name);
    Product createProduct(Product product);
    List<Category> getAllCategories();
    Optional<Category> getCategory(Long id);
    Category createCategory(Category category);
    List<SubCategory> getAllSubCategories();
    Optional<SubCategory> getSubCategory(Long id);
    SubCategory createSubCategory(SubCategory subCategory);
    List<Product> findProductByCategory(String category);
    List<Product> findProductBySubcategory(String subcategory);
    Optional<Product> findProductById(Long id);
    List<Product> searchProducts(String search);

}
