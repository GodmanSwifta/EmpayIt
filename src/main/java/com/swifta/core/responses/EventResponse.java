package com.swifta.core.responses;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.swifta.core.models.Event;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EventResponse {
    private String eventId;
    private String eventName;
    private String merchantName;
    private String merchantId;
    private String eventDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm a")
    private LocalDateTime eventData;

    public EventResponse(Event event) {
        this.eventId = event.getEventId();
        this.eventName = event.getName();
        this.merchantName = event.getMerchantName();
        this.eventData = event.getDateTime();
    }
}
