package com.example.customer_service.dto;

import org.springframework.http.HttpStatus;

public record ErrorDto(String msg, HttpStatus status) {
}
