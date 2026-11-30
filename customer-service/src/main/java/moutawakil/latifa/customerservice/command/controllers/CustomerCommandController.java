package moutawakil.latifa.customerservice.command.controllers;

import jakarta.validation.Valid;
import moutawakil.latifa.customerservice.coreapi.commands.CreateCustomerCommand;
import moutawakil.latifa.customerservice.coreapi.commands.DeleteCustomerCommand;
import moutawakil.latifa.customerservice.coreapi.commands.UpdateCustomerCommand;
import moutawakil.latifa.customerservice.coreapi.dtos.CustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customers")
public class CustomerCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public CustomerCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<Map<String, String>> create(@Valid @RequestBody CustomerRequestDTO request) {
        String id = UUID.randomUUID().toString();
        return commandGateway
                .send(new CreateCustomerCommand(id, request.name(), request.address(),
                        request.email(), request.phone()))
                .thenApply(result -> Map.of("id", id));
    }

    @PutMapping("/{id}")
    public CompletableFuture<Map<String, String>> update(@PathVariable String id,
                                                         @Valid @RequestBody CustomerRequestDTO request) {
        return commandGateway
                .send(new UpdateCustomerCommand(id, request.name(), request.address(),
                        request.email(), request.phone()))
                .thenApply(result -> Map.of("id", id));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<Map<String, String>> delete(@PathVariable String id) {
        return commandGateway
                .send(new DeleteCustomerCommand(id))
                .thenApply(result -> Map.of("id", id));
    }

    @GetMapping("/{id}/events")
    public List<?> events(@PathVariable String id) {
        return eventStore.readEvents(id)
                .asStream()
                .map(event -> Map.of(
                        "sequenceNumber", event.getSequenceNumber(),
                        "type", event.getPayloadType().getSimpleName(),
                        "payload", event.getPayload()))
                .toList();
    }
}
