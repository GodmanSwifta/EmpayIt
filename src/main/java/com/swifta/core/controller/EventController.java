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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

    //tested
    @PostMapping
    public ResponseEntity<?> create(@RequestBody EventRequest eventRequest) {
        EventDto eventDto = eventService.createEvent(eventRequest);
        AppSuccessResponse<EventDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
    //tested
    @PutMapping("/{eventId}")
    public ResponseEntity<?> update(@PathVariable String eventId, @RequestBody EventRequest eventRequest) {
        EventDto eventDto = eventService.update(eventId, eventRequest);
        AppSuccessResponse<EventDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    //tested
    @GetMapping("/{eventId}")
    public ResponseEntity<?> readById(@PathVariable String eventId) {
        EventDto eventDto = eventService.findByEventId(eventId);
        AppSuccessResponse<EventDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
    //tested
    @GetMapping
    public ResponseEntity<?> readAll() {
        List<EventDto> eventDtoList = eventService.findAll();
        AppSuccessResponse<List<EventDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<?> readByType(@PathVariable String type, @RequestParam(name = "pageNumber", defaultValue = "1") Integer pageNumber,
                                        @RequestParam(name = "size", defaultValue = "20") Integer size) {
        Page<EventDto> eventDtoPage = eventService.findByType(type, PageRequest.of(pageNumber - 1, size));
        AppSuccessResponse<Page<EventDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDtoPage);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }


}
