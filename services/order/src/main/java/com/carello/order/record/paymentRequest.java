package com.carello.order.record;

import com.carello.order.enums.PaymentMethod;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record paymentRequest(
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Integer orderId,
        String orderReference,
        CustomerResponse customer
) {}
