package com.carello.order.client;

import com.carello.order.exception.CreateOrderException;
import com.carello.order.record.PurchaseRequest;
import com.carello.order.record.PurchaseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.http.HttpMethod.POST;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Component
@RequiredArgsConstructor
public class ProductClient {
  @Value("${application.config.product-url}")
  private String productUrl;

  private final RestTemplate restTemplate;

  public List<PurchaseResponse> purchaseProduct(List<PurchaseRequest> requestBody) {
    HttpHeaders headers = new HttpHeaders();
    headers.set(CONTENT_TYPE, APPLICATION_JSON_VALUE);

    HttpEntity<List<PurchaseRequest>> request = new HttpEntity<>(requestBody, headers);
    ParameterizedTypeReference<List<PurchaseResponse>> responseType =
        new ParameterizedTypeReference<List<PurchaseResponse>>() {};
    ResponseEntity<List<PurchaseResponse>> responseEntity =
        restTemplate.exchange(productUrl + "/purchase", POST, request, responseType);
    if (responseEntity.getStatusCode().isError()) {
      throw new CreateOrderException("Error while processing the product purchase");
    }
    return responseEntity.getBody();
  }
}
