package com.swifta.core.ussd;

import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.responses.*;

import java.util.List;


public interface EmPayItService {
    CustomerResponse validateCustomer(String phoneNumber);

    AgentResponse validateAgent(String phone);

    CustomerResponse createCustomer(CreateCustomerRequest createCustomer);
    List<ResendTicketResponse> confirmResend(String phoneNumber);

    boolean validateTicket(String phoneNumber, String numberOfTicket);
    void processRefund(String phoneNumber, String numberOfTicket);

    List <EventTypeResponse> getAllEventTypes();

    List<EventResponse> getEventsByType(String eventType);

    List<TicketBouquetResponse> getTicketBouquetsByEventId(String eventId);

}
