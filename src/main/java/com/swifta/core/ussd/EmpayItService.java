package com.swifta.core.ussd;

import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.models.Event;
import com.swifta.core.responses.*;
import com.swifta.core.models.TicketBouquet;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface EmpayItService {
    CustomerResponse validateCustomer(String phoneNumber);
    CustomerResponse createCustomer(CreateCustomerRequest createCustomer);
    ResendTicketResponse confirmResend(TicketDto ticket);

    boolean validateTicket(String phoneNumber, String numberOfTicket);
    void processRefund(String phoneNumber, String numberOfTicket);

    List <EventTypeResponse> getAllEventTypes();

    List<EventResponse> getEventsByType(String eventType);

    List<TicketBouquetResponse> getTicketBouquetsByEventId(String eventId);

}
