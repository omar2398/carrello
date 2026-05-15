package com.carello.order.record;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record PurchaseRequest(
        @NotNull(message = "Product is mandatory")
        Integer productId,
        @NotNull(message = "quantity is mandatory")
        Integer quantity
) {}
