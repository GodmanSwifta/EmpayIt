package com.swifta.core.service;

import com.swifta.core.dto.EventDto;
import com.swifta.core.models.Event;
import com.swifta.core.request.EventRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EventService {
    EventDto save(EventDto eventDto);

    EventDto createEvent(EventRequest eventRequest);

    EventDto findById(long id);

    EventDto findByEventId(String eventId);

    Event getEvent(String eventId);

    List<EventDto> findAll();

    EventDto update(String eventId, EventRequest eventRequest);

    String generateEventId();

    Page<EventDto> findByType(String type, Pageable pageable);
}
