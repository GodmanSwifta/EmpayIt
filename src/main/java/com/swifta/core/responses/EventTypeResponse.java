package com.swifta.core.responses;
import com.swifta.core.models.Event;
import lombok.*;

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
