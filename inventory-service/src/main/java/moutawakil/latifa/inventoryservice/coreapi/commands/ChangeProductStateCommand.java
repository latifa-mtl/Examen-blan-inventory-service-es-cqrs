package moutawakil.latifa.inventoryservice.coreapi.commands;

import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ChangeProductStateCommand(
        @TargetAggregateIdentifier String id,
        ProductState state
) {
}
