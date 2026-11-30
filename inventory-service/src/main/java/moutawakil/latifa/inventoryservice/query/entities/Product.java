package moutawakil.latifa.inventoryservice.query.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import moutawakil.latifa.inventoryservice.coreapi.enums.ProductState;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    private String id;
    private String name;
    @Column(precision = 19, scale = 2)
    private BigDecimal price;
    private int quantity;
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private ProductState state;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Category category;
}
