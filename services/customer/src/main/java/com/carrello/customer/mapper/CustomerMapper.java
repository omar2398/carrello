package com.carrello.customer.mapper;

import com.carrello.customer.entity.Customer;
import com.carrello.customer.record.CustomerRequest;
import com.carrello.customer.record.CustomerResponse;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
  public Customer toCustomer(CustomerRequest request) {
    if (request == null){
      return null;
    }
    return Customer.builder()
        .id(request.id())
        .address(request.address())
        .email(request.email())
        .lastname(request.lastname())
        .firstname(request.firstname())
        .build();
  }


  public CustomerResponse fromCustomer(Customer customer){
    return CustomerResponse.builder()
        .address(customer.getAddress())
        .firstname(customer.getFirstname())
        .lastname(customer.getLastname())
        .email(customer.getEmail())
        .id(customer.getId())
        .build();
  }
}
