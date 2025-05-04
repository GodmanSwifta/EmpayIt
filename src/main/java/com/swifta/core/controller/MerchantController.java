package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.request.MerchantRequest;
import com.swifta.core.service.MerchantService;
import com.swifta.core.service.UtilityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/merchants")
public class MerchantController {

    private final MerchantService merchantService;
    //tested
    @PostMapping("")
    public ResponseEntity<?> create(@RequestBody MerchantRequest merchantRequest) {

        MerchantDto merchantDto = merchantService.createMerchant(merchantRequest);
        AppSuccessResponse<MerchantDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", merchantDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    //tested
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody MerchantRequest merchantRequest) {
        MerchantDto merchantDto = merchantService.update(id, merchantRequest);
        AppSuccessResponse<MerchantDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", merchantDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
    //tested
    @GetMapping("/{id}")
    public ResponseEntity<?> readById(@PathVariable String id) {
        MerchantDto merchantDto = merchantService.findByMerchantId(id);
        AppSuccessResponse<MerchantDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", merchantDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
    //tested
    @GetMapping("")
    public ResponseEntity<?> readAll() {
        List<MerchantDto> merchantDtoList = merchantService.findAll();
        AppSuccessResponse<List<MerchantDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", merchantDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
