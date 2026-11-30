package moutawakil.latifa.customerservice.coreapi.dtos;

public record CustomerDTO(
        String id,
        String name,
        String address,
        String email,
        String phone) {}
