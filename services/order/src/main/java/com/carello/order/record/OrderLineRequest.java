package com.carello.order.record;

import jakarta.validation.constraints.NotNull;

public record OrderLineRequest(
    Object o,
    Integer id,
    @NotNull(message = "Product is mandatory") Integer integer,
    @NotNull(message = "quantity is mandatory") Integer quantity) {}
