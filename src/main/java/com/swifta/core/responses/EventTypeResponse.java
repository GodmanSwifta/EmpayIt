package com.swifta.core.responses;

import com.swifta.core.models.Customer;
import com.swifta.core.models.Event;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@AllArgsConstructor
public class EventTypeResponse{
//    private Long Id;
    private String eventName;
//    private String event;

    public EventTypeResponse(Event event){
//        this.Id = event.getId();
        this.eventName = event.getName();

    }

}
