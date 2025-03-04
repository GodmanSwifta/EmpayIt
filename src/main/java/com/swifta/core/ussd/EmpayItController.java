package com.swifta.core.ussd;


import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.models.Event;
import com.swifta.core.models.EventType;
import com.swifta.core.models.TicketBouquet;
import com.swifta.core.responses.CustomerResponse;
import com.swifta.core.responses.ResendTicketResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping(path= "/empayit", produces = MediaType.APPLICATION_JSON_VALUE)
public class EmpayItController {

    private final EmpayItService empayitService;

    @PostMapping("/customer-validity")
    public ResponseEntity<CustomerResponse> checkCustomerValidity(@RequestParam String phoneNumber){
        CustomerResponse customerValidate= empayitService.validateCustomer(phoneNumber);
        return ResponseEntity.ok(customerValidate);

    }

    @PostMapping("/customer-create")
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CreateCustomerRequest createCustomer){
        CustomerResponse customerCreate = empayitService.createCustomer(createCustomer);

        return ResponseEntity.ok(customerCreate);
    }



    @PostMapping("/confirm-resend")
    public ResponseEntity<ResendTicketResponse> confirmResend(@RequestBody TicketDto ticket){
        ResendTicketResponse resendTicket = empayitService.confirmResend(ticket);
        return ResponseEntity.ok(resendTicket);
    }


    @PostMapping("/validate-ticket")
    public ResponseEntity<Boolean> validateTicket( @RequestBody String phoneNumber,
                                                   @RequestBody String numberOfTicket) {
        boolean response = empayitService.validateTicket(phoneNumber, numberOfTicket);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @GetMapping("/refund-ticket")
    public ResponseEntity<Void> refundTicket(@RequestParam String phoneNumber,
                                             @RequestParam String numberOfTicket) {
        Void response = empayitService.processRefund(phoneNumber, numberOfTicket);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

   @GetMapping("/event-types")
    public ResponseEntity<List<EventType>> listEventTypes(){
        List<EventType> eventTypes = empayitService.getAllEventTypes();
        return ResponseEntity.ok(eventTypes);
   }

   @GetMapping("/events/{type}")
    public ResponseEntity<List<Event>>listEventsByType(@PathVariable String eventType){
        List<Event> events = empayitService.getEventsByType(eventType);
        return ResponseEntity.ok(events);
   }

   @GetMapping("/tickets/{eventId}")
    public ResponseEntity<List<TicketBouquet>>listTicketBouquetsByEventId(@PathVariable Long eventId){
        List<TicketBouquet> ticketBouquets = empayitService.getTicketBouquetsByEventId(eventId);
        return ResponseEntity.ok(ticketBouquets);
   }
}
