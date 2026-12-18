package com.example.productmanagement.dto;

import com.example.productmanagement.entity.Product;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO for outgoing data. We never expose the Entity directly.
 */
public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        String category,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static ProductResponse from(Product p) {
        return new ProductResponse(
                p.getId(), p.getName(), p.getDescription(), p.getPrice(),
                p.getQuantity(), p.getCategory(), p.getCreatedAt(), p.getUpdatedAt());
    }
}
