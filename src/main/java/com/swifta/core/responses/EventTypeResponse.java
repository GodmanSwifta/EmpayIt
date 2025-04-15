package com.swifta.core.responses;

import com.swifta.core.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EventTypeResponse {
    private String eventName;

    public EventTypeResponse(EventType type) {
        this.eventName = type.name();

    }

}
