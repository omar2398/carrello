package com.carrello.product.exception;

import lombok.Data;

@Data
public class ProductPurchaseException extends RuntimeException {
  private final String message;
}
