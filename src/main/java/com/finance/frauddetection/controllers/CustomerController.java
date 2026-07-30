package com.finance.frauddetection.controllers;

import com.finance.frauddetection.model.Customer;
import com.finance.frauddetection.services.CustomerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAllCustomers(){
        return customerService.finalAllCustomer();
    }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable int id){
        return customerService.findCustomerById(id);
    }
}
