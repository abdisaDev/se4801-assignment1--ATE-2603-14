package com.shopwave.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Persistent product model.
 */
@Entity
@Table(name = "products")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Required product name.
    @NotBlank(message = "Product name is required")
    @Column(nullable = false)
    private String name;

    // Optional long-form description.
    @Column(columnDefinition = "TEXT")
    private String description;

    // Monetary value, stored with scale 2.
    @Positive(message = "Price must be greater than 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Non-negative inventory count.
    @Min(value = 0, message = "Stock cannot be negative")
    @Column(nullable = false)
    private Integer stock;

    // Many products can belong to one category.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    // Insert timestamp managed by Hibernate.
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    /**
     * Utility helper for stock checks.
     *
     * @return true if the stock amount is greater than zero
     */
    public boolean isInStock() {
        return stock != null && stock > 0;
    }
}
