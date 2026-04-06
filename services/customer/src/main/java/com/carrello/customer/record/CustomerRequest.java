package com.carrello.customer.record;

import com.carrello.customer.entity.Address;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record CustomerRequest(
        String id,
        @NotNull(message = "Customer firstname is required")
        String firstname,
        @NotNull(message = "Customer lastname name is required")
        String lastname,
        @NotNull(message = "Customer email is required")
        @Email(message = "Not a valid email address")
        String email,
        Address address
) {}
