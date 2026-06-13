package com.example.orderservice.exceptions;

public class CustomerServiceUnavailableException extends RuntimeException  {
    public CustomerServiceUnavailableException(String message) {
        super(message);
    }
}
