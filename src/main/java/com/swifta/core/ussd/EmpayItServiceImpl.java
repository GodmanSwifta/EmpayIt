package com.swifta.core.ussd;

import com.swifta.core.dto.CreateCustomerDto;
import com.swifta.core.dto.CustomerResponseDto;
import com.swifta.core.models.Customer;
import com.swifta.core.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmpayItServiceImpl implements EmpayItService {

    private final CustomerRepository customerRespository;

    public EmpayItServiceImpl(CustomerRepository customerRespository) {
        this.customerRespository = customerRespository;
    }


    @Override
    public CustomerResponseDto validateCustomer(String phone, String dob) {
        Customer customer = customerRespository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("customer not found"));

        return new CustomerResponseDto(customer);
    }

    @Override
    public CustomerResponseDto createCustomer(CreateCustomerDto createCustomer) {
        return null;
    }


    @Override
    public Customer phoneNumberValidation(String Phone) {
        return null;
    }

    @Override
    public Customer confirmResend(String phone) {
        return null;
    }

}
