package com.example.orderservice.exceptions;

public class OrderDoesNotExistException extends RuntimeException {
    public OrderDoesNotExistException( Long id ) {
        super("Order with id " + id + " does not exist");
    }
}
