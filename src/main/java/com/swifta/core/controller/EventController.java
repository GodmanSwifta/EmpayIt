package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.EventDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.EventService;
import com.swifta.core.service.MerchantService;
import com.swifta.core.service.UtilityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/events")
public class EventController {

    private static EventService eventService;

    @PostMapping("")
    public ResponseEntity<?> create(EventDto eventDto) {

        eventDto = eventService.save(eventDto);
        AppSuccessResponse<EventDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<?> update(@PathVariable String eventId, EventDto eventDto) {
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

    @GetMapping("")
    public ResponseEntity<?> readAll() {
        List<EventDto> eventDtoList = eventService.findAll();
        AppSuccessResponse<List<EventDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
