package com.carello.order.exception;

import lombok.Data;

@Data
public class CreateOrderException extends RuntimeException {
  private final String message;
}
