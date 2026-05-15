package com.carello.order.service;

import com.carello.order.mapper.OrderLineMapper;
import com.carello.order.record.OrderLineRequest;
import com.carello.order.repsitory.OrderLineRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderLineService {
    private final OrderLineRepo repo;
    private final OrderLineMapper mapper;

    public Integer saveOrderLine(OrderLineRequest orderLineRequest) {
        var savedOrderLine = repo.save(mapper.toOrderLine(orderLineRequest));
        return savedOrderLine.getId();
    }
}
