package com.swifta.core.ussd;


import com.swifta.core.dto.CreateCustomerDto;
import com.swifta.core.dto.CustomerResponseDto;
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
    public ResponseEntity<CustomerResponseDto> checkCustomerValidity(@RequestBody String PhoneNumber, String dob){
        CustomerResponseDto customerValidate= empayitService.validateCustomer(PhoneNumber, dob);
        return ResponseEntity.ok(customerValidate);

    }

    @PostMapping("/customer-create")
    public ResponseEntity<CustomerResponseDto> createCustomer(@RequestBody CreateCustomerDto createCustomer){
        CustomerResponseDto customerCreate = empayitService.createCustomer(createCustomer);

        return ResponseEntity.ok(customerCreate);
    }

    @PostMapping("/validate-number")
    public ResponseEntity<CustomerResponseDto> validatePhoneNumber(@RequestBody String Phone){
        Customer validateNumber = empayitService.phoneNumberValidation(Phone);


        CustomerResponseDto response = new CustomerResponseDto(validateNumber);



        return ResponseEntity.ok(response);
    }


    @PostMapping("/confirm-resend")
    public ResponseEntity<CustomerResponseDto> confirmResend(@RequestBody String Phone){
        Customer resendTicket = empayitService.confirmResend(Phone);

        CustomerResponseDto response = new CustomerResponseDto(resendTicket);


        return ResponseEntity.ok(response);
    }





}
