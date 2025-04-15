package com.swifta.core.responses;

import com.swifta.core.models.TicketBouquet;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class TicketBouquetResponse {
    private String Id;
    private String name;
    private String event;
    private BigDecimal amount;

    public TicketBouquetResponse(TicketBouquet ticketBouquet){
        this.Id = ticketBouquet.getTicketBouquetId();
        this.name = ticketBouquet.getName();
        this.event = ticketBouquet.getEvent().getEventId();
        this.amount = ticketBouquet.getAmount();
    }
}
