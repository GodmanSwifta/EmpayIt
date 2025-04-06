package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.TicketDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.TicketService;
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
@RequestMapping("/v1/tickets")
public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    public ResponseEntity<AppSuccessResponse<TicketDto>> create(TicketDto ticketDto) {

        ticketDto = ticketService.save(ticketDto);
        AppSuccessResponse<TicketDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{ticketId}")
    public ResponseEntity<AppSuccessResponse<TicketDto>> update(@PathVariable String ticketId, TicketDto ticketDto) {
        ticketDto = ticketService.update(ticketId, ticketDto);
        AppSuccessResponse<TicketDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{ticketId}")
    public ResponseEntity<AppSuccessResponse<TicketDto>> readById(@PathVariable String ticketId) {
        TicketDto ticketDto = ticketService.findByTicketId(ticketId);
        AppSuccessResponse<TicketDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<AppSuccessResponse<List<TicketDto>>> readAll() {
        List<TicketDto> ticketDtoList = ticketService.findAll();
        AppSuccessResponse<List<TicketDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
