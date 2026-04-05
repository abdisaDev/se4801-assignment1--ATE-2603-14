package com.shopwave.repository;

import com.shopwave.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository for product persistence operations.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Finds products by category id.
     */
    List<Product> findByCategoryId(Long categoryId);

    /**
     * Finds products priced at or below {@code maxPrice}.
     */
    List<Product> findByPriceLessThanEqual(BigDecimal maxPrice);

    /**
     * Performs case-insensitive partial name search.
     */
    List<Product> findByNameContainingIgnoreCase(String keyword);

    /**
     * Finds the highest-priced product.
     */
    Optional<Product> findTopByOrderByPriceDesc();

    /**
     * Counts products linked to a category.
     */
    long countByCategoryId(Long categoryId);
}
