package com.example.orderservice.controller;

import com.example.orderservice.dto.OrderDto;
import com.example.orderservice.dto.ResponseDto;
import com.example.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;


    public OrderController(OrderService orderService) {

        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrder(id));

    }

    @GetMapping("/getByPrice/{price}")
    public ResponseEntity<List<OrderDto>> getAllOrders(@PathVariable double price) {
        return ResponseEntity.ok(orderService.getOrdersByPrice(price));
    }

    @GetMapping("/details/{id}")
    public ResponseEntity<ResponseDto> getOrderDetails(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderDetails(id));
    }


    @PostMapping("/update")
    public ResponseEntity<OrderDto> updateOrder(@RequestBody OrderDto orderDto) {

        return ResponseEntity.ok(orderService.updateOrder(orderDto));
    }
}
