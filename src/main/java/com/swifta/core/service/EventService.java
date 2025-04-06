package com.swifta.core.service;

import com.swifta.core.dto.EventDto;
import com.swifta.core.models.Event;

import java.util.List;

public interface EventService {
    EventDto createEvent(EventDto eventDto);
    EventDto findById(long id);

    EventDto findByEventId(String eventId);

    Event getEvent(String eventId);

    List<EventDto> findAll();

    EventDto update(String eventId, EventDto eventDto);
}
