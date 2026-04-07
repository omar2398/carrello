package com.carrello.product.mapper;

import com.carrello.product.entity.Category;
import com.carrello.product.entity.Product;
import com.carrello.product.record.ProductRequest;
import com.carrello.product.record.ProductResponse;
import lombok.Builder;

@Builder
public class ProductMapper {
  public Product toProduct(ProductRequest request) {
    return Product.builder()
        .name(request.name())
        .price(request.price())
        .availableQuantity(request.availableQuantity())
        .description(request.description())
        .category(Category.builder().id(request.category_id()).build())
        .build();
  }

  public ProductResponse toProductResponse(Product product) {
    return ProductResponse.builder()
        .category_id(product.getCategory().getId())
        .description(product.getDescription())
        .id(product.getId())
        .availableQuantity(product.getAvailableQuantity())
        .name(product.getName())
        .price(product.getPrice())
        .build();
  }
}
