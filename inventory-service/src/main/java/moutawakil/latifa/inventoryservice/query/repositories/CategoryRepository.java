package moutawakil.latifa.inventoryservice.query.repositories;

import moutawakil.latifa.inventoryservice.query.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
}
