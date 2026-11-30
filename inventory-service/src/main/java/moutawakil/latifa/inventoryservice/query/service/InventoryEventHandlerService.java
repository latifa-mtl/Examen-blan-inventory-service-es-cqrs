package moutawakil.latifa.inventoryservice.query.service;


import moutawakil.latifa.inventoryservice.coreapi.events.*;
import moutawakil.latifa.inventoryservice.query.entities.Category;
import moutawakil.latifa.inventoryservice.query.entities.Product;
import moutawakil.latifa.inventoryservice.query.repositories.CategoryRepository;
import moutawakil.latifa.inventoryservice.query.repositories.ProductRepository;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Projection : met à jour la base MySQL à partir des événements. */
@Service
@Transactional
@ProcessingGroup("inventory-projection")
public class InventoryEventHandlerService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public InventoryEventHandlerService(CategoryRepository categoryRepository,
                                        ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        categoryRepository.save(new Category(event.id(), event.name(), event.description()));
    }

    @EventHandler
    public void on(CategoryUpdatedEvent event) {
        Category category = categoryRepository.findById(event.id()).orElseThrow();
        category.setName(event.name());
        category.setDescription(event.description());
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        Category category = categoryRepository.findById(event.categoryId()).orElseThrow();
        productRepository.save(new Product(event.id(), event.name(), event.price(),
                event.quantity(), event.state(), category));
    }

    @EventHandler
    public void on(ProductUpdatedEvent event) {
        Product product = findProduct(event.id());
        product.setName(event.name());
        product.setPrice(event.price());
        product.setCategory(categoryRepository.findById(event.categoryId()).orElseThrow());
    }

    @EventHandler
    public void on(ProductStockUpdatedEvent event) {
        findProduct(event.id()).setQuantity(event.newQuantity());
    }

    @EventHandler
    public void on(ProductStateChangedEvent event) {
        findProduct(event.id()).setState(event.state());
    }

    private Product findProduct(String id) {
        return productRepository.findById(id).orElseThrow();
    }
}
