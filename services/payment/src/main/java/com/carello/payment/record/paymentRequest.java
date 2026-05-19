package com.carello.payment.record;

import com.carello.payment.enums.PaymentMethod;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record paymentRequest(
        Integer id,
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Integer orderId,
        String orderRef,
        Customer customer
) {}
