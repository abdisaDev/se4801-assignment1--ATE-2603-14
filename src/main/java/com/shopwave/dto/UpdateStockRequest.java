package com.shopwave.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request payload for stock adjustments.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStockRequest {
    // Positive for restock, negative for decrement.
    private int delta;
}
