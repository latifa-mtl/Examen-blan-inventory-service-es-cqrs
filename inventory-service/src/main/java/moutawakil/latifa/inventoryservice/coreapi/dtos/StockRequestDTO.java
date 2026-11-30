package moutawakil.latifa.inventoryservice.coreapi.dtos;

import jakarta.validation.constraints.NotNull;

public record StockRequestDTO(@NotNull Integer quantityChange) {
}
