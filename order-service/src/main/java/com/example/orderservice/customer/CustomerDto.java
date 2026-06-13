package com.example.orderservice.customer;

public record CustomerDto
        (Long id, String firstName, String lastName, int age, String email, String city) {
}
