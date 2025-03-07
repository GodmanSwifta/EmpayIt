package com.swifta.core.responses;

import com.swifta.core.models.Event;
import com.swifta.core.models.TicketBouquet;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TicketBouquetResponse {
    private Long Id;
//    private String phoneNumber;
    private String name;
    private String event;

    private TicketBouquetResponse(TicketBouquet ticketBouquet){
//        this.setPhoneNumber(phoneNumber);
        this.Id = ticketBouquet.getId();
        this.name = ticketBouquet.getName();
        this.event = ticketBouquet.getEvent().getEventId();
    }
}
