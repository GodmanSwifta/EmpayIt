package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.dto.AuthUserDto;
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

    private static AdminService adminService;
    private static RoleService roleService;
    private static AuthUserService authUserService;

    @PostMapping("")
    public ResponseEntity<?> create(AuthUserRequest authUserRequest) {
        AdminUser adminUser = null;
        AdminUserDto adminUserDto = null;
        AuthUserDto authUserDto = authUserService.findByEmail(authUserRequest.getEmail());
        if(authUserDto != null) {
            adminUserDto = new AdminUserDto(authUserDto);
        } else {
            authUserDto = new AuthUserDto(authUserRequest);
            authUserDto.setUserId(authUserService.generateUserId());
            authUserDto = authUserService.save(authUserDto);
            adminUserDto = new AdminUserDto(authUserDto);
        }
        adminUser = AdminUserDto.toAdminUser(adminUserDto);
        adminUser.setRole(roleService.findByName(adminUserDto.getRoleName()));
        SharedUserDetails sharedUserDetails = adminService.save(adminUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, AuthUserRequest authUserRequest) {
        AdminUserDto adminUserDto = new AdminUserDto(id, authUserRequest);
        AdminUser adminUser = AdminUserDto.toAdminUser(adminUserDto);
        SharedUserDetails sharedUserDetails = adminService.update(id, adminUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> readById(@PathVariable String id) {
        SharedUserDetails sharedUserDetails = adminService.findById(id);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

//    @RequestMapping( value = "/readAll", method = RequestMethod.GET)
//    public ResponseEntity<?> readAll(HttpServletRequest request) {
//        List<SharedUserDetails> sharedUserDetailsList = adminService.findAll();
//        AppSuccessResponse<List<SharedUserDetails>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
//                ResponseStatusCode.OK, "Successful", sharedUserDetailsList);
//        return new ResponseEntity<>(successResponse, HttpStatus.OK);
//    }
}
