package com.example.orderservice.controllerAdvice;

import com.example.orderservice.dto.ErrorDto;
import com.example.orderservice.exceptions.CustomerNotFoundException;
import com.example.orderservice.exceptions.OrderDoesNotExistException;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderDoesNotExistException.class)
    public ResponseEntity<ErrorDto> handleCustomerNotFound(OrderDoesNotExistException e) {
        return new ResponseEntity<ErrorDto>(new ErrorDto(e.getMessage(), HttpStatus.NOT_FOUND), HttpStatus.NOT_FOUND);


    }
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorDto> handleFeignNotFound(CustomerNotFoundException e) {
        return new ResponseEntity<>(
                new ErrorDto(e.getMessage(), HttpStatus.NOT_FOUND),
                HttpStatus.NOT_FOUND
        );
    }
}
