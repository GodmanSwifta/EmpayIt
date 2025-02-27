package com.swifta.core.service;

import com.swifta.core.dto.AgentDto;
import com.swifta.core.dto.ClientDto;
import com.swifta.core.dto.CustomerDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.Agent;
import com.swifta.core.models.Client;
import com.swifta.core.models.Customer;
import com.swifta.core.repository.ClientRepository;
import lombok.SneakyThrows;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public abstract class ClientServiceImpl<T extends ClientDto, E extends Client> implements ClientService<T> {
    ClientRepository clientRepository = getRepository();
    private Type dtoType;
    private Type etyType;

    protected ClientServiceImpl() {
        Type superClass = getClass().getGenericSuperclass();
        this.dtoType = ((ParameterizedType) superClass).getActualTypeArguments()[0];
        this.etyType = ((ParameterizedType) superClass).getActualTypeArguments()[1];
    }

    public abstract ClientRepository getRepository();

    @Override
    public T save(T t) {
        E e = (E) toEntity(etyType, t);
        e = (E) clientRepository.findByPhone(e.getPhone()).orElse(clientRepository.save(e));
        return (T) toDto(dtoType, e);
    }

    @SneakyThrows
    @Override
    public T findById(long id) {
        E e = (E) clientRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(dtoType.getTypeName(), "id", id));
        return (T) toDto(dtoType, e);
    }

    @SneakyThrows
    @Override
    public T findByUserId(String userId) {
        E e = (E) clientRepository.findByUserId(userId).orElseThrow(() -> new ResourceNotFoundException(dtoType.getTypeName(), "userId", userId));
        return (T) toDto(dtoType, e);
    }

    @SneakyThrows
    @Override
    public E getByUserId(String userId) {
        return (E) clientRepository.findByUserId(userId).orElseThrow(() -> new ResourceNotFoundException(dtoType.getTypeName(), "userId", userId));
    }

    @SneakyThrows
    @Override
    public T findByPhone(String phone) {
        E e = (E) clientRepository.findByPhone(phone).orElseThrow(() -> new ResourceNotFoundException(dtoType.getTypeName(), "phone", phone));
        return (T) toDto(dtoType, e);
    }

    @Override
    public List<T> findAll() {
        List<E> eList = clientRepository.findAll();
        List<T> tList = new ArrayList<>();
        eList.stream().forEach(x -> {
            tList.add((T) toDto(dtoType, x));
        });
        return tList;
    }

    @Override
    public void deleteById(long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public T update(String userId, T t) {
        T tt = findByUserId(userId);
        t.setId(tt.getId());
        return save(t);
    }

    private ClientDto toDto(Type type, E e) {
        if (type == CustomerDto.class) {
            return new CustomerDto((Customer) e);
        } else {
            return new AgentDto((Agent) e);
        }
    }

    private Client toEntity(Type type, T t) {
        if (type == Customer.class) {
            return new CustomerDto().toCustomer((CustomerDto) t);
        } else {
            return new AgentDto().toAgent((AgentDto) t);
        }
    }
}
