package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.EventDto;
import com.swifta.core.dto.TicketConfigDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.ro.EventRo;
import com.swifta.core.ro.TicketConfigRo;
import com.swifta.core.service.EventService;
import com.swifta.core.service.MerchantService;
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

    private static EventService eventService;
    private static TicketBouquetService ticketBouquetService;

    @PostMapping("")
    public ResponseEntity<?> create(EventRo eventRo) {

        EventDto eventDto = new EventDto(eventRo);
        eventDto = eventService.save(eventDto);

        List<TicketConfigDto> ticketConfigDtoList = new ArrayList<>();
        for(TicketConfigRo ticketConfigRo : eventRo.getTicketConfigRoList()) {
            TicketConfigDto ticketConfigDto = new TicketConfigDto(ticketConfigRo);
            ticketConfigDto.setEvent(eventDto);
            ticketConfigDtoList.add(ticketConfigDto);
        }
        ticketBouquetService.saveAll(ticketConfigDtoList);
        AppSuccessResponse<EventDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", eventDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<?> update(@PathVariable String eventId, EventRo eventRo) {
        EventDto eventDto = new EventDto(eventId, eventRo);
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
