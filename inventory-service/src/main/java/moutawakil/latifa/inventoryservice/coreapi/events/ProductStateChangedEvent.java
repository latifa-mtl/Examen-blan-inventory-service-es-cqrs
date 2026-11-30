package moutawakil.latifa.inventoryservice.coreapi.events;


import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;

public record ProductStateChangedEvent(String id, ProductState state) {
}
