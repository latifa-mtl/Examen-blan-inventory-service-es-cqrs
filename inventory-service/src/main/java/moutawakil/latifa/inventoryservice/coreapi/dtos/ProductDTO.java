package moutawakil.latifa.inventoryservice.coreapi.dtos;

import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;

import java.math.BigDecimal;

public record ProductDTO(
        String id,
        String name,
        BigDecimal price,
        int quantity,
        ProductState state,
        String categoryId,
        String categoryName
) {
}
