package com.example.orderservice.service;

import com.example.orderservice.client.CustomerClient;
import com.example.orderservice.exception.CustomerNotFoundException;
import com.example.orderservice.model.Customer;
import com.example.orderservice.model.CustomerResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerClient customerClient;

    @CircuitBreaker(name = "customerServiceCB", fallbackMethod = "fallbackGetCustomer")
    public CustomerResponse getCustomer(Long id){
        CustomerResponse customerResponse = new CustomerResponse();
        Customer customer = customerClient.getCustomerById(id);
        if(customer != null){
            customerResponse.setCustomer(customer);
            customerResponse.setIsError(false);
        }
        return customerResponse;
    }

    public CustomerResponse fallbackGetCustomer(Long id, Throwable t){
        CustomerResponse customerResponse = new CustomerResponse();
        if(t instanceof CustomerNotFoundException){
            customerResponse.setIsError(true);
            customerResponse.setMessage(t.getMessage());
        }else{
            customerResponse.setIsError(true);
            customerResponse.setMessage("Customer Service Temporarily Unavailable. Please try later.");
        }
        return customerResponse;
    }
}
