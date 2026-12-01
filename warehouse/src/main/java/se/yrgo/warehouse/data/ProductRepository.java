package se.yrgo.warehouse.data;

import se.yrgo.warehouse.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Product getByName(String name);
}
