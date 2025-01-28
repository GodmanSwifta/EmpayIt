package com.swifta.core.service;

import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.Customer;
import com.swifta.core.repository.ClientRepository;
import com.swifta.core.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class CustomerServiceImpl extends ClientServiceImpl<Customer> implements CustomerService{
    private final CustomerRepository customerRepository;
    public ClientRepository getRepository() {
        return customerRepository;
    }
}
