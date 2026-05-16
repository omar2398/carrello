package com.carello.order.record;

import lombok.Builder;

@Builder
public record OrderLineResponse(
        Integer id,
        Integer quantity
) {}
