package com.example.orderservice.exceptions;

public class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException() {
        super("you are trying to create an order of a not found customer");
    }
}
