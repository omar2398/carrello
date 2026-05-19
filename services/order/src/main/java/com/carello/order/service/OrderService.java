package com.carello.order.service;

import com.carello.order.client.ProductClient;
import com.carello.order.client.customer.CustomerClient;
import com.carello.order.client.payment.PaymentClient;
import com.carello.order.exception.CreateOrderException;
import com.carello.order.exception.OrderNotFoundException;
import com.carello.order.kafka.OrderProducer;
import com.carello.order.mapper.OrderMapper;
import com.carello.order.record.*;
import com.carello.order.repsitory.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
  private final OrderRepo repo;
  private final CustomerClient customerClient;
  private final ProductClient productClient;
  private final OrderMapper mapper;
  private final OrderLineService orderLineService;
  private final OrderProducer orderProducer;
  private final PaymentClient paymentClient;

  public Integer createOrder(OrderRequest request) {
    // 1- check the customer -> customer service -> using OpenFeign
    var customer =
        customerClient
            .findCustomerById(request.customerId())
            .orElseThrow(
                () ->
                    new CreateOrderException(
                        "This customer not found with id:" + request.customerId()));
    // 2- purchase the products -> product service -> Using rest template for variety of techniques.
    var purchaseProducts = productClient.purchaseProduct(request.products());
    // 3- persist order object
    var order = repo.save(mapper.toOrder(request));
    // 4- persist order lines
    for (PurchaseRequest purchaseRequest : request.products()) {
      orderLineService.saveOrderLine(
          new OrderLineRequest(
              null, order.getId(), purchaseRequest.productId(), purchaseRequest.quantity()));
    }
    // @ToDo
    // 5- start payment proces
    paymentClient.requestOrderPayment(
        paymentRequest
            .builder()
            .orderId(order.getId())
            .orderReference(order.getReference())
            .paymentMethod(request.paymentMethod())
            .amount(request.totalAmount())
            .customer(customer)
            .build());
    // 6- send the order confirmation message to the notification service using Kafk
    orderProducer.sendOrderConfirmation(
        OrderConfirmation.builder()
            .OrderReference(request.reference())
            .totalAmount(request.totalAmount())
            .customer(customer)
            .paymentMethod(request.paymentMethod())
            .products(purchaseProducts)
            .build());

    return order.getId();
  }

  public List<OrderResponse> findAll() {
    return repo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
  }

  public OrderResponse findById(Integer id) {
    return repo.findById(id)
        .map(mapper::toResponse)
        .orElseThrow(() -> new OrderNotFoundException("Order with id:" + id + "is not found"));
  }
}
