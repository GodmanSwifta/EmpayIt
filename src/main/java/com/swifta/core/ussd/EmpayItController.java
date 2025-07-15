package com.swifta.core.ussd;


import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.responses.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path= "/v1/empayit", produces = MediaType.APPLICATION_JSON_VALUE)
public class EmpayItController {

    private final EmPayItService empayitService;

    @GetMapping("/customer-validity")
    @SecurityRequirements()
    public ResponseEntity<CustomerResponse> checkCustomerValidity(@RequestParam String phoneNumber){
        CustomerResponse customerValidate= empayitService.validateCustomer(phoneNumber);
        return ResponseEntity.ok(customerValidate);

    }

    @GetMapping("/agent/{phone}")
    @SecurityRequirements()
    public ResponseEntity<AgentResponse> checkAgentValidity(@PathVariable String phone){
        AgentResponse agentResponse = empayitService.validateAgent(phone);
        return ResponseEntity.ok(agentResponse);

    }

    @PostMapping("/create-customer")
    @SecurityRequirements()
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CreateCustomerRequest createCustomer){
        CustomerResponse customerCreate = empayitService.createCustomer(createCustomer);

        return ResponseEntity.ok(customerCreate);
    }



//    @PostMapping("/confirm-resend")
//    @SecurityRequirements()
//    public ResponseEntity<ResendTicketResponse> confirmResend(@PathVariable String phone){
//        ResendTicketResponse resendTicket = empayitService.confirmResend(phone);
//        return ResponseEntity.ok(resendTicket);
//    }


    @PostMapping("/validate-ticket")
    @SecurityRequirements()
    public ResponseEntity<Boolean> validateTicket( @RequestBody String phoneNumber,
                                                   @RequestBody String numberOfTicket) {
        boolean response = empayitService.validateTicket(phoneNumber, numberOfTicket);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @GetMapping("/refund-ticket")
    @SecurityRequirements()
    public ResponseEntity<Void> refundTicket(@RequestParam String phoneNumber,
                                             @RequestParam String numberOfTicket) {
          empayitService.processRefund(phoneNumber, numberOfTicket);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/event-types")
    @SecurityRequirements()
    public ResponseEntity<List<EventTypeResponse>> listEventTypes(){
        List<EventTypeResponse> eventTypes = empayitService.getAllEventTypes();
        return ResponseEntity.ok(eventTypes);
   }

   @GetMapping("/events/{type}")
   @SecurityRequirements()
   public ResponseEntity<List<EventResponse>>listEventsByType(@PathVariable String type){
        List<EventResponse> events = empayitService.getEventsByType(type);
        return ResponseEntity.ok(events);
   }

   @GetMapping("/tickets/{eventId}")
   @SecurityRequirements()
   public ResponseEntity<List<TicketBouquetResponse>>listTicketBouquetsByEventId(@PathVariable String eventId){
        List<TicketBouquetResponse> ticketBouquets = empayitService.getTicketBouquetsByEventId(eventId);
        return ResponseEntity.ok(ticketBouquets);
   }
}
