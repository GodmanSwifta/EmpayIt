package com.swifta.core.ussd;

import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.models.Customer;
import com.swifta.core.models.Event;
import com.swifta.core.models.EventType;
import com.swifta.core.models.TicketBouquet;
import com.swifta.core.repository.CustomerRepository;
import com.swifta.core.responses.CustomerResponse;
import com.swifta.core.responses.ResendTicketResponse;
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
    public Void processRefund(String phoneNumber, String numberOfTicket) {
        return null;
    }

    @Override
    public List<EventType> getAllEventTypes() {
        return null;
    }

    @Override
    public List<Event> getEventsByType(String eventType) {
        return null;
    }

    @Override
    public List<TicketBouquet> getTicketBouquetsByEventId(Long eventId) {
        return null;
    }

}
