package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.MerchantService;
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
@RequestMapping("/merchant")
public class MerchantController {

    private static MerchantService merchantService;

    @RequestMapping( value = "/create", method = RequestMethod.POST)
    public ResponseEntity<?> create(MerchantDto merchantDto, HttpServletRequest request) {

        merchantDto = merchantService.save(merchantDto);
        AppSuccessResponse<MerchantDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", merchantDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/update/{id}", method = RequestMethod.POST)
    public ResponseEntity<?> update(@PathVariable String id, MerchantDto merchantDto, HttpServletRequest request) {
        merchantDto = merchantService.update(id, merchantDto);
        AppSuccessResponse<MerchantDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", merchantDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/read/{id}", method = RequestMethod.GET)
    public ResponseEntity<?> readById(@PathVariable String id, HttpServletRequest request) {
        MerchantDto merchantDto = merchantService.findByMerchantId(id);
        AppSuccessResponse<MerchantDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", merchantDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/readAll", method = RequestMethod.GET)
    public ResponseEntity<?> readAll(HttpServletRequest request) {
        List<MerchantDto> merchantDtoList = merchantService.findAll();
        AppSuccessResponse<List<MerchantDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", merchantDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
