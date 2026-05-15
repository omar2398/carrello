package com.carello.order.mapper;

import com.carello.order.entity.Order;
import com.carello.order.entity.OrderLine;
import com.carello.order.record.OrderLineRequest;
import org.springframework.stereotype.Component;

@Component
public class OrderLineMapper {
  public OrderLine toOrderLine(OrderLineRequest request) {
    return OrderLine.builder()
        .quantity(request.quantity())
        .product_id(request.productId())
        .id(request.id())
        .order(Order.builder().id(request.orderId()).build())
        .build();
  }
}
