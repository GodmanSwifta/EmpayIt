package com.swifta.core.dto;

import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.Event;
import com.swifta.core.ro.EventRequest;
import lombok.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EventDto {

    private long id;

    private String eventId;
    private String merchantId;

    private String name;

    private String location;

    private String createdBy;
    private boolean active;

    private int numberOfTicket;

    private Timestamp time;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public EventDto(Event event) {
        this.id = event.getId();
        this.eventId = event.getEventId();
        this.location = event.getLocation();
        this.name = event.getName();
        this.createdAt = event.getCreatedAt();
        this.updatedAt = event.getUpdatedAt();
        this.active = event.isActive();
        this.createdBy = event.getCreatedBy();

        this.numberOfTicket = event.getNumberOfTicket();
        this.time = event.getTime();

    }

    public EventDto(String eventId, EventRequest eventRequest) {
        this(eventRequest);
        this.eventId = eventId;
    }

    public EventDto(EventRequest eventRequest) {
        this.location = eventRequest.getLocation();
        this.name = eventRequest.getName();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.active = true;
        this.eventId = IdConfig.generateEventId();
        this.merchantId = eventRequest.getMerchantId();
        this.numberOfTicket = eventRequest.getNumberOfTicket();

//        this.time = eventRo.getTime();
//        this.createdBy = event.getCreatedBy();
    }

    public static Event toEvent(EventDto eventDto) {
        Event event = new Event();
        event.setId(eventDto.getId());
        event.setEventId(eventDto.getEventId());
        event.setLocation(eventDto.getLocation());
        event.setActive(eventDto.isActive());
        event.setCreatedBy(eventDto.getCreatedBy());
        event.setName(eventDto.getName());
        event.setCreatedAt(eventDto.getCreatedAt());
        event.setUpdatedAt(eventDto.getUpdatedAt());

        event.setNumberOfTicket(eventDto.getNumberOfTicket());
        event.setTime(eventDto.getTime());
        return event;
    }
}
