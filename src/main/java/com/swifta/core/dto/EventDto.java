package com.swifta.core.dto;

import com.swifta.core.models.Event;
import com.swifta.core.models.Merchant;
import com.swifta.core.models.TicketConfig;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EventDto {

    private long id;

    private String eventId;

    private String name;

    private String location;

    private String createdBy;
    private boolean active;

    private int numberOfTicket;

    private TicketConfigDto ticketConfig;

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
        this.ticketConfig = new TicketConfigDto(event.getTicketConfig());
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
        event.setTicketConfig(TicketConfigDto.toTicketConfig(eventDto.getTicketConfig()));
        return event;
    }
}
