package com.example.orderservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleCustomerNotFound(CustomerNotFoundException ex){
        ProblemDetail problemDetails = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problemDetails.setTitle("Customer Not Found");
        problemDetails.setDetail(ex.getMessage());
        problemDetails.setProperty("customerId", ex.getCustomerId());
        problemDetails.setProperty("errorCode", "CUSTOMER_NOT_FOUND");
        //problemDetails.setProperty("timestamp", Instant.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problemDetails);
    }

    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<ProblemDetail> handleCustomerAlreadyExist(CustomerAlreadyExistsException ex){
        ProblemDetail problemDetails = ProblemDetail.forStatus(HttpStatus.CONFLICT);
        problemDetails.setTitle("Customer Already Exist");
        problemDetails.setDetail(ex.getMessage());
        //problemDetails.setProperty("timestamp", Instant.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(problemDetails);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleGenericException(Exception ex){
        ProblemDetail problemDetails = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problemDetails.setTitle("Internal Server Error");
        problemDetails.setDetail(ex.getMessage());
        problemDetails.setProperty("timestamp", Instant.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problemDetails);
    }
}
