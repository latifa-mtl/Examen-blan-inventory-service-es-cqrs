package moutawakil.latifa.inventoryservice.coreapi.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;

public record UpdateProductCommand(
        @TargetAggregateIdentifier String id,
        String name,
        BigDecimal price,
        String categoryId
) {
}
