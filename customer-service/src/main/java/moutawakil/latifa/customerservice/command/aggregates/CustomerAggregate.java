package moutawakil.latifa.customerservice.command.aggregates;

import moutawakil.latifa.customerservice.coreapi.commands.CreateCustomerCommand;
import moutawakil.latifa.customerservice.coreapi.commands.DeleteCustomerCommand;
import moutawakil.latifa.customerservice.coreapi.commands.UpdateCustomerCommand;
import moutawakil.latifa.customerservice.coreapi.events.CustomerCreatedEvent;
import moutawakil.latifa.customerservice.coreapi.events.CustomerDeletedEvent;
import moutawakil.latifa.customerservice.coreapi.events.CustomerUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;

    protected CustomerAggregate() {
    }

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        validate(command.name(), command.email());
        AggregateLifecycle.apply(new CustomerCreatedEvent(command.id(), command.name(),
                command.address(), command.email(), command.phone()));
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand command) {
        validate(command.name(), command.email());
        AggregateLifecycle.apply(new CustomerUpdatedEvent(command.id(), command.name(),
                command.address(), command.email(), command.phone()));
    }

    @CommandHandler
    public void handle(DeleteCustomerCommand command) {
        AggregateLifecycle.apply(new CustomerDeletedEvent(command.id()));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.id = event.id();
    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }

    private static void validate(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Adresse mail invalide");
        }
    }
}