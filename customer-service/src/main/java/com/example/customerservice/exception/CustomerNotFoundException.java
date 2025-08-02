package com.example.customerservice.exception;

import lombok.Getter;

@Getter
public class CustomerNotFoundException extends RuntimeException{
    private final Long customerId;

    public CustomerNotFoundException(Long customerId) {
        super("Customer not found for id: " + customerId);
        this.customerId = customerId;
    }
    public CustomerNotFoundException(String message, Long customerId) {
        super(message);
        this.customerId = customerId;
    }

    public CustomerNotFoundException(String message) {
        super(message);
        this.customerId = null;
    }
}