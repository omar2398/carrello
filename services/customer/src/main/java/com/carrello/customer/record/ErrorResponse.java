package com.carrello.customer.record;

import lombok.Builder;
import org.springframework.http.HttpStatus;

import java.util.Map;

@Builder
public record ErrorResponse(
        Map<String, String> errors,
        HttpStatus status
) {}
