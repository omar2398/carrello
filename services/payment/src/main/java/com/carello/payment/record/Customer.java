package com.carello.payment.record;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

@Validated
public record Customer(
        String id,
        @NotNull(message = "firstname can't be null")
        String firstname,
        @NotNull(message = "lastname can't be null")
        String lastname,
        @NotNull(message = "email can't be null")
        @Email(message = "Email is not valid")
        String email
) {}
