package com.swifta.core.ussd;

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
    public Customer validateCustomer(String PhoneNumber, String dob) {
        return customerRespository.findByPhone(PhoneNumber)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public Customer createCustomer(String Phone, String dob) {
        Optional<Customer> existingCustomer = customerRespository.findByPhone(Phone);
        if (existingCustomer.isPresent()){
            throw new RuntimeException("customer already exists");
        }

        Customer newCustomer = new Customer();
        newCustomer.setPhone(Phone);
//        newCustomer.set(dob);






        return null;
    }

    @Override
    public Customer phoneNumberValidation(String Phone) {
        return null;
    }

    @Override
    public Customer confirmResend(String Phone) {
        return null;
    }

}
