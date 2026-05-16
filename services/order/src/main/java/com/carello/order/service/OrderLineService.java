package com.carello.order.service;

import com.carello.order.exception.OrderNotFoundException;
import com.carello.order.mapper.OrderLineMapper;
import com.carello.order.record.OrderLineRequest;
import com.carello.order.record.OrderLineResponse;
import com.carello.order.repsitory.OrderLineRepo;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderLineService {
  private final OrderLineRepo repo;
  private final OrderLineMapper mapper;

  public Integer saveOrderLine(OrderLineRequest orderLineRequest) {
    var savedOrderLine = repo.save(mapper.toOrderLine(orderLineRequest));
    return savedOrderLine.getId();
  }

  public List<OrderLineResponse> findByOrderId(Integer orderId) {
    return repo.findAllByOrderId(orderId).stream()
        .map(mapper::toOrderLineResponse)
        .collect(Collectors.toList());
  }
}
