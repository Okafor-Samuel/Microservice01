package com.example.customerservice.service;

import com.example.customerservice.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    List<Customer> fetchAllCustomers();
    Optional<Customer> getCustomerById(Long id);
    Customer createCustomer (Customer newCustomer);
    Customer updateCustomer(Customer updateCustomer, Long id);
    String deleteCustomer(Long id);
}
