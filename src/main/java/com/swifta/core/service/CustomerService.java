package com.swifta.core.service;

import com.swifta.core.models.Customer;

import java.util.List;

public interface CustomerService{
    public Customer save(Customer customer);
    public Customer findById(long id);
    public Customer findByPhone(String phone);
    public List<Customer> findAll();
    public void deleteById(long id);

}