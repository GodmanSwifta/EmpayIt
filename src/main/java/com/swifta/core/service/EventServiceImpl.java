package com.swifta.core.service;

import com.swifta.core.dto.EventDto;
import com.swifta.core.enums.EventType;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.Event;
import com.swifta.core.models.Merchant;
import com.swifta.core.repository.EventRepository;
import com.swifta.core.request.EventRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final MerchantService merchantService;
    private final AuthUserService authUserService;
    private final TicketBouquetService ticketBouquetService;

    @Override
    public EventDto save(EventDto eventDto) {
        Event event = EventDto.toEvent(eventDto);
        Merchant merchant = merchantService.getByMerchantId(eventDto.getMerchantId());
        event.setMerchant(merchant);
        //TODO: After implementing Authentication
//        event.setCreatedBy(getLoggedInUser());
        event = eventRepository.save(event);
        return new EventDto(event);
    }

    @Override
    public EventDto createEvent(EventRequest eventRequest) {
        int ticketCount = eventRequest.getTicketBouquetRequestList().stream().mapToInt(x -> x.getCount()).sum();
        if(ticketCount != eventRequest.getNumberOfTicket())
            throw new BadRequestException("Ticket Number mismatch with total ticket bouque");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        EventDto eventDto = new EventDto(eventRequest);
        eventDto.setEventId(generateEventId());
        eventDto.setCreatedAt(LocalDateTime.now().format(dtf));
        eventDto.setUpdatedAt(LocalDateTime.now().format(dtf));
        eventDto = save(eventDto);
        ticketBouquetService.createTicketBouquet(eventDto, eventRequest.getTicketBouquetRequestList());
        return eventDto;
    }

    @Override
    public EventDto findById(long id) {
        Event event = eventRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Event", "id", id));
        return new EventDto(event);
    }

    @Override
    public EventDto findByEventId(String eventId) {
        return new EventDto(getEvent(eventId));
    }

    @Override
    public Event getEvent(String eventId) {
        return eventRepository.findByEventId(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event", "id", eventId));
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
    public EventDto update(String eventId, EventRequest eventRequest) {
        EventDto eventDto = new EventDto(eventId, eventRequest);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        EventDto eventDtoExist = findByEventId(eventId);

        eventDtoExist.setName(eventDto.getName()==null || eventDto.getName().isEmpty() ? eventDtoExist.getName() : eventDto.getName());
        eventDtoExist.setLocation(eventDto.getLocation()==null || eventDto.getLocation().isEmpty() ? eventDtoExist.getLocation() : eventDto.getLocation());
        eventDtoExist.setMerchantId(eventDto.getMerchantId()==null || eventDto.getMerchantId().isEmpty() ? eventDtoExist.getMerchantId() : eventDto.getMerchantId());
        eventDtoExist.setUpdatedAt(LocalDateTime.now().format(dtf));
        eventDtoExist.setDateTime(eventDto.getDateTime() == null || eventDto.getDateTime().isEmpty() ? eventDtoExist.getDateTime() : eventDto.getDateTime());
        eventDtoExist.setType(eventDto.getType() == null || eventDto.getType().isEmpty() ? eventDtoExist.getType() : eventDto.getType() );

        //TODO: Temporarily suspend TicketBouquet update
        //ticketBouquetService.update(null, null);

        return save(eventDtoExist);

    }

    @Override
    public String generateEventId() {
        return IdConfig.generateEventId();
    }

    @Override
    public Page<EventDto>  findByType(String type, Pageable pageable) {
        Page<Event> eventPage = eventRepository.findByType(EventType.forValue(type), pageable);
        List<EventDto> eventDtoList = new ArrayList<>();
        List<Event>  eventList = eventPage.toList();
        eventList.forEach(x -> {
            eventDtoList.add(new EventDto(x));
        });
        return new PageImpl<>(eventDtoList, pageable, eventDtoList.size());
    }

    private String getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        if(authUserService.findByEmail(userEmail) == null)
            throw new ResourceNotFoundException("AuthUser", "id", "email");
        return userEmail;
    }
}
