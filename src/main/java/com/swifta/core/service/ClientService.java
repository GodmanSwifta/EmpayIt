package com.swifta.core.service;

import com.swifta.core.dto.CustomerDto;
import com.swifta.core.models.Client;
import com.swifta.core.models.Customer;
import lombok.SneakyThrows;

import java.util.List;

public interface ClientService <T>{
    public T save(T t);
    public T findById(long id);
    public T findByUserId(String userId);

    @SneakyThrows
    Client getByUserId(String userId);

    public T findByPhone(String phone);
    public List<T> findAll();
    public void deleteById(long id);

    T update(String id, T t);
}
