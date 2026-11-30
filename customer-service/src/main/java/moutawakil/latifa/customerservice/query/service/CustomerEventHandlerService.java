package moutawakil.latifa.customerservice.query.service;

import moutawakil.latifa.customerservice.coreapi.events.CustomerCreatedEvent;
import moutawakil.latifa.customerservice.coreapi.events.CustomerDeletedEvent;
import moutawakil.latifa.customerservice.coreapi.events.CustomerUpdatedEvent;
import moutawakil.latifa.customerservice.query.entities.Customer;
import moutawakil.latifa.customerservice.query.repositories.CustomerRepository;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@ProcessingGroup("customer-projection")
public class CustomerEventHandlerService {

    private final CustomerRepository repository;

    public CustomerEventHandlerService(CustomerRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        repository.save(new Customer(event.id(), event.name(), event.address(),
                event.email(), event.phone()));
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {
        repository.save(new Customer(event.id(), event.name(), event.address(),
                event.email(), event.phone()));
    }

    @EventHandler
    public void on(CustomerDeletedEvent event) {
        repository.deleteById(event.id());
    }
}
