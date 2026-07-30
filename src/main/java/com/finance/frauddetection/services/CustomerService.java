package com.finance.frauddetection.services;

import com.finance.frauddetection.model.Customer;
import com.finance.frauddetection.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class CustomerService {
    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;

    }

    public List<Customer> finalAllCustomer(){
        return customerRepository.getCustomers();
    }

    public Customer findCustomerById(int id){
        return customerRepository.getCustomerById(id);
    }
}
