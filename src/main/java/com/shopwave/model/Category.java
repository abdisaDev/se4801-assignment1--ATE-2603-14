package com.shopwave.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * Product category model.
 */
@Entity
@Table(name = "categories")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    // Auto-generated primary key.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Required display name.
    @NotBlank(message = "Category name cannot be blank")
    @Column(nullable = false)
    private String name;

    // Optional description.
    @Column(columnDefinition = "TEXT")
    private String description;
}
