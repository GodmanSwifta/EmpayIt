package com.swifta.core.responses;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.swifta.core.models.Event;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EventResponse {
    private String eventId;
    private String eventName;
    private String merchantName;

    public EventResponse(Event event) {
        this.eventId = event.getEventId();
        this.eventName = event.getName();
        this.merchantName = event.getMerchantName();
    }
}
