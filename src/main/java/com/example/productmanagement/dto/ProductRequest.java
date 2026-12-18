package com.example.productmanagement.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO for incoming data (POST / PUT). Validation rules live here.
 * A Java record is an immutable data class (Java 16+).
 */
public record ProductRequest(

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name must be at most 100 characters")
        String name,

        @Size(max = 500, message = "Description must be at most 500 characters")
        String description,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than 0")
        BigDecimal price,

        @NotNull(message = "Quantity is required")
        @Min(value = 0, message = "Quantity cannot be negative")
        Integer quantity,

        String category
) {
}
