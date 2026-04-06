package com.carrello.customer.service;

import com.carrello.customer.entity.Customer;
import com.carrello.customer.exception.CustomerNotFoundException;
import com.carrello.customer.mapper.CustomerMapper;
import com.carrello.customer.record.CustomerRequest;
import com.carrello.customer.record.CustomerResponse;
import com.carrello.customer.repository.CustomerRepo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {
  private final CustomerRepo repo;
  private final CustomerMapper mapper;

  public String createCustomer(CustomerRequest customerRequest) {
    var customer = repo.save(mapper.toCustomer(customerRequest));
    return null;
  }

  public void updateCustomer(CustomerRequest request) {
    var customer =
        repo.findById(request.id())
            .orElseThrow(() -> new CustomerNotFoundException("User not found"));
    mergeCustomer(customer, request);
    repo.save(mapper.toCustomer(request));
  }

  // Editing the same object dude, to avoid overriding
  private void mergeCustomer(Customer customer, CustomerRequest request) {
    if (StringUtils.isNotBlank(request.firstname())) {
      customer.setFirstname(request.firstname());
    }
    if (StringUtils.isNotBlank(request.lastname())) {
      customer.setLastname(request.lastname());
    }
    if (StringUtils.isNotBlank(request.firstname())) {
      customer.setEmail(request.email());
    }
    if (request.address() != null) {
      customer.setAddress(request.address());
    }
  }

  public List<CustomerResponse> findAll() {
    return repo.findAll().stream().map(mapper::fromCustomer).collect(Collectors.toList());
  }

  public Boolean existsById(String id) {
    return repo.findById(id).isPresent();
  }

  public CustomerResponse findById(String id) {
    return mapper.fromCustomer(
        repo.findById(id).orElseThrow(() -> new CustomerNotFoundException("No customer found")));
  }

  public void deleteCustomer(String id) {
    repo.deleteById(id);
  }
}
