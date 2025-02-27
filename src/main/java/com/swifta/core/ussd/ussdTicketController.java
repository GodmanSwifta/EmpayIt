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
 master
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    @GetMapping("/refund-refund")
    public ResponseEntity<Void> refundTicket(@RequestParam String phoneNumber,
                                             @RequestParam String numberOfTicket) {
        Void response = ticketService.processRefund(phoneNumber, numberOfTicket);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }


        return new ResponseEntity<>(response,HttpStatus.OK);
    }

 refund-ticket
}