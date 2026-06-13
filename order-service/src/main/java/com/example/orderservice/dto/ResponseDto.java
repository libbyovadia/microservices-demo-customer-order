package com.example.orderservice.dto;

import com.example.orderservice.customer.CustomerDto;

public record ResponseDto(
        OrderDto orderDto,
        CustomerDto customerDto
) {
}
