package se.yrgo.warehouse.data;

import se.yrgo.warehouse.domain.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubcategoryRepository extends JpaRepository<SubCategory, Long> {
    SubCategory findSubCategoryByName(String name);
}
