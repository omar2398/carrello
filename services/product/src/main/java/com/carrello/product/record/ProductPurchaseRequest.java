package com.carrello.product.record;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductPurchaseRequest(
        @NotNull(message = "Product id is required")
        Integer productId,
        @NotNull(message = "quantity is required")
        @Min(value = 1, message = "Quantity must be greater than 1")
        Integer quantity
) {}
