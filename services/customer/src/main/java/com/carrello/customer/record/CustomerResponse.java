package com.carrello.customer.record;

import com.carrello.customer.entity.Address;
import lombok.Builder;

@Builder
public record CustomerResponse(
         String id,
         String firstname,
         String lastname,
         String email,
         Address address
) {}
