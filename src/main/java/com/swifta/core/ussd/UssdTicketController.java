package com.swifta.core.ussd;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping(path = "/emplayIt", produces = MediaType.APPLICATION_JSON_VALUE)
public class UssdTicketController {

    @Autowired
    private UssdTicketService ticketService;

    @PostMapping("/validate-ticket")
    public ResponseEntity<Boolean> validateTicket( @RequestBody String phoneNumber,
                                               @RequestBody String numberOfTicket) {
        boolean response = ticketService.validateTicket(phoneNumber, numberOfTicket);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    @GetMapping("/refund-ticket")
    public ResponseEntity<Void> refundTicket(@RequestParam String phoneNumber,
                                             @RequestParam String numberOfTicket) {
        Void response = ticketService.processRefund(phoneNumber, numberOfTicket);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    @PostMapping("/tickets-validity")
    public ResponseEntity<Void> checkNumOfTicketValidity(@RequestBody String numberOfTickets) {
        Void response = ticketService.ValidateAgentTicketInfo(numberOfTickets);
        return new ResponseEntity<>(response,HttpStatus.OK);

    }

    @GetMapping("/ticket-details")
    public ResponseEntity<Void> ticketDetails(@RequestParam String numberOfTicket){
        Void detailResponse = ticketService.ticketDetail(numberOfTicket);
        return new ResponseEntity<>(detailResponse,HttpStatus.OK);
    }

    @PostMapping("/verify-pin")
    public ResponseEntity<Void>verifyPin(@RequestBody String momoPin){
        Void setPinResponse = ticketService.validatePin(momoPin);
        return new ResponseEntity<>(setPinResponse,HttpStatus.OK);
    }

}