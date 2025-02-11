package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.CustomerDto;
import com.swifta.core.dto.CustomerDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.CustomerService;
import com.swifta.core.service.UtilityService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/customers")
public class CustomerController {

    private static CustomerService customerService;

    @PostMapping("")
    public ResponseEntity<?> create(CustomerDto customerDto) {

        customerDto = customerService.save(customerDto);
        AppSuccessResponse<CustomerDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", customerDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, CustomerDto customerDto) {
        customerDto = customerService.update(id, customerDto);
        AppSuccessResponse<CustomerDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", customerDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> readById(@PathVariable String userId) {
        CustomerDto customerDto = customerService.findByUserId(userId);
        AppSuccessResponse<CustomerDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", customerDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("")
    public ResponseEntity<?> readAll() {
        List<CustomerDto> customerDtoList = customerService.findAll();
        AppSuccessResponse<List<CustomerDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", customerDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
