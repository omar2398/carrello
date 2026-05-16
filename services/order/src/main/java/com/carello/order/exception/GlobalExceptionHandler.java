package com.carello.order.exception;

import org.apache.kafka.common.protocol.types.Field;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.HashMap;

@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<HashMap<String, Object>> handleFieldsValidationExceptions(
      MethodArgumentNotValidException ex) {
    HashMap<String, Object> response = new HashMap<>();
    response.put("status", HttpStatus.BAD_REQUEST);
    ex.getBindingResult()
        .getFieldErrors()
        .forEach(
            (error) -> {
              response.put(error.getField(), error.getDefaultMessage());
            });
    return ResponseEntity.badRequest().body(response);
  }

  @ExceptionHandler(CreateOrderException.class)
  public ResponseEntity<String> handleCreateOrderException(CreateOrderException ex) {
    return ResponseEntity.badRequest().body(ex.getMessage());
  }

  @ExceptionHandler(OrderNotFoundException.class)
  public ResponseEntity<String> handleOrderNotFoundException(OrderNotFoundException ex) {
    return ResponseEntity.badRequest().body(ex.getMessage());
  }
}
