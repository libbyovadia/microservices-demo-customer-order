package com.example.customer_service.controller;

import com.example.customer_service.dto.CustomerDto;
import com.example.customer_service.dto.ResponseDto;
import com.example.customer_service.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;

    }

    @PostMapping("/add")
    public ResponseEntity<ResponseDto> addCustomer(@RequestBody CustomerDto customerDto) {
        return ResponseEntity.ok(
                new ResponseDto(customerService.addCustomer(customerDto), HttpStatus.OK));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> addCustomer(@PathVariable Integer customerId) {
        return ResponseEntity.ok(customerService.getCustomerById(customerId));
    }
}
