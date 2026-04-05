package com.shopwave.model;

/**
 * Lifecycle states for orders.
 */
public enum OrderStatus {
    PENDING,    // Order created.
    SHIPPED,    // In transit.
    DELIVERED,  // Delivered to customer.
    CANCELLED   // Cancelled before completion.
}
