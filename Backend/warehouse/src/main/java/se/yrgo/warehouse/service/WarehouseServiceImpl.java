package se.yrgo.warehouse.service;

import se.yrgo.warehouse.data.CategoryRepository;
import se.yrgo.warehouse.data.ProductRepository;
import se.yrgo.warehouse.data.SubcategoryRepository;
import se.yrgo.warehouse.domain.Category;
import se.yrgo.warehouse.domain.Product;
import org.springframework.stereotype.Service;
import se.yrgo.warehouse.domain.SubCategory;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseServiceImpl implements WarehouseService {
    private ProductRepository productData;
    private CategoryRepository categoryData;
    private SubcategoryRepository subCategoryData;

    public WarehouseServiceImpl(ProductRepository productData, CategoryRepository categoryData,
                                SubcategoryRepository subCategoryData){
        this.productData = productData;
        this.categoryData = categoryData;
        this.subCategoryData = subCategoryData;
    }

    @Override
    public List<Product> getAllProducts() {
        return productData.findAll();
    }

    @Override
    public Product searchProduct(String name) {
        return productData.getByName(name);
    }

    @Override
    public Product createProduct(Product product) {
        return productData.save(product);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryData.findAll();
    }

    @Override
    public Optional<Category> getCategory(Long id) {
        return categoryData.findById(id);
    }

    @Override
    public Category createCategory(Category category) {
        return categoryData.save(category);
    }

    @Override
    public List<SubCategory> getAllSubCategories() {
        return subCategoryData.findAll();
    }

    @Override
    public Optional<SubCategory> getSubCategory(Long id) {
        return subCategoryData.findById(id);
    }

    @Override
    public SubCategory createSubCategory(SubCategory subCategory) {
        return subCategoryData.save(subCategory);
    }

    @Override
    public List<Product> findProductByCategory(String category) {
        Category search = categoryData.findCategoryByName(category);
        return productData.getAllByCategory(search);
    }

    @Override
    public List<Product> findProductBySubcategory(String subcategory) {
        SubCategory search = subCategoryData.findSubCategoryByName(subcategory);
        return productData.getAllBySubcategory(search);
    }

    @Override
    public Optional<Product> findProductById(Long id) {
        Optional<Product> product = productData.findById(id);
        return product;
    }

    @Override
    public List<Product> searchProducts(String search) {
        List<Product> products = productData.searchProducts(search);
        return products;
    }
}
