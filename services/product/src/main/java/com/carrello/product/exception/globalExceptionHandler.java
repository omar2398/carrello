package com.carrello.product.exception;

import com.carrello.product.record.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class globalExceptionHandler {
  @ExceptionHandler(ProductNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleProductNotFoundException(
      ProductNotFoundException ex) {
    HashMap<String, Object> response = new HashMap<>();
    response.put("status", HttpStatus.NOT_FOUND);
    response.put("msg", ex.getMessage());
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }

  @ExceptionHandler(ProductPurchaseException.class)
  public ResponseEntity<Map<String, Object>> handleProductPurchaseException(
      ProductPurchaseException ex) {
    HashMap<String, Object> response = new HashMap<>();
    response.put("status", HttpStatus.BAD_REQUEST);
    response.put("msg", ex.getMessage());
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(
      MethodArgumentNotValidException ex) {
    Map<String, String> errors = new HashMap<>();
    ex.getBindingResult()
        .getFieldErrors()
        .forEach(
            (err) -> {
              var field = ((FieldError)err).getField();
              var fieldErr = err.getDefaultMessage();
              errors.put(field, fieldErr);
            });
    return ResponseEntity.badRequest()
        .body(ErrorResponse.builder().errors(errors).status(HttpStatus.BAD_REQUEST).build());
  }
}
