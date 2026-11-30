package moutawakil.latifa.inventoryservice.command.controllers;

import jakarta.validation.Valid;
import moutawakil.latifa.inventoryservice.coreapi.commands.AdjustProductStockCommand;
import moutawakil.latifa.inventoryservice.coreapi.commands.ChangeProductStateCommand;
import moutawakil.latifa.inventoryservice.coreapi.commands.CreateProductCommand;
import moutawakil.latifa.inventoryservice.coreapi.commands.UpdateProductCommand;
import moutawakil.latifa.inventoryservice.coreapi.dtos.*;
import moutawakil.latifa.inventoryservice.coreapi.queries.GetCategoryByIdQuery;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/products")
public class ProductCommandController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public ProductCommandController(CommandGateway commandGateway, QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<Map<String, String>> create(@Valid @RequestBody CreateProductRequestDTO request) {
        String id = UUID.randomUUID().toString();
        return requireCategory(request.categoryId())
                .thenCompose(ok -> commandGateway.send(new CreateProductCommand(
                        id, request.name(), request.price(), request.quantity(), request.categoryId())))
                .thenApply(result -> Map.of("id", id));
    }

    @PutMapping("/{id}")
    public CompletableFuture<Map<String, String>> update(@PathVariable String id,
                                                         @Valid @RequestBody UpdateProductRequestDTO request) {
        return requireCategory(request.categoryId())
                .thenCompose(ok -> commandGateway.send(new UpdateProductCommand(
                        id, request.name(), request.price(), request.categoryId())))
                .thenApply(result -> Map.of("id", id));
    }

    @PutMapping("/{id}/stock")
    public CompletableFuture<Map<String, String>> adjustStock(@PathVariable String id,
                                                              @Valid @RequestBody StockRequestDTO request) {
        return commandGateway
                .send(new AdjustProductStockCommand(id, request.quantityChange()))
                .thenApply(result -> Map.of("id", id));
    }

    @PutMapping("/{id}/state")
    public CompletableFuture<Map<String, String>> changeState(@PathVariable String id,
                                                              @Valid @RequestBody StateRequestDTO request) {
        return commandGateway
                .send(new ChangeProductStateCommand(id, request.state()))
                .thenApply(result -> Map.of("id", id));
    }

    private CompletableFuture<CategoryDTO> requireCategory(String categoryId) {
        return queryGateway
                .query(new GetCategoryByIdQuery(categoryId), ResponseTypes.instanceOf(CategoryDTO.class))
                .thenApply(category -> {
                    if (category == null) {
                        throw new IllegalArgumentException("Catégorie introuvable : " + categoryId);
                    }
                    return category;
                });
    }
}
