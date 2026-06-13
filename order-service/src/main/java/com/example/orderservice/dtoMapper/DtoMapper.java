package com.example.orderservice.dtoMapper;

import com.example.orderservice.dto.OrderDto;
import com.example.orderservice.entity.Order;

public class DtoMapper {
    public static OrderDto mapToDto(Order order) {
        return new OrderDto(order.getTitle(), order.getDescription(), order.getPrice(), order.getCustomerId());


    }

    public static Order mapToOrder(OrderDto orderDto) {
        Order order = new Order();
        order.setTitle(orderDto.title());
        order.setDescription(orderDto.description());
        order.setPrice(orderDto.price());
        order.setCustomerId(orderDto.customerId());

        return order;
    }
}




