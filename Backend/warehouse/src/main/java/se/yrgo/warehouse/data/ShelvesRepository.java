package se.yrgo.warehouse.data;

import se.yrgo.warehouse.domain.Shelf;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShelvesRepository extends JpaRepository<Shelf, Long> {
}
