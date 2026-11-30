package moutawakil.latifa.inventoryservice.coreapi.events;

public record ProductStockUpdatedEvent(String id, int quantityChange, int newQuantity) {
}
