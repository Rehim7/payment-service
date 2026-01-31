package com.example.paymentservice.controller;

import com.example.paymentservice.model.Customer;
import com.example.paymentservice.service.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerContoller {
    private final CustomerService customerService;
    public CustomerContoller(CustomerService customerService) {
        this.customerService = customerService;
    }
    @PostMapping()
    public Customer create(@RequestBody String name) {
        return customerService.create(name);
    }
    @DeleteMapping("/delete")
    public void deleteById(@RequestParam Long id) {
        customerService.deleteById(id);
    }
    @GetMapping("/getById/{id}")
    public Customer getById(@PathVariable Long id) {
        return customerService.findById(id);
    }
}
