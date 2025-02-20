package com.swifta.core.ussd;

import com.swifta.core.models.Customer;
import org.springframework.stereotype.Service;


@Service
public interface EmpayItService {
    Customer validateCustomer(String Phone,String dob);
    Customer createCustomer(String Phone, String dob);
    Customer phoneNumberValidation(String Phone);
    Customer confirmResend(String Phone);




}
