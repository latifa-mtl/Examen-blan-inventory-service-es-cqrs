package moutawakil.latifa.customerservice.query.controllers;

import moutawakil.latifa.customerservice.coreapi.dtos.CustomerDTO;
import moutawakil.latifa.customerservice.coreapi.dtos.CustomerListDTO;
import moutawakil.latifa.customerservice.coreapi.queries.GetAllCustomersQuery;
import moutawakil.latifa.customerservice.coreapi.queries.GetCustomerByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/customers")
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<CustomerDTO>> all() {
        return queryGateway
                .query(new GetAllCustomersQuery(), ResponseTypes.instanceOf(CustomerListDTO.class))
                .thenApply(CustomerListDTO::customers);
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<CustomerDTO>> byId(@PathVariable String id) {
        return queryGateway
                .query(new GetCustomerByIdQuery(id), ResponseTypes.instanceOf(CustomerDTO.class))
                .thenApply(dto -> dto == null
                        ? ResponseEntity.notFound().build()
                        : ResponseEntity.ok(dto));
    }
}
