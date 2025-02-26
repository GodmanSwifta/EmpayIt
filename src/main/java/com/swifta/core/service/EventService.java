package com.swifta.core.service;

import com.swifta.core.dto.EventDto;

import java.util.List;

public interface EventService {
    EventDto save(EventDto eventDto);
    EventDto findById(long id);

    EventDto findByEventId(String eventId);

    List<EventDto> findAll();

    EventDto update(String eventId, EventDto eventDto);
}
