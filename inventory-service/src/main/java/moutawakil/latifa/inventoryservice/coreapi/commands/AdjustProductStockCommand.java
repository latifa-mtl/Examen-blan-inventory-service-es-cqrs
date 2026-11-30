package moutawakil.latifa.inventoryservice.coreapi.commands;


import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record AdjustProductStockCommand(
        @TargetAggregateIdentifier String id,
        int quantityChange
) {
}
