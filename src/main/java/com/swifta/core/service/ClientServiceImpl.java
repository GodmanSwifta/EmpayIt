package com.swifta.core.service;

import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.Client;
import com.swifta.core.repository.ClientRepository;
import lombok.SneakyThrows;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

public abstract class ClientServiceImpl<T extends Client> implements ClientService<T> {
    ClientRepository clientRepository = getRepository();
    private Type type;

    protected ClientServiceImpl(){
        Type superClass = getClass().getGenericSuperclass();
        this.type = ((ParameterizedType) superClass).getActualTypeArguments()[0];
    }

    public abstract ClientRepository getRepository();

    @Override
    public T save(T t) {
        return (T) clientRepository.findByPhone(t.getPhone()).orElse(clientRepository.save(t));
    }

    @SneakyThrows
    @Override
    public T findById(long id) {
        return (T) clientRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(type.getTypeName(), "id", id));
    }

    @SneakyThrows
    @Override
    public T findByPhone(String phone) {
        return (T) clientRepository.findByPhone(phone).orElseThrow(() -> new ResourceNotFoundException(type.getTypeName(), "phone", phone));
    }

    @Override
    public List<T> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public void deleteById(long id) {
        clientRepository.deleteById(id);
    }
}
