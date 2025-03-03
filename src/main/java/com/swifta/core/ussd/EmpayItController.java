package com.swifta.core.ussd;


import com.swifta.core.dto.Phone;
import com.swifta.core.dto.TicketDto;
import com.swifta.core.dto.request.CreateCustomerRequest;
import com.swifta.core.models.Customer;
import com.swifta.core.responses.CustomerResponse;
import com.swifta.core.responses.ResendTicketResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping(path= "/empayit", produces = MediaType.APPLICATION_JSON_VALUE)
public class EmpayItController {

    private final EmpayItService empayitService;

    @PostMapping("/customer-validity")
    public ResponseEntity<CustomerResponse> checkCustomerValidity(@RequestBody Phone phoneNumber){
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





}
