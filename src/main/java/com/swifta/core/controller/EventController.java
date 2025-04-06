package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.TicketBouquetDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.ro.EventRequest;
import com.swifta.core.ro.TicketBouquetRequest;
import com.swifta.core.service.EventService;
import com.swifta.core.service.TicketBouquetService;
import com.swifta.core.service.UtilityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/events")
public class EventController {

    private final EventService eventService;
    private final TicketBouquetService ticketBouquetService;

    @PostMapping
    public ResponseEntity<?> create(EventRequest eventRequest) {//TODO: AZEEZ DO PROPER ENCAPSULATION

        EventDto eventDto = new EventDto(eventRequest);
        eventDto = eventService.createEvent(eventDto);

        List<TicketBouquetDto> ticketBouquetDtoList = new ArrayList<>();
        for(TicketBouquetRequest ticketBouquetRequest : eventRequest.getTicketBouquetRequestList()) {
            TicketBouquetDto ticketBouquetDto = new TicketBouquetDto(ticketBouquetRequest);
            ticketBouquetDto.setEvent(eventDto);
            ticketBouquetDtoList.add(ticketBouquetDto);
        }
        ticketBouquetService.saveAll(ticketBouquetDtoList);
        AppSuccessResponse<EventDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<?> update(@PathVariable String eventId, EventRequest eventRequest) {
        EventDto eventDto = new EventDto(eventId, eventRequest);
        eventDto = eventService.update(eventId, eventDto);
        AppSuccessResponse<EventDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<?> readById(@PathVariable String eventId) {
        EventDto eventDto = eventService.findByEventId(eventId);
        AppSuccessResponse<EventDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> readAll() {
        List<EventDto> eventDtoList = eventService.findAll();
        AppSuccessResponse<List<EventDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
