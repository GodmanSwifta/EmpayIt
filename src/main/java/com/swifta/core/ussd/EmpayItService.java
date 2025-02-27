package com.swifta.core.ussd;

import com.swifta.core.dto.CreateCustomerDto;
import com.swifta.core.dto.CustomerResponseDto;
import com.swifta.core.models.Customer;
import org.springframework.stereotype.Service;


@Service
public interface EmpayItService {
    CustomerResponseDto validateCustomer(String phone, String dob);
    CustomerResponseDto createCustomer(CreateCustomerDto createCustomer);
    Customer phoneNumberValidation(String phone);
    Customer confirmResend(String phone);




}
