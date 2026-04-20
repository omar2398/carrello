package com.carello.order.exception;

import lombok.Data;

@Data
public class CustomerNotFoundException extends RuntimeException {
  private final String message;
}
