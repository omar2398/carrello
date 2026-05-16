package com.carello.order.controller;

import com.carello.order.record.OrderLineResponse;
import com.carello.order.service.OrderLineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order-line")
@RequiredArgsConstructor
public class OrderLineController {
    private final OrderLineService service;

    public ResponseEntity<List<OrderLineResponse>> findByOrderId(@PathVariable Integer orderId){
        return ResponseEntity.ok(service.findByOrderId(orderId));
    }

}
