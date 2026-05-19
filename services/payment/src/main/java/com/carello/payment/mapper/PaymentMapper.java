package com.carello.payment.mapper;

import com.carello.payment.entity.Payment;
import com.carello.payment.record.paymentRequest;
import org.springframework.stereotype.Service;

@Service
public class PaymentMapper {
  public Payment toPayment(paymentRequest request) {
    return Payment.builder()
        .paymentMethod(request.paymentMethod())
        .id(request.id())
        .amount(request.amount())
        .orderId(request.orderId())
        .build();
  }
}
