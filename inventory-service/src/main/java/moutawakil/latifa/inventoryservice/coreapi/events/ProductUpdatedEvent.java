package moutawakil.latifa.inventoryservice.coreapi.events;

import java.math.BigDecimal;

public record ProductUpdatedEvent(String id, String name, BigDecimal price, String categoryId) {
}
