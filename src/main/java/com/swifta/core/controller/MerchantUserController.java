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

    private static MerchantUserService merchantUserService;
    private static RoleService roleService;
    private static MerchantService merchantService;
    private static AuthUserService authUserService;

    @PostMapping("")
    public ResponseEntity<?> create(AuthUserRequest authUserRequest) {

        MerchantUser merchantUser = null;
        MerchantUserDto merchantUserDto = null;
        AuthUserDto authUserDto = authUserService.findByEmail(authUserRequest.getEmail());
        if(authUserDto != null) {
            merchantUserDto = new MerchantUserDto(authUserDto);
        } else {
            authUserDto = new AuthUserDto(authUserRequest);
            authUserDto.setUserId(authUserService.generateUserId());
            authUserDto = authUserService.save(authUserDto);
            merchantUserDto = new MerchantUserDto(authUserDto);
        }
        merchantUser = MerchantUserDto.toMerchantUser(merchantUserDto);
        merchantUser.setRole(roleService.findByName(merchantUserDto.getRoleName()));
        merchantUser.setMerchant(MerchantDto.toMerchant(merchantService.findByMerchantId(merchantUserDto.getMerchantId())));
        SharedUserDetails sharedUserDetails = merchantUserService.save(merchantUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{merchantId}")
    public ResponseEntity<?> update(@PathVariable String merchantId, AuthUserRequest authUserRequest) {
        MerchantUserDto merchantUserDto = new MerchantUserDto(merchantId, authUserRequest);
        MerchantUser merchantUser = MerchantUserDto.toMerchantUser(merchantUserDto);
        SharedUserDetails sharedUserDetails = merchantUserService.update(merchantId, merchantUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> readById(@PathVariable String id) {
        List<SharedUserDetails> sharedUserDetailsList = merchantUserService.findByMerchantId(id);
        AppSuccessResponse<List<SharedUserDetails>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetailsList);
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
