package com.shopwave.mapper;

import com.shopwave.dto.CreateProductRequest;
import com.shopwave.dto.ProductDTO;
import com.shopwave.model.Category;
import com.shopwave.model.Product;
import org.springframework.stereotype.Component;

/**
 * Converts between product entities and DTOs.
 */
@Component
public class ProductMapper {

    /**
     * Maps a {@link Product} to {@link ProductDTO}.
     */
    public ProductDTO toDTO(Product product) {
        if (product == null) {
            return null;
        }

        // Build response DTO from entity fields.
        ProductDTO.ProductDTOBuilder builder = ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .createdAt(product.getCreatedAt());

        // Include category fields only when category exists.
        if (product.getCategory() != null) {
            builder.categoryId(product.getCategory().getId());
            builder.categoryName(product.getCategory().getName());
        }

        return builder.build();
    }

    /**
     * Maps a creation request to a new {@link Product}.
     */
    public Product toEntity(CreateProductRequest request, Category category) {
        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(category)
                .build();
    }
}
