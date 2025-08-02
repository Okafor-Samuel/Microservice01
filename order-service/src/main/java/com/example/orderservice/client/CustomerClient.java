package com.example.orderservice.client;

import com.example.orderservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service", url = "http://localhost:8082/api/v1/customer")
public interface CustomerClient {
    @GetMapping("/get-customer/{id}")
    Customer getCustomerById(@PathVariable Long id);
}
