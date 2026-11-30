package moutawakil.latifa.inventoryservice.coreapi.dtos;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequestDTO(
        @NotBlank String name,
        String description
) {
}
