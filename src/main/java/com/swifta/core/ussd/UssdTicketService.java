package com.swifta.core.ussd;

public interface UssdTicketService {
    boolean validateTicket(String phoneNumber, String numberOfTicket);

}
