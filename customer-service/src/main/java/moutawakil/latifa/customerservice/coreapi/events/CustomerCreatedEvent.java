package moutawakil.latifa.customerservice.coreapi.events;

public record CustomerCreatedEvent(String id, String name, String address, String email, String phone) {
}
