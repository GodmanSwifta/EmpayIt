package com.swifta.core.responses;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.swifta.core.models.Event;
import com.swifta.core.models.Ticket;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TicketResponse {
    private String ticketId;
    private String name;
    private String eventName;

    public TicketResponse(Ticket ticket) {

    }
}
