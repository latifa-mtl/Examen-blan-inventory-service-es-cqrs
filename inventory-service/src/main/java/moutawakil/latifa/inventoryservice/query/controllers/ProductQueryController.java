package moutawakil.latifa.inventoryservice.query.controllers;


import moutawakil.latifa.inventoryservice.coreapi.dtos.ProductDTO;
import moutawakil.latifa.inventoryservice.coreapi.dtos.ProductListDTO;
import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;
import moutawakil.latifa.inventoryservice.coreapi.queries.GetAllProductsQuery;
import moutawakil.latifa.inventoryservice.coreapi.queries.GetProductByIdQuery;
import moutawakil.latifa.inventoryservice.coreapi.queries.GetProductsByStateQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/products")
public class ProductQueryController {

    private final QueryGateway queryGateway;

    public ProductQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<ProductDTO>> all(@RequestParam(required = false) ProductState state) {
        Object query = state == null ? new GetAllProductsQuery() : new GetProductsByStateQuery(state);
        return queryGateway
                .query(query, ResponseTypes.instanceOf(ProductListDTO.class))
                .thenApply(ProductListDTO::products);
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<ProductDTO>> byId(@PathVariable String id) {
        return queryGateway
                .query(new GetProductByIdQuery(id), ResponseTypes.instanceOf(ProductDTO.class))
                .thenApply(dto -> dto == null
                        ? ResponseEntity.notFound().build()
                        : ResponseEntity.ok(dto));
    }
}
