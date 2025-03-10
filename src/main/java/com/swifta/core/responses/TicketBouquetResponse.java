package com.swifta.core.responses;

import com.swifta.core.models.Event;
import com.swifta.core.models.TicketBouquet;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TicketBouquetResponse {
    private String Id;
    private String name;
    private String event;

    public TicketBouquetResponse(TicketBouquet ticketBouquet){
        this.Id = ticketBouquet.getTicketBouquetId();
        this.name = ticketBouquet.getName();
        this.event = ticketBouquet.getEvent().getEventId();
    }
}
