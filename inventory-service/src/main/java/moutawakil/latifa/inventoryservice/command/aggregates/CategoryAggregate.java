package moutawakil.latifa.inventoryservice.command.aggregates;


import moutawakil.latifa.inventoryservice.coreapi.commands.CreateCategoryCommand;
import moutawakil.latifa.inventoryservice.coreapi.commands.UpdateCategoryCommand;
import moutawakil.latifa.inventoryservice.coreapi.events.CategoryCreatedEvent;
import moutawakil.latifa.inventoryservice.coreapi.events.CategoryUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CategoryAggregate {

    @AggregateIdentifier
    private String id;

    protected CategoryAggregate() {
        // requis par Axon
    }

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand command) {
        requireName(command.name());
        AggregateLifecycle.apply(new CategoryCreatedEvent(
                command.id(), command.name(), command.description()));
    }

    @CommandHandler
    public void handle(UpdateCategoryCommand command) {
        requireName(command.name());
        AggregateLifecycle.apply(new CategoryUpdatedEvent(
                command.id(), command.name(), command.description()));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        this.id = event.id();
    }

    private static void requireName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom de la catégorie est obligatoire");
        }
    }
}
