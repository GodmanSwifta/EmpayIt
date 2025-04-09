package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.dto.MerchantUserDto;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.MerchantUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.ro.AuthUserRequest;
import com.swifta.core.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/merchant-users")
public class MerchantUserController {

    private final MerchantUserService merchantUserService;
    private final RoleService roleService;
    private final MerchantService merchantService;
    private final AuthUserService authUserService;

    //tested
    @PostMapping("")
    public ResponseEntity<?> create(@RequestBody AuthUserRequest authUserRequest) {

        SharedUserDetails sharedUserDetails = merchantUserService.createMerchantUser(authUserRequest);

        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
    //tested
    @PutMapping("/{merchantId}")
    public ResponseEntity<?> update(@PathVariable String merchantId, @RequestBody AuthUserRequest authUserRequest) {
        MerchantUserDto merchantUserDto = new MerchantUserDto(merchantId, authUserRequest);
        MerchantUser merchantUser = MerchantUserDto.toMerchantUser(merchantUserDto);
        SharedUserDetails sharedUserDetails = merchantUserService.update(merchantId, merchantUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
    //TODO: @Adesire, This returning billions of duplicated due to SharedUserDetails, am confused
    @GetMapping("/merchant/{id}")
    public ResponseEntity<?> readByMerchantId(@PathVariable String id) {
        List<SharedUserDetails> sharedUserDetailsList = merchantUserService.findByMerchantId(id);
        AppSuccessResponse<List<SharedUserDetails>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetailsList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    //TODO: @Adesire, This returning billions of duplicated due to SharedUserDetails, am confused
    @GetMapping("/{id}")
    public ResponseEntity<?> readByMerchantUserId(@PathVariable String id) {
        SharedUserDetails sharedUserDetails = merchantUserService.findById(id);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

//    @RequestMapping( value = "/readAll", method = RequestMethod.GET)
//    public ResponseEntity<?> readAll() {
//        List<SharedUserDetails> sharedUserDetailsList = merchantUserService.findAll();
//        AppSuccessResponse<List<SharedUserDetails>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
//                ResponseStatusCode.OK, "Successful", sharedUserDetailsList);
//        return new ResponseEntity<>(successResponse, HttpStatus.OK);
//    }
}
