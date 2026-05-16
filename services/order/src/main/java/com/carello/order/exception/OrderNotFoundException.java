package com.carello.order.exception;

import lombok.Data;

@Data
public class OrderNotFoundException extends RuntimeException{
    private final String msg;
}
