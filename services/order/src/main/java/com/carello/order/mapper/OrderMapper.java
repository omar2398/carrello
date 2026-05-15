package com.carello.order.mapper;

import com.carello.order.entity.Order;
import com.carello.order.record.OrderRequest;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {
  public Order toOrder(OrderRequest request) {
    return Order.builder()
        .id(request.id())
        .customerId(request.customerId())
        .totalAmount(request.totalAmount())
        .reference(request.reference())
        .paymentMethod(request.paymentMethod())
        .build();
  }
}
