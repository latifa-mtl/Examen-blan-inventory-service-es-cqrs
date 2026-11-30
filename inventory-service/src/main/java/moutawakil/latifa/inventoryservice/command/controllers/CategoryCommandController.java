package moutawakil.latifa.inventoryservice.command.controllers;

import jakarta.validation.Valid;

import moutawakil.latifa.inventoryservice.coreapi.commands.CreateCategoryCommand;
import moutawakil.latifa.inventoryservice.coreapi.commands.UpdateCategoryCommand;
import moutawakil.latifa.inventoryservice.coreapi.dtos.CategoryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/categories")
public class CategoryCommandController {

    private final CommandGateway commandGateway;

    public CategoryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<Map<String, String>> create(@Valid @RequestBody CategoryRequestDTO request) {
        String id = UUID.randomUUID().toString();
        return commandGateway
                .send(new CreateCategoryCommand(id, request.name(), request.description()))
                .thenApply(result -> Map.of("id", id));
    }

    @PutMapping("/{id}")
    public CompletableFuture<Map<String, String>> update(@PathVariable String id,
                                                         @Valid @RequestBody CategoryRequestDTO request) {
        return commandGateway
                .send(new UpdateCategoryCommand(id, request.name(), request.description()))
                .thenApply(result -> Map.of("id", id));
    }
}
