package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.TicketBouquetDto;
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

    @PostMapping
    public ResponseEntity<AppSuccessResponse<TicketBouquetDto>> create(TicketBouquetDto ticketBouquetDto) {

        ticketBouquetDto = ticketBouquetService.save(ticketBouquetDto);
        AppSuccessResponse<TicketBouquetDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketBouquetDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{ticketConfigId}")
    public ResponseEntity<AppSuccessResponse<TicketBouquetDto>> update(@PathVariable String ticketConfigId, TicketBouquetDto ticketBouquetDto) {
        ticketBouquetDto = ticketBouquetService.update(ticketConfigId, ticketBouquetDto);
        AppSuccessResponse<TicketBouquetDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketBouquetDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{ticketConfigId}")
    public ResponseEntity<AppSuccessResponse<TicketBouquetDto>> readById(@PathVariable String ticketConfigId) {
        TicketBouquetDto ticketBouquetDto = ticketBouquetService.findByTicketBouquetId(ticketConfigId);
        AppSuccessResponse<TicketBouquetDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketBouquetDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<AppSuccessResponse<List<TicketBouquetDto>>> readAll() {
        List<TicketBouquetDto> ticketBouquetDtoList = ticketBouquetService.findAll();
        AppSuccessResponse<List<TicketBouquetDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", ticketBouquetDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
