package com.example.orderservice.controller;

import com.example.orderservice.entity.Order;
import com.example.orderservice.model.CustomerResponse;
import com.example.orderservice.service.CustomerService;
import com.example.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {
    private CustomerService customerService;
    private OrderService orderService;

    public OrderController(CustomerService customerService, OrderService orderService) {
        this.customerService = customerService;
        this.orderService = orderService;
    }

    @PostMapping("/place-order")
    public ResponseEntity<String> placeOrder(@RequestBody Order newOrder){
        CustomerResponse customerResponse = customerService.getCustomer(newOrder.getCustomerId());
        if((customerResponse.getMessage() != null) && customerResponse.getMessage().contains("Customer not found")){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(customerResponse.getMessage());
        } else if((customerResponse.getMessage() != null) && customerResponse.getMessage().contains("Customer Service Temporarily Unavailable")){
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Customer Service Temporarily Unavailable. Please try later.");
        }
        return ResponseEntity.ok("Order placed for customer: " + orderService.createOrder(newOrder));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getAllOrders(){
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}

