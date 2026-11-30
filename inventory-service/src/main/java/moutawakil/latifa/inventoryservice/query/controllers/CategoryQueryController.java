package moutawakil.latifa.inventoryservice.query.controllers;

import moutawakil.latifa.inventoryservice.coreapi.dtos.CategoryDTO;
import moutawakil.latifa.inventoryservice.coreapi.dtos.CategoryListDTO;
import moutawakil.latifa.inventoryservice.coreapi.dtos.ProductDTO;
import moutawakil.latifa.inventoryservice.coreapi.dtos.ProductListDTO;
import moutawakil.latifa.inventoryservice.coreapi.queries.GetAllCategoriesQuery;
import moutawakil.latifa.inventoryservice.coreapi.queries.GetCategoryByIdQuery;
import moutawakil.latifa.inventoryservice.coreapi.queries.GetProductsByCategoryQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/categories")
public class CategoryQueryController {

    private final QueryGateway queryGateway;

    public CategoryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<CategoryDTO>> all() {
        return queryGateway
                .query(new GetAllCategoriesQuery(), ResponseTypes.instanceOf(CategoryListDTO.class))
                .thenApply(CategoryListDTO::categories);
    }

    @GetMapping("/{id}/products")
    public CompletableFuture<List<ProductDTO>> products(@PathVariable String id) {
        return queryGateway
                .query(new GetProductsByCategoryQuery(id), ResponseTypes.instanceOf(ProductListDTO.class))
                .thenApply(ProductListDTO::products);
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<CategoryDTO>> byId(@PathVariable String id) {
        return queryGateway
                .query(new GetCategoryByIdQuery(id), ResponseTypes.instanceOf(CategoryDTO.class))
                .thenApply(dto -> dto == null
                        ? ResponseEntity.notFound().build()
                        : ResponseEntity.ok(dto));
    }


}
