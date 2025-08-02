package com.example.customerservice.service;

import com.example.customerservice.entity.Customer;
import com.example.customerservice.exception.CustomerAlreadyExistsException;
import com.example.customerservice.exception.CustomerNotFoundException;
import com.example.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService{
    @Autowired
    private CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> fetchAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Optional<Customer> getCustomerById(Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        if(customer.isEmpty()) throw  new CustomerNotFoundException(id);
        return customer;
    }

    @Override
    public Customer createCustomer(Customer newCustomer) {
        Optional<Customer> customer = customerRepository.findCustomerByEmail(newCustomer.getEmail());
        if(customer.isPresent()) throw new CustomerAlreadyExistsException("Customer with email " + newCustomer.getEmail() + " already exists");
        return customerRepository.save(newCustomer);
    }

    @Override
    public Customer updateCustomer(Customer updateCustomer, Long id) {
        return customerRepository.findById(id)
                .map(existingCustomer -> {
                    existingCustomer.setName(updateCustomer.getName());
                    existingCustomer.setEmail(updateCustomer.getEmail());
                    existingCustomer.setLocation(updateCustomer.getLocation());
                    return customerRepository.save(existingCustomer);
                })
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    @Override
    public String deleteCustomer(Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        Customer custObj = null;
        String message = null;
        if(customer.isPresent())
        {
            custObj = customer.get();
            customerRepository.delete(custObj);
            message = "Customer successfully deleted for id: " +id;
        }
        return message;
    }
}
