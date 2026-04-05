package com.shopwave.service;

import com.shopwave.dto.CreateProductRequest;
import com.shopwave.dto.ProductDTO;
import com.shopwave.exception.ProductNotFoundException;
import com.shopwave.mapper.ProductMapper;
import com.shopwave.model.Category;
import com.shopwave.model.Product;
import com.shopwave.repository.CategoryRepository;
import com.shopwave.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for product business operations.
 *
 * Transaction boundaries are defined at class/method level,
 * and persistence is delegated to repositories.
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    // Dependencies are injected via generated constructor.
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    /**
     * Creates and persists a new product.
     */
    public ProductDTO createProduct(CreateProductRequest request) {
        log.info("Creating product with name: {}", request.getName());

        // Load category only when the request references one.
        Category category = null;
        if (request.getCategoryId() != null) {
            category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Category not found with id: " + request.getCategoryId()));
        }

        // Convert request payload into entity model.
        Product product = productMapper.toEntity(request, category);

        // Persist and return the saved state.
        Product savedProduct = productRepository.save(product);

        log.info("Product created with id: {}", savedProduct.getId());

        // Convert entity back to API DTO.
        return productMapper.toDTO(savedProduct);
    }

    /**
     * Reads products using pagination metadata from the request.
     */
    @Transactional(readOnly = true)
    public Page<ProductDTO> getAllProducts(Pageable pageable) {
        log.debug("Fetching all products, page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        // Map each entity in the page to its DTO representation.
        return productRepository.findAll(pageable)
                .map(productMapper::toDTO);
    }

    /**
     * Reads one product by id.
     */
    @Transactional(readOnly = true)
    public ProductDTO getProductById(Long id) {
        log.debug("Fetching product with id: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return productMapper.toDTO(product);
    }

    /**
     * Searches products using optional filters.
     */
    @Transactional(readOnly = true)
    public List<ProductDTO> searchProducts(String keyword, BigDecimal maxPrice) {
        log.debug("Searching products - keyword: {}, maxPrice: {}", keyword, maxPrice);

        List<Product> results;

        if (keyword != null && !keyword.isBlank() && maxPrice != null) {
            // Apply both name and price filters.
            results = productRepository.findByNameContainingIgnoreCase(keyword)
                    .stream()
                    .filter(p -> p.getPrice().compareTo(maxPrice) <= 0)
                    .collect(Collectors.toList());

        } else if (keyword != null && !keyword.isBlank()) {
            // Apply keyword filter only.
            results = productRepository.findByNameContainingIgnoreCase(keyword);

        } else if (maxPrice != null) {
            // Apply max price filter only.
            results = productRepository.findByPriceLessThanEqual(maxPrice);

        } else {
            // No filter provided; return all products.
            results = productRepository.findAll();
        }

        // Convert entities to DTOs for API response.
        return results.stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Updates stock by applying a positive or negative delta.
     */
    public ProductDTO updateStock(Long id, int delta) {
        log.info("Updating stock for product id: {}, delta: {}", id, delta);

        // Ensure the target product exists.
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        int newStock = product.getStock() + delta;

        // Business rule: resulting stock cannot be negative.
        if (newStock < 0) {
            throw new IllegalArgumentException(
                    "Insufficient stock. Current stock: " + product.getStock()
                    + ", attempted change: " + delta
                    + ". Stock cannot go negative.");
        }

        product.setStock(newStock);

        // Persist updated stock value.
        Product updatedProduct = productRepository.save(product);

        log.info("Stock updated for product id: {}. New stock: {}", id, newStock);

        return productMapper.toDTO(updatedProduct);
    }

    /**
     * Deletes a product by id.
     */
    public void deleteProduct(Long id) {
        log.info("Deleting product with id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        
        productRepository.delete(product);
        log.info("Successfully deleted product with id: {}", id);
    }

}
