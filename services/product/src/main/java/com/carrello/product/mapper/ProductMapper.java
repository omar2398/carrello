package com.carrello.product.mapper;

import com.carrello.product.entity.Category;
import com.carrello.product.entity.Product;
import com.carrello.product.record.ProductPurchaseResponse;
import com.carrello.product.record.ProductRequest;
import com.carrello.product.record.ProductResponse;
import lombok.Builder;
import org.springframework.stereotype.Component;

@Builder
@Component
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
        .categoryId(product.getCategory().getId())
        .description(product.getDescription())
        .id(product.getId())
        .availableQuantity(product.getAvailableQuantity())
        .name(product.getName())
        .price(product.getPrice())
        .categoryName(product.getCategory().getName())
        .categoryDescription(product.getCategory().getDescription())
        .build();
  }

  public ProductPurchaseResponse toProductPurchaseResponse(Product product) {
    return ProductPurchaseResponse.builder()
        .productId(product.getId())
        .description(product.getDescription())
        .name(product.getName())
        .price(product.getPrice())
        .quantity(product.getAvailableQuantity())
        .build();
  }
}
