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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/customer")
public class CustomerController {

    private static CustomerService customerService;

    @RequestMapping( value = "/create", method = RequestMethod.POST)
    public ResponseEntity<?> create(CustomerDto customerDto, HttpServletRequest request) {

        customerDto = customerService.save(customerDto);
        AppSuccessResponse<CustomerDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", customerDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/update/{id}", method = RequestMethod.POST)
    public ResponseEntity<?> update(@PathVariable String id, CustomerDto customerDto, HttpServletRequest request) {
        customerDto = customerService.update(id, customerDto);
        AppSuccessResponse<CustomerDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", customerDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/read/{userId}", method = RequestMethod.GET)
    public ResponseEntity<?> readById(@PathVariable String userId, HttpServletRequest request) {
        CustomerDto customerDto = customerService.findByUserId(userId);
        AppSuccessResponse<CustomerDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", customerDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/readAll", method = RequestMethod.GET)
    public ResponseEntity<?> readAll(HttpServletRequest request) {
        List<CustomerDto> customerDtoList = customerService.findAll();
        AppSuccessResponse<List<CustomerDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", customerDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
