package com.swifta.core.ussd;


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
        Customer customerCheck = empayitService.validateCustomer(PhoneNumber, dob);

        CustomerResponseDto response = new CustomerResponseDto(
                customerCheck.getId(),
                customerCheck.getPhone(),
                customerCheck.getUserId(),
                customerCheck.getToken()
        );
        return ResponseEntity.ok(response);

    }

    @PostMapping("/customer-create")
    public ResponseEntity<CustomerResponseDto> createCustomer(@RequestBody String Phone, String dob){
        Customer customerCreate = empayitService.createCustomer(Phone,dob);

        CustomerResponseDto response = new CustomerResponseDto(
                customerCreate.getId(),
                customerCreate.getPhone(),
                customerCreate.getUserId(),
                customerCreate.getToken()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/validate-number")
    public ResponseEntity<CustomerResponseDto> validatePhoneNumber(@RequestBody String Phone){
        Customer validateNumber = empayitService.phoneNumberValidation(Phone);


        CustomerResponseDto response = new CustomerResponseDto(
                validateNumber.getId(),
                validateNumber.getPhone(),
                validateNumber.getUserId(),
                validateNumber.getToken()
        );



        return ResponseEntity.ok(response);
    }


    @PostMapping("/confirm-resend")
    public ResponseEntity<CustomerResponseDto> confirmResend(@RequestBody String Phone){
        Customer resendTicket = empayitService.confirmResend(Phone);

        CustomerResponseDto response = new CustomerResponseDto(
                resendTicket.getId(),
                resendTicket.getPhone(),
                resendTicket.getUserId(),
                resendTicket.getToken()
        );


        return ResponseEntity.ok(response);
    }





}
