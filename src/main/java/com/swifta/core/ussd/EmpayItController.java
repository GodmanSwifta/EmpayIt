package com.swifta.core.ussd;


import com.swifta.core.models.Customer;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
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
    public ResponseEntity<Customer> checkCustomerValidity(@RequestBody String PhoneNumber,String dob){
        Customer customerCheck = empayitService.validateCustomer(PhoneNumber, dob);
        return new ResponseEntity<>(customerCheck, HttpStatus.OK);

    }

    @PostMapping("/customer-create")
    public ResponseEntity<Customer> createCustomer(@RequestBody String Phone, String dob){
        Customer customerCreate = empayitService.createCustomer(Phone,dob);
        return new ResponseEntity<>(customerCreate, HttpStatus.OK);
    }

    @PostMapping("/validate-number")
    public ResponseEntity<Customer> validatePhoneNumber(@RequestBody String Phone){
        Customer validateNumber = empayitService.phoneNumberValidation(Phone);
        return new ResponseEntity<>(validateNumber, HttpStatus.OK);
    }


    @PostMapping("/confirm-resend")
    public ResponseEntity<Customer> confirmResend(@RequestBody String Phone){
        Customer resendTicket = empayitService.confirmResend(Phone);
        return new ResponseEntity<>(resendTicket,HttpStatus.OK);
    }





}
