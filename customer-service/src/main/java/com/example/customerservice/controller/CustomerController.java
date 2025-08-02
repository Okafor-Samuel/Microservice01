package com.example.customerservice.controller;

import com.example.customerservice.entity.Customer;
import com.example.customerservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.fetchAllCustomers());
    }

    @PostMapping("/create-customer")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer newCustomer)
    {
        return ResponseEntity.ok(customerService.createCustomer(newCustomer));
    }

    @PutMapping("/update-customer/{id}")
    public ResponseEntity<Customer> updateCustomer(@RequestBody Customer existingCustomer, @PathVariable Long id)
    {
        return ResponseEntity.ok(customerService.updateCustomer(existingCustomer, id));
    }

    @GetMapping("/get-customer/{id}")
    public ResponseEntity<Optional<Customer>> getCustomerById(@PathVariable Long id)
    {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @DeleteMapping("/delete-customer/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id)
    {
        return ResponseEntity.ok(customerService.deleteCustomer(id));
    }

}
