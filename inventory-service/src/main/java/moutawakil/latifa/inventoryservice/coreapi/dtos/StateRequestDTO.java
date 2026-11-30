package moutawakil.latifa.inventoryservice.coreapi.dtos;

import jakarta.validation.constraints.NotNull;
import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;

public record StateRequestDTO(@NotNull ProductState state) {
}
