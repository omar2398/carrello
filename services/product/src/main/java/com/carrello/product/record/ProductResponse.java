package com.carrello.product.record;

import lombok.Builder;

import java.math.BigDecimal;
@Builder
public record ProductResponse(
    Integer id,
    String name,
    String description,
    BigDecimal price,
    Integer availableQuantity,
    Integer category_id) {}
