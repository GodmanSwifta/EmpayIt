package com.swifta.core.ussd;

import com.swifta.core.dto.Phone;
import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.models.Customer;
import com.swifta.core.responses.CustomerResponse;
import com.swifta.core.responses.ResendTicketResponse;
import org.springframework.stereotype.Service;


@Service
public interface EmpayItService {
    CustomerResponse validateCustomer(Phone phoneNumber);
    CustomerResponse createCustomer(CreateCustomerRequest createCustomer);
    ResendTicketResponse confirmResend(TicketDto ticket);




}
