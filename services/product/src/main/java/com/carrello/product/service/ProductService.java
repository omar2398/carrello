package com.carrello.product.service;

import com.carrello.product.exception.ProductNotFoundException;
import com.carrello.product.mapper.ProductMapper;
import com.carrello.product.record.ProductPurchaseRequest;
import com.carrello.product.record.ProductPurchaseResponse;
import com.carrello.product.record.ProductRequest;
import com.carrello.product.record.ProductResponse;
import com.carrello.product.repsitory.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
  private final ProductMapper mapper;
  private final ProductRepo repo;

  public Integer createProduct(ProductRequest request) {
    return repo.save(mapper.toProduct(request)).getId();
  }

  //@ToDo
  public List<ProductPurchaseResponse> purchaseProducts(List<ProductPurchaseRequest> request) {
    return null;
  }

  public ProductResponse findById(Integer id) {
    return repo.findById(id)
        .map(mapper::toProductResponse)
        .orElseThrow(() -> new ProductNotFoundException("Product not found"));
  }

  public List<ProductResponse> findAll() {
    return repo.findAll().stream().map(mapper::toProductResponse).toList();
  }
}
