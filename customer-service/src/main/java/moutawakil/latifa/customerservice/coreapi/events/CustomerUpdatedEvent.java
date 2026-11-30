package moutawakil.latifa.customerservice.coreapi.events;

public record CustomerUpdatedEvent(String id, String name, String address, String email, String phone) {
}
