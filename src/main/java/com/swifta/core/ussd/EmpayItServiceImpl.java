package com.swifta.core.ussd;

import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.models.Customer;
import com.swifta.core.models.Event;
import com.swifta.core.responses.*;
import com.swifta.core.models.TicketBouquet;
import com.swifta.core.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpayItServiceImpl implements EmpayItService {

    private final CustomerRepository customerRespository;

    public EmpayItServiceImpl(CustomerRepository customerRespository) {
        this.customerRespository = customerRespository;
    }


    @Override
    public CustomerResponse validateCustomer(String phone) {
        Customer customer = customerRespository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("customer not found"));

        return new CustomerResponse(customer);
    }

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest createCustomer) {
        return null;
    }




    @Override
    public ResendTicketResponse confirmResend(TicketDto ticket) {
        return null;
    }

    @Override
    public boolean validateTicket(String phoneNumber, String numberOfTicket) {
        return false;
    }

    @Override
    public void processRefund(String phoneNumber, String numberOfTicket) {
    }

    @Override
    public List<EventResponse> getAllEventTypes() {
        return null;
    }

    @Override
    public List<EventTypeResponse> getEventsByType(String eventType) {
        return null;
    }

    @Override
    public List<TicketBouquetResponse> getTicketBouquetsByEventId(Long eventId) {
        return null;
    }

}
