package moutawakil.latifa.customerservice.query.service;

import moutawakil.latifa.customerservice.coreapi.dtos.CustomerDTO;
import moutawakil.latifa.customerservice.coreapi.dtos.CustomerListDTO;
import moutawakil.latifa.customerservice.coreapi.queries.GetAllCustomersQuery;
import moutawakil.latifa.customerservice.coreapi.queries.GetCustomerByIdQuery;
import moutawakil.latifa.customerservice.query.entities.Customer;
import moutawakil.latifa.customerservice.query.repositories.CustomerRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerQueryHandlerService {

    private final CustomerRepository repository;

    public CustomerQueryHandlerService(CustomerRepository repository) {
        this.repository = repository;
    }

    @QueryHandler
    public CustomerListDTO handle(GetAllCustomersQuery query) {
        return new CustomerListDTO(repository.findAll().stream().map(this::toDTO).toList());
    }

    @QueryHandler
    public CustomerDTO handle(GetCustomerByIdQuery query) {
        return repository.findById(query.id()).map(this::toDTO).orElse(null);
    }

    private CustomerDTO toDTO(Customer c) {
        return new CustomerDTO(c.getId(), c.getName(), c.getAddress(), c.getEmail(), c.getPhone());
    }
}
