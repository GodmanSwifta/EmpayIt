package com.swifta.core.responses;

import com.swifta.core.models.Customer;
import com.swifta.core.models.Event;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.modelmapper.internal.bytebuddy.asm.Advice;

@Data
@AllArgsConstructor
public class EventTypeResponse{
    private String Id;
    private String eventName;
    public EventTypeResponse(Event event){
        this.Id = event.getEventId();
        this.eventName = event.getName();

    }

}
