package com.example.orderservice.customer;

import com.example.orderservice.exceptions.CustomerServiceUnavailableException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

@Service
public class CustomerLookupService {

    private final CustomerClient customerClient;

    public CustomerLookupService(CustomerClient customerClient) {
        this.customerClient = customerClient;
    }

    @Retry(name = "customerService")
    @CircuitBreaker(name = "customerService", fallbackMethod = "fallback")
    public CustomerDto getCustomer(Long id) {
        return customerClient.getCustomer(id);
    }

    public CustomerDto fallback(Long id, Throwable ex) {
        throw new
                CustomerServiceUnavailableException("customer service unavailable");
    }
}