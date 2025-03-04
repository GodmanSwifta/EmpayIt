package com.swifta.core.ussd;

import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.models.Event;
import com.swifta.core.models.EventType;
import com.swifta.core.models.TicketBouquet;
import com.swifta.core.responses.CustomerResponse;
import com.swifta.core.responses.ResendTicketResponse;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface EmpayItService {
    CustomerResponse validateCustomer(String phoneNumber);
    CustomerResponse createCustomer(CreateCustomerRequest createCustomer);
    ResendTicketResponse confirmResend(TicketDto ticket);

    boolean validateTicket(String phoneNumber, String numberOfTicket);
    Void processRefund(String phoneNumber, String numberOfTicket);

    List <EventType> getAllEventTypes();

    List<Event> getEventsByType(String eventType);

    List<TicketBouquet> getTicketBouquetsByEventId(Long eventId);

}
