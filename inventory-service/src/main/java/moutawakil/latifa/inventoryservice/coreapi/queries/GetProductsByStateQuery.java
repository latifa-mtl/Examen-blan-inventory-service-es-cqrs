package moutawakil.latifa.inventoryservice.coreapi.queries;

import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;

public record GetProductsByStateQuery(ProductState state) {
}
