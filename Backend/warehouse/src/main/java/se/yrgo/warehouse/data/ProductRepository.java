package se.yrgo.warehouse.data;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.yrgo.warehouse.domain.Category;
import se.yrgo.warehouse.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import se.yrgo.warehouse.domain.SubCategory;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Product getByName(String name);

    List<Product> getAllByCategory(Category category);

    List<Product> getAllBySubcategory(SubCategory subcategory);

    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE %:search"+"%")
    List<Product> searchProducts(@Param("search") String search);
}
