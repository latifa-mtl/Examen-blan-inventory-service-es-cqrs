package moutawakil.latifa.inventoryservice.coreapi.events;


import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;

import java.math.BigDecimal;

public record ProductCreatedEvent(
        String id,
        String name,
        BigDecimal price,
        int quantity,
        ProductState state,
        String categoryId
) {
}
