package com.shopwave.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * API response model for product data.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;

    // Flattened category fields for a simple response payload.
    private Long categoryId;
    private String categoryName;

    private LocalDateTime createdAt;

    /**
     * @return true if stock is available.
     */
    public boolean isInStock() {
        return stock != null && stock > 0;
    }
}
