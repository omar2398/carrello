package com.carello.order.record;

import com.carello.order.enums.PaymentMethod;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record OrderRequest(
    Integer id,
    String reference,
    @Positive(message = "Amount must be positive")
    BigDecimal totalAmount,
    @NotNull(message = "Payment method can't be null")
    PaymentMethod paymentMethod,
    @NotNull(message = "Customer Id can't be null")
    @NotBlank(message = "Customer Id can't be null")
    String customerId,
    @NotEmpty(message = "You should at least provides one product")
    List<PurchaseRequest> products
) {}
