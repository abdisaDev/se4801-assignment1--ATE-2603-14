package com.shopwave.exception;

/**
 * Exception thrown when a product id cannot be resolved.
 */
public class ProductNotFoundException extends RuntimeException {

    // Keep the id for diagnostics and structured error reporting.
    private final Long productId;

    public ProductNotFoundException(Long id) {
        // Default message used by REST error handlers.
        super("Product not found with id: " + id);
        this.productId = id;
    }

    public Long getProductId() {
        return productId;
    }

    /**
     * Creates a new instance with a custom message.
     */
    public ProductNotFoundException(String message, Long id) {
        super(message);
        this.productId = id;
    }
}
