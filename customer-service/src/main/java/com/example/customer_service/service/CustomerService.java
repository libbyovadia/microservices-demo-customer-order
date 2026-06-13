package com.example.customer_service.service;

import com.example.customer_service.dto.CustomerDto;
import com.example.customer_service.entity.Customer;
import com.example.customer_service.exception.CustomerNotFoundException;
import com.example.customer_service.mapper.DtoMapper;
import com.example.customer_service.repository.CustomerRepo;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepo customerRepo;

    public CustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    public CustomerRepo getCustomerRepo() {
        return customerRepo;
    }

    public CustomerDto addCustomer(CustomerDto customerDto) {
        Customer customer = DtoMapper.DtoToCustomer(customerDto);
        customer = customerRepo.save(customer);
        return customerDto;
    }

    public CustomerDto updateCustomer(CustomerDto customerDto) {
        Customer customer = DtoMapper.DtoToCustomer(customerDto);
        customer = customerRepo.save(customer);
        return customerDto;
    }

    public CustomerDto getCustomerById(Long id) {
        return customerRepo.findById(id)
                .map(DtoMapper::CustomerToDto)
                .orElseThrow(() -> new CustomerNotFoundException(id));


    }


}
