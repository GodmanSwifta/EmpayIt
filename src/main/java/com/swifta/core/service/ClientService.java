package com.swifta.core.service;

import com.swifta.core.models.Customer;

import java.util.List;

public interface ClientService <T>{
    public T save(T customer);
    public T findById(long id);
    public T findByPhone(String phone);
    public List<T> findAll();
    public void deleteById(long id);
}
