package moutawakil.latifa.inventoryservice.command.aggregates;


import moutawakil.latifa.inventoryservice.coreapi.commands.AdjustProductStockCommand;
import moutawakil.latifa.inventoryservice.coreapi.commands.ChangeProductStateCommand;
import moutawakil.latifa.inventoryservice.coreapi.commands.CreateProductCommand;
import moutawakil.latifa.inventoryservice.coreapi.commands.UpdateProductCommand;
import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;
import moutawakil.latifa.inventoryservice.coreapi.events.ProductCreatedEvent;
import moutawakil.latifa.inventoryservice.coreapi.events.ProductStateChangedEvent;
import moutawakil.latifa.inventoryservice.coreapi.events.ProductStockUpdatedEvent;
import moutawakil.latifa.inventoryservice.coreapi.events.ProductUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;

@Aggregate
public class ProductAggregate {

    @AggregateIdentifier
    private String id;
    private int quantity;
    private ProductState state;

    protected ProductAggregate() {
        // requis par Axon
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        validate(command.name(), command.price(), command.categoryId());
        if (command.quantity() < 0) {
            throw new IllegalArgumentException("La quantité ne peut pas être négative");
        }
        ProductState initialState = command.quantity() > 0 ? ProductState.DISPONIBLE : ProductState.RUPTURE;
        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.id(), command.name(), command.price(),
                command.quantity(), initialState, command.categoryId()));
    }

    @CommandHandler
    public void handle(UpdateProductCommand command) {
        requireNotAbandoned();
        validate(command.name(), command.price(), command.categoryId());
        AggregateLifecycle.apply(new ProductUpdatedEvent(
                command.id(), command.name(), command.price(), command.categoryId()));
    }

    @CommandHandler
    public void handle(AdjustProductStockCommand command) {
        requireNotAbandoned();
        if (command.quantityChange() == 0) {
            throw new IllegalArgumentException("La variation de stock ne peut pas être nulle");
        }
        long result = (long) quantity + command.quantityChange();
        if (result < 0) {
            throw new IllegalStateException("Stock insuffisant : " + quantity + " en stock");
        }
        if (result > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Quantité trop grande");
        }
        int newQuantity = (int) result;
        AggregateLifecycle.apply(new ProductStockUpdatedEvent(
                command.id(), command.quantityChange(), newQuantity));

        // après apply(), les champs de l'agrégat sont déjà à jour
        if (newQuantity == 0 && state == ProductState.DISPONIBLE) {
            AggregateLifecycle.apply(new ProductStateChangedEvent(command.id(), ProductState.RUPTURE));
        } else if (command.quantityChange() > 0 && state != ProductState.DISPONIBLE) {
            AggregateLifecycle.apply(new ProductStateChangedEvent(command.id(), ProductState.DISPONIBLE));
        }
    }

    @CommandHandler
    public void handle(ChangeProductStateCommand command) {
        requireNotAbandoned();
        ProductState target = command.state();
        if (target == null || target == state) {
            throw new IllegalStateException("Le nouvel état doit être différent de l'état actuel : " + state);
        }
        if (target == ProductState.DISPONIBLE && quantity == 0) {
            throw new IllegalStateException("Un produit sans stock ne peut pas être disponible");
        }
        if (target == ProductState.RUPTURE && quantity > 0) {
            throw new IllegalStateException("Un produit avec du stock ne peut pas être en rupture");
        }
        AggregateLifecycle.apply(new ProductStateChangedEvent(command.id(), target));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.id = event.id();
        this.quantity = event.quantity();
        this.state = event.state();
    }

    @EventSourcingHandler
    public void on(ProductStockUpdatedEvent event) {
        this.quantity = event.newQuantity();
    }

    @EventSourcingHandler
    public void on(ProductStateChangedEvent event) {
        this.state = event.state();
    }

    private void requireNotAbandoned() {
        if (state == ProductState.ABANDON) {
            throw new IllegalStateException("Le produit est abandonné et ne peut plus être modifié");
        }
    }

    private static void validate(String name, BigDecimal price, String categoryId) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire");
        }
        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException("Le prix doit être strictement positif");
        }
        if (categoryId == null || categoryId.isBlank()) {
            throw new IllegalArgumentException("La catégorie est obligatoire");
        }
    }
}
