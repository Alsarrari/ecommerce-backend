package com.ecommerce.category.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "categories")
public class Category {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name = "category_id")
    private Long id;
   @Column(name = "name",unique = true,nullable = false)
    private String name;
   @Column(name = "description")
    private String description;
}
