package com.swifta.core.service;

import com.swifta.core.dto.CustomerDto;
import com.swifta.core.models.Customer;

import java.util.List;

public interface CustomerService{
    public CustomerDto save(CustomerDto customerDto);
    public CustomerDto findById(long id);
    public CustomerDto findByPhone(String phone);
    public List<CustomerDto> findAll();
    public void deleteById(long id);

    public CustomerDto update(String userId, CustomerDto customerDto);

    public CustomerDto findByUserId(String userId);
    public Customer getByUserId(String userId);

    Customer saveDummyCustomer(String msisdn, String merchantId);
}