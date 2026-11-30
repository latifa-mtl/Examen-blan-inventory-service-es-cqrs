package moutawakil.latifa.customerservice.coreapi.dtos;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerRequestDTO(
        @NotBlank
        String name,
        @NotBlank
        String address,
        @NotBlank @Email
        String email,
        @NotBlank
        String phone) {}
