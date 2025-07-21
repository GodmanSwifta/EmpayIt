package com.swifta.core.listener;

import com.swifta.core.dto.TicketDto;
import com.swifta.core.enums.TicketStatus;
import com.swifta.core.event.PaymentEvent;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.*;
import com.swifta.core.service.TicketBouquetService;
import com.swifta.core.service.TicketService;
import com.swifta.core.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EventListenerHandler {
    private final TicketService ticketService;
    private final TransactionService transactionService;
    @EventListener
    public void handleTicketEvent(PaymentEvent paymentEvent) {
        System.out.println("Event Triggered...");
        Transaction transaction = transactionService.getTransactionByReference(paymentEvent.getTransactionReference());
        List<Ticket> ticketList = new ArrayList<>();
        for(var i=0; i< paymentEvent.getTicketCount(); ++i) {
            Ticket ticket = new Ticket();
            ticket.setTicketId(IdConfig.generateTicketId());
            ticket.setEvent(transaction.getEvent());
            ticket.setCustomer(transaction.getCustomer());
            ticket.setMerchant(transaction.getMerchant());
            ticket.setAgent(transaction.getAgent());
            ticket.setStatus(TicketStatus.RESERVED);
            ticket.setTransaction(transaction);
            ticket.setTicketBouquet(transaction.getBouquet());
            ticketList.add(ticket);
        }
        ticketService.save(ticketList);
    }
}
