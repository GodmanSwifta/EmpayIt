package com.swifta.core.service;

import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.Event;
import com.swifta.core.models.Merchant;
import com.swifta.core.repository.EventRepository;
import com.swifta.core.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class EventServiceImpl implements EventService{

    private final EventRepository eventRepository;

    @Override
    public EventDto save(EventDto eventDto) {
        Event event = eventRepository.save(EventDto.toEvent(eventDto));
        return new EventDto(event);
    }

    @Override
    public EventDto findById(long id) {
        Event event = eventRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Event", "id", id));
        return new EventDto(event);
    }

    @Override
    public EventDto findByEventId(String eventId) {
        Event event = eventRepository.findByEventId(eventId).orElseThrow(() -> new ResourceNotFoundException("Event", "id", eventId));
        return new EventDto(event);
    }

    @Override
    public List<EventDto> findAll() {
        List<Event> eventList = eventRepository.findAll();
        List<EventDto> eventDtoList = new ArrayList<>();
        eventList.stream().forEach(x -> {
            eventDtoList.add(new EventDto(x));
        });
        return eventDtoList;
    }

    @Override
    public EventDto update(String eventId, EventDto eventDto) {
        EventDto eventDtoExist = findByEventId(eventId);
        eventDto.setId(eventDtoExist.getId());
        return save(eventDto);
    }
}
