package com.example.customer_service.mapper;

import com.example.customer_service.dto.CustomerDto;
import com.example.customer_service.entity.Customer;

public class DtoMapper {

    public static Customer DtoToCustomer(CustomerDto customerDto) {
        Customer customer = new Customer();
        customer.setAge(customer.getAge());
        customer.setFirstName(customer.getFirstName());
        customer.setLastName(customer.getLastName());
        customer.setEmail(customer.getEmail());
        customer.setCity(customer.getCity());
        return customer;
    }

    public static CustomerDto CustomerToDto(Customer customer) {
        return new CustomerDto(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getAge(),
                customer.getEmail(),
                customer.getCity()
        );
    }
}
