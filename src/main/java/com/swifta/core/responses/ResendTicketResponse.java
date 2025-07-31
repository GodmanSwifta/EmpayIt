package com.swifta.core.responses;


import com.swifta.core.models.Event;
import com.swifta.core.models.Ticket;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ResendTicketResponse {
    private long id;
    private String ticketId;
    private String name;
    private String eventName;



    public ResendTicketResponse(Ticket ticket) {
        this.id= ticket.getId();
        this.ticketId=ticket.getTicketId();
        this.name=ticket.getName();
        this.eventName = String.valueOf(ticket.getEvent());

    }
}
