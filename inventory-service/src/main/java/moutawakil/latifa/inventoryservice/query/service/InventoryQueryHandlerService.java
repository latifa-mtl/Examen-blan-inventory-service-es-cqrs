package moutawakil.latifa.inventoryservice.query.service;

import moutawakil.latifa.inventoryservice.coreapi.dtos.CategoryDTO;
import moutawakil.latifa.inventoryservice.coreapi.dtos.CategoryListDTO;
import moutawakil.latifa.inventoryservice.coreapi.dtos.ProductDTO;
import moutawakil.latifa.inventoryservice.coreapi.dtos.ProductListDTO;
import moutawakil.latifa.inventoryservice.coreapi.queries.*;
import moutawakil.latifa.inventoryservice.query.entities.Category;
import moutawakil.latifa.inventoryservice.query.entities.Product;
import moutawakil.latifa.inventoryservice.query.repositories.CategoryRepository;
import moutawakil.latifa.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class InventoryQueryHandlerService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public InventoryQueryHandlerService(CategoryRepository categoryRepository,
                                        ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @QueryHandler
    public CategoryListDTO handle(GetAllCategoriesQuery query) {
        return new CategoryListDTO(categoryRepository.findAll().stream().map(this::toDTO).toList());
    }

    @QueryHandler
    public CategoryDTO handle(GetCategoryByIdQuery query) {
        return categoryRepository.findById(query.id()).map(this::toDTO).orElse(null);
    }

    @QueryHandler
    public ProductListDTO handle(GetAllProductsQuery query) {
        return new ProductListDTO(productRepository.findAll().stream().map(this::toDTO).toList());
    }

    @QueryHandler
    public ProductDTO handle(GetProductByIdQuery query) {
        return productRepository.findById(query.id()).map(this::toDTO).orElse(null);
    }

    @QueryHandler
    public ProductListDTO handle(GetProductsByCategoryQuery query) {
        return new ProductListDTO(productRepository.findByCategoryId(query.categoryId())
                .stream().map(this::toDTO).toList());
    }

    @QueryHandler
    public ProductListDTO handle(GetProductsByStateQuery query) {
        return new ProductListDTO(productRepository.findByState(query.state())
                .stream().map(this::toDTO).toList());
    }

    private CategoryDTO toDTO(Category category) {
        return new CategoryDTO(category.getId(), category.getName(), category.getDescription());
    }

    private ProductDTO toDTO(Product product) {
        return new ProductDTO(product.getId(), product.getName(), product.getPrice(),
                product.getQuantity(), product.getState(),
                product.getCategory().getId(), product.getCategory().getName());
    }
}
