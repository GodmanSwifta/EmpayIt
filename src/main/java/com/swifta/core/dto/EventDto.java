package com.swifta.core.dto;

import com.swifta.core.enums.EventType;
import com.swifta.core.models.Event;
import com.swifta.core.models.Merchant;
import com.swifta.core.request.EventRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static java.util.Objects.nonNull;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EventDto {

    private long id;

    private String eventId;
    private String merchantId;
    private String merchantName;

    private String name;
    private String type;

    private String location;

    private String createdBy;
    private boolean active;

    private int numberOfTicket;

    private String dateTime;

    private String createdAt;

    private String updatedAt;

    public EventDto(Event event) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.id = event.getId();
        this.eventId = event.getEventId();
        this.location = event.getLocation();
        this.name = event.getName();
        this.createdAt = event.getCreatedAt().format(dtf);
        this.updatedAt = event.getUpdatedAt().format(dtf);
        this.active = event.isActive();
        this.createdBy = event.getCreatedBy();
        this.type = event.getType() != null ? event.getType().name() : null;
        this.numberOfTicket = event.getNumberOfTicket();
        this.dateTime = event.getDateTime() != null ? event.getDateTime().format(dtf) : null;
        Merchant merchant = event.getMerchant();
        if (nonNull(merchant)) {
            this.merchantId = merchant.getMerchantId();
            this.merchantName = merchant.getName();
        }

    }

    public EventDto(String eventId, EventRequest eventRequest) {

        this(eventRequest);
        this.eventId = eventId;
    }

    public EventDto(EventRequest eventRequest) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.location = eventRequest.getLocation();
        this.name = eventRequest.getName();
//        this.createdAt = LocalDateTime.now().format(dtf);
//        this.updatedAt = LocalDateTime.now().format(dtf);
        this.active = true;
//        this.eventId = IdConfig.generateEventId();
        this.merchantId = eventRequest.getMerchantId();
        this.numberOfTicket = eventRequest.getNumberOfTicket();
        this.type = eventRequest.getType();
        this.dateTime = eventRequest.getDate();
        this.type = eventRequest.getType();
//        this.createdBy = event.getCreatedBy();
    }

    public static Event toEvent(EventDto eventDto) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Event event = new Event();
        event.setId(eventDto.getId());
        event.setEventId(eventDto.getEventId());
        event.setLocation(eventDto.getLocation());
        event.setActive(eventDto.isActive());
        event.setCreatedBy(eventDto.getCreatedBy());
        event.setName(eventDto.getName());

        event.setCreatedAt(eventDto.getCreatedAt() != null ? LocalDateTime.parse(eventDto.getCreatedAt(), dtf) : null);
        event.setUpdatedAt(eventDto.getUpdatedAt() != null ? LocalDateTime.parse(eventDto.getUpdatedAt(), dtf) : null);
        event.setType(EventType.valueOf(eventDto.getType()));
        event.setNumberOfTicket(eventDto.getNumberOfTicket());
        event.setDateTime(LocalDateTime.parse(eventDto.getDateTime(), dtf));
        return event;
    }
}
