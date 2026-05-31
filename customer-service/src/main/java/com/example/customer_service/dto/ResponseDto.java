package com.example.customer_service.dto;

import org.springframework.http.HttpStatus;

public record ResponseDto(CustomerDto customerDto, HttpStatus status) {
}
