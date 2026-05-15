package com.carrello.customer.controller;

import com.carrello.customer.record.CustomerRequest;
import com.carrello.customer.record.CustomerResponse;
import com.carrello.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
  private final CustomerService customerService;

  @PostMapping
  public ResponseEntity<String> createCustomer(@RequestBody @Valid CustomerRequest request) {
    return ResponseEntity.ok(customerService.createCustomer(request));
  }

  @PutMapping
  public ResponseEntity<Void> updateCustomer(@RequestBody @Valid CustomerRequest request){
    customerService.updateCustomer(request);
    return ResponseEntity.accepted().build();
  }

  @GetMapping
  public ResponseEntity<List<CustomerResponse>> findAll(){
    return ResponseEntity.ok(customerService.findAll());
  }

  @GetMapping("/exists/{id}")
  public ResponseEntity<Boolean> existsById(@PathVariable String id){
    return ResponseEntity.ok(customerService.existsById(id));
  }

  @GetMapping("/{id}")
  public ResponseEntity<CustomerResponse> findById(@PathVariable String id){
    return ResponseEntity.ok(customerService.findById(id));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteByID(@PathVariable String id){
    return ResponseEntity.accepted().build();
  }
}
