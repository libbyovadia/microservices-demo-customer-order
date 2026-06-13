package com.example.orderservice.dto;

public record OrderDto(String title, String description, double price, long customerId) {
}
