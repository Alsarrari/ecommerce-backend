package com.ecommerce.inventory.entity;

import com.ecommerce.product.entity.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "inventories")
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "inventory_id")
    private Long id;
    @OneToOne
    @JoinColumn(name = "product_id",unique = true,nullable = false)
    private Product product;
    @Column(nullable = false)
    private Integer quantity = 0;
    @Column(nullable = false)
    private Integer reservedQuantity = 0;
    private LocalDateTime updatedAt;
    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        updatedAt = LocalDateTime.now();
    }

}
