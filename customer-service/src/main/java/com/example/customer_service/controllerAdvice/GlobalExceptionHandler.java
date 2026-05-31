package com.example.customer_service.controllerAdvice;

import com.example.customer_service.dto.ErrorDto;
import com.example.customer_service.dto.ResponseDto;
import com.example.customer_service.exception.CustomerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorDto> handleCustomerNotFound
            (CustomerNotFoundException e) {
        return new ResponseEntity<ErrorDto>(new ErrorDto(e.getMessage(), HttpStatus.NOT_FOUND),
                HttpStatus.NOT_FOUND);


    }
}
