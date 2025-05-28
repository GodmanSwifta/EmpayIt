package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.responses.AdminUserResponse;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.request.AuthUserRequest;
import com.swifta.core.service.AdminService;
import com.swifta.core.service.UtilityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/admin-users")
public class AdminUserController {

    private final AdminService adminService;

    //tested
    @PostMapping
    public ResponseEntity<AppSuccessResponse<AdminUserResponse>> create(@RequestBody AuthUserRequest authUserRequest) {

        SharedUserDetails sharedUserDetails = adminService.createAdminUser(authUserRequest);
        AdminUserResponse adminUserResponse = new AdminUserResponse(sharedUserDetails);
        AppSuccessResponse<AdminUserResponse> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", adminUserResponse);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    //tested
    @PutMapping("/{id}")
    public ResponseEntity<AppSuccessResponse<AdminUserResponse>> update(@PathVariable String id, @RequestBody AuthUserRequest authUserRequest) {
        AdminUserDto adminUserDto = new AdminUserDto(id, authUserRequest);
        AdminUser adminUser = AdminUserDto.toAdminUser(adminUserDto);
        adminUserDto = (AdminUserDto) adminService.update(id, adminUser);
        AdminUserResponse adminUserResponse = new AdminUserResponse(adminUserDto);
        AppSuccessResponse<AdminUserResponse> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", adminUserResponse);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppSuccessResponse<AdminUserResponse>> readById(@PathVariable String id) {
        AdminUserDto adminUserDto = adminService.findByAdminId(id);
        AdminUserResponse adminUserResponse = new AdminUserResponse(adminUserDto);
        AppSuccessResponse<AdminUserResponse> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", adminUserResponse);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

//    @RequestMapping( value = "/readAll", method = RequestMethod.GET)
//    public ResponseEntity<AppSuccessResponse<SharedUserDetails>> readAll(HttpServletRequest request) {
//        List<SharedUserDetails> sharedUserDetailsList = adminService.findAll();
//        AppSuccessResponse<List<SharedUserDetails>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
//                ResponseStatusCode.OK, "Successful", sharedUserDetailsList);
//        return new ResponseEntity<>(successResponse, HttpStatus.OK);
//    }
}
