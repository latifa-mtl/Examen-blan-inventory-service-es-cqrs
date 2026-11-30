package moutawakil.latifa.inventoryservice.query.repositories;

import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;
import moutawakil.latifa.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {

    List<Product> findByCategoryId(String categoryId);

    List<Product> findByState(ProductState state);
}
