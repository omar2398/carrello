package com.carrello.product.service;

import com.carrello.product.exception.ProductNotFoundException;
import com.carrello.product.exception.ProductPurchaseException;
import com.carrello.product.mapper.ProductMapper;
import com.carrello.product.record.ProductPurchaseRequest;
import com.carrello.product.record.ProductPurchaseResponse;
import com.carrello.product.record.ProductRequest;
import com.carrello.product.record.ProductResponse;
import com.carrello.product.repsitory.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
  private final ProductMapper mapper;
  private final ProductRepo repo;

  public Integer createProduct(ProductRequest request) {
    return repo.save(mapper.toProduct(request)).getId();
  }

  public List<ProductPurchaseResponse> purchaseProducts(List<ProductPurchaseRequest> request) {
    var productIds = request.stream().map(ProductPurchaseRequest::productId).toList();
    var storedProducts = repo.findAllIdInWithOrder(productIds);
    // This better than iterating over all the product to detect which one is missing.
    if (productIds.size() != storedProducts.size()) {
      throw new ProductPurchaseException("One or more products doesn't exists");
    }

    var storedRequest =
        request.stream().sorted(Comparator.comparing(ProductPurchaseRequest::productId)).toList();
    var purchasedProducts = new ArrayList<ProductPurchaseResponse>();
    for (int i = 0; i < storedProducts.size(); i++) {
      var singleProduct = storedProducts.get(i);
      var singleProductRequest = storedRequest.get(i);

      if (singleProduct.getAvailableQuantity() < singleProductRequest.quantity()) {
        throw new ProductPurchaseException(
            "Insufficient quantity for product: " + singleProductRequest.productId());
      }
      singleProduct.setAvailableQuantity(
          singleProduct.getAvailableQuantity() - singleProductRequest.quantity());
      repo.save(singleProduct);
      purchasedProducts.add(mapper.toProductPurchaseResponse(singleProduct));
    }
    return purchasedProducts;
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
