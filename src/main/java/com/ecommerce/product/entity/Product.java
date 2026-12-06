package com.ecommerce.product.entity;

import com.ecommerce.category.entity.Category;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;
    //not accepted null
    @Column(name = "product_name",nullable = false)
    private String name;
    private String description;
    private BigDecimal price;
    //not accepted null and repetition
    @Column(name = "sku_number",unique = true,nullable = false)
    private String sku;
    @ManyToOne
    @JoinColumn(name = "category_id",nullable = false)
    private Category category;

}
