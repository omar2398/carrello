package com.carrello.product.record;

import com.carrello.product.entity.Category;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        @NotNull(message = "Description can not be null")
        String description,
        @Positive(message = "price should be positive")
        BigDecimal price,
        @Min(value = 1, message = "Quantity can't be less than 1")
        @NotNull(message = "product stock can't be null")
        Integer availableQuantity,
        @NotNull(message = "category can not be null")
        Integer category_id
) {}
