package com.carello.order.record;

import jakarta.validation.constraints.NotNull;

public record OrderLineRequest(
    Integer id,
    @NotNull(message = "order id is mandatory")
    Integer orderId,
    @NotNull(message = "Product id is mandatory")
    Integer productId,
    @NotNull(message = "quantity is mandatory")
    Integer quantity
) {}
