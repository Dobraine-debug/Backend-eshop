package se.yrgo.orderSystem.data;

import org.springframework.data.jpa.repository.JpaRepository;
import se.yrgo.orderSystem.domain.Supplier;

import java.util.List;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    List<Supplier> findByName(String name);
}
