package com.shopwave.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Standard error payload returned by the API.
 */
@Data
@AllArgsConstructor
public class ErrorResponse {

    // Time when the error was generated.
    private LocalDateTime timestamp;

    // Numeric HTTP status code.
    private int status;

    // HTTP reason phrase.
    private String error;

    // Human-readable details.
    private String message;

    // Request path that produced the error.
    private String path;
}
