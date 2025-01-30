package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.dto.MerchantUserDto;
import com.swifta.core.models.MerchantUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.MerchantService;
import com.swifta.core.service.MerchantUserService;
import com.swifta.core.service.RoleService;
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
@RequestMapping("/merchant-user")
public class MerchantUserController {

    private static MerchantUserService merchantUserService;
    private static RoleService roleService;
    private static MerchantService merchantService;

    @RequestMapping( value = "/create", method = RequestMethod.POST)
    public ResponseEntity<?> create(MerchantUserDto merchantUserDto, HttpServletRequest request) {
        MerchantUser merchantUser = MerchantUserDto.toMerchantUser(merchantUserDto);
        merchantUser.setRole(roleService.findByName(merchantUserDto.getRoleName()));
        merchantUser.setMerchant(MerchantDto.toMerchant(merchantService.findByMerchantId(merchantUserDto.getMerchantId())));
        SharedUserDetails sharedUserDetails = merchantUserService.save(merchantUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/update/{merchantId}", method = RequestMethod.POST)
    public ResponseEntity<?> update(@PathVariable String merchantId, MerchantUserDto merchantUserDto, HttpServletRequest request) {
        MerchantUser merchantUser = MerchantUserDto.toMerchantUser(merchantUserDto);
        SharedUserDetails sharedUserDetails = merchantUserService.update(merchantId, merchantUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/read/{id}", method = RequestMethod.GET)
    public ResponseEntity<?> readById(@PathVariable String id, HttpServletRequest request) {
        List<SharedUserDetails> sharedUserDetailsList = merchantUserService.findByMerchantId(id);
        AppSuccessResponse<List<SharedUserDetails>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetailsList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

//    @RequestMapping( value = "/readAll", method = RequestMethod.GET)
//    public ResponseEntity<?> readAll(HttpServletRequest request) {
//        List<SharedUserDetails> sharedUserDetailsList = merchantUserService.findAll();
//        AppSuccessResponse<List<SharedUserDetails>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
//                ResponseStatusCode.OK, "Successful", sharedUserDetailsList);
//        return new ResponseEntity<>(successResponse, HttpStatus.OK);
//    }
}
