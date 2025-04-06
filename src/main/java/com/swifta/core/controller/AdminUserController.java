package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.ro.AuthUserRequest;
import com.swifta.core.service.AdminService;
import com.swifta.core.service.AuthUserService;
import com.swifta.core.service.RoleService;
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
    private final RoleService roleService;
    private final AuthUserService authUserService;

    @PostMapping
    public ResponseEntity<AppSuccessResponse<SharedUserDetails>> create(AuthUserRequest authUserRequest) {

        SharedUserDetails sharedUserDetails = authUserService.createAuthUser(authUserRequest);

        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppSuccessResponse<SharedUserDetails>> update(@PathVariable String id, AuthUserRequest authUserRequest) {
        AdminUserDto adminUserDto = new AdminUserDto(id, authUserRequest);
        AdminUser adminUser = AdminUserDto.toAdminUser(adminUserDto);
        SharedUserDetails sharedUserDetails = adminService.update(id, adminUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppSuccessResponse<SharedUserDetails>> readById(@PathVariable String id) {
        SharedUserDetails sharedUserDetails = adminService.findById(id);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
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
