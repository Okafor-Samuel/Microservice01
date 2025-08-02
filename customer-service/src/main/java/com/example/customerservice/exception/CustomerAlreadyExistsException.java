package com.example.customerservice.exception;

public class CustomerAlreadyExistsException extends RuntimeException{
    public CustomerAlreadyExistsException(String message) {
        super("Customer with email " + message + " already exists");
    }
}
