package moutawakil.latifa.inventoryservice.coreapi.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;

public record CreateProductCommand(
        @TargetAggregateIdentifier String id,
        String name,
        BigDecimal price,
        int quantity,
        String categoryId
) {
}
