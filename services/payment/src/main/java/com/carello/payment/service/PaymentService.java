package com.carello.payment.service;

import com.carello.payment.kafka.NotificationProducer;
import com.carello.payment.mapper.PaymentMapper;
import com.carello.payment.record.PaymentNotificationRequest;
import com.carello.payment.record.paymentRequest;
import com.carello.payment.repository.PaymentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {
  private final PaymentRepository repo;
  private final PaymentMapper mapper;
  private final NotificationProducer notificationProducer;

  public Integer createPayment(paymentRequest request) {
    var payment = repo.save(mapper.toPayment(request));
    notificationProducer.sendNotification(
        PaymentNotificationRequest.builder()
            .paymentMethod(request.paymentMethod())
            .customerEmail(request.customer().email())
            .customerFirstName(request.customer().firstname())
            .amount(request.amount())
            .customerLastName(request.customer().lastname())
            .orderReference(request.orderRef())
            .build());
    return payment.getId();
  }
}
