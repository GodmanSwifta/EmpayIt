package com.swifta.core.ussd;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestOperations;

@Service
public class UssdTicketServiceImpl implements UssdTicketService{

    @Override
    public boolean validateTicket(String phoneNumber, String numberOfTicket) {
        // Add your ticket validation logic here,

        return false;
    }
 master

    @Override
    public Void processRefund(String phoneNumber, String numberOfTicket) {
        return null;
    }
 refund-ticket
}

