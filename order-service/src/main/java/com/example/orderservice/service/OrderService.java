package com.example.orderservice.service;

import com.example.orderservice.customer.CustomerDto;
import com.example.orderservice.customer.CustomerLookupService;
import com.example.orderservice.dto.OrderDto;
import com.example.orderservice.dto.ResponseDto;
import com.example.orderservice.dtoMapper.DtoMapper;
import com.example.orderservice.entity.Order;
import com.example.orderservice.exceptions.CustomerNotFoundException;
import com.example.orderservice.exceptions.OrderDoesNotExistException;
import com.example.orderservice.repo.OrderRepo;
import feign.FeignException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepo orderRepo;
    private final CustomerLookupService customerLookupService;

    public OrderService(OrderRepo orderRepo, CustomerLookupService customerLookupService) {
        this.orderRepo = orderRepo;
        this.customerLookupService = customerLookupService;
    }

    public OrderDto getOrder(Long id) {
        return orderRepo.findById(id).map(DtoMapper::mapToDto).orElseThrow(()
                -> new OrderDoesNotExistException(id));
    }

    public ResponseDto getOrderDetails(Long id) {
        OrderDto orderDto = orderRepo.findById(id).map(DtoMapper::mapToDto).orElseThrow(() -> new OrderDoesNotExistException(id));
        CustomerDto customerDto = customerLookupService.getCustomer(orderDto.customerId());
        return new ResponseDto(orderDto, customerDto);


    }

    public OrderDto updateOrder(OrderDto orderDto) {
        Order order = DtoMapper.mapToOrder(orderDto);
        try {
            CustomerDto customerDto = customerLookupService.getCustomer(orderDto.customerId());
            order.setCustomerId(customerDto.id());
            orderRepo.save(order);
            return orderDto;
        } catch (FeignException.NotFound e) {
            throw new CustomerNotFoundException(
            );

        }
    }

    public List<OrderDto> getOrdersByPrice(double price) {
        return orderRepo.findAll().stream().filter(order -> order.getPrice() >= price).
                map(DtoMapper::mapToDto).toList();
    }
}
