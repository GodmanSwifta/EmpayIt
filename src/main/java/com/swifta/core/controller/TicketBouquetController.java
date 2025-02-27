package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.TicketConfigDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.TicketBouquetService;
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
@RequestMapping("/v1/ticket-bouquet")
public class TicketBouquetController {

    private final TicketBouquetService ticketBouquetService;

    @PostMapping("")
    public ResponseEntity<?> create(TicketConfigDto ticketConfigDto) {

        ticketConfigDto = ticketBouquetService.save(ticketConfigDto);
        AppSuccessResponse<TicketConfigDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketConfigDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{ticketConfigId}")
    public ResponseEntity<?> update(@PathVariable String ticketConfigId, TicketConfigDto ticketConfigDto) {
        ticketConfigDto = ticketBouquetService.update(ticketConfigId, ticketConfigDto);
        AppSuccessResponse<TicketConfigDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketConfigDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{ticketConfigId}")
    public ResponseEntity<?> readById(@PathVariable String ticketConfigId) {
        TicketConfigDto ticketConfigDto = ticketBouquetService.findByTicketConfigId(ticketConfigId);
        AppSuccessResponse<TicketConfigDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketConfigDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("")
    public ResponseEntity<?> readAll() {
        List<TicketConfigDto> ticketConfigDtoList = ticketBouquetService.findAll();
        AppSuccessResponse<List<TicketConfigDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketConfigDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
