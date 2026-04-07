package com.carrello.product.controller;

import com.carrello.product.record.ProductPurchaseRequest;
import com.carrello.product.record.ProductPurchaseResponse;
import com.carrello.product.record.ProductRequest;
import com.carrello.product.record.ProductResponse;
import com.carrello.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
  private final ProductService service;

  @PostMapping
  public ResponseEntity<Integer> createProduct(@RequestBody @Valid ProductRequest request) {
    return ResponseEntity.ok(service.createProduct(request));
  }

  @PostMapping("/purchase")
  public ResponseEntity<List<ProductPurchaseResponse>> purchaseProducts(
      @RequestBody List<ProductPurchaseRequest> request) {
    return ResponseEntity.ok(service.purchaseProducts(request));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProductResponse> findProductById(@PathVariable("id") Integer id){
      return ResponseEntity.ok(service.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<ProductResponse>> findAll(){
      return ResponseEntity.ok(service.findAll());
  }
}
