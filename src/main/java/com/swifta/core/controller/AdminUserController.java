package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.AdminService;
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
@RequestMapping("/admin-user")
public class AdminUserController {

    private static AdminService adminService;
    private static RoleService roleService;

    @RequestMapping( value = "/create", method = RequestMethod.POST)
    public ResponseEntity<?> create(AdminUserDto adminUserDto, HttpServletRequest request) {
        AdminUser adminUser = AdminUserDto.toAdminUser(adminUserDto);
        adminUser.setRole(roleService.findByName(adminUserDto.getRoleName()));
        SharedUserDetails sharedUserDetails = adminService.save(adminUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/update/{id}", method = RequestMethod.POST)
    public ResponseEntity<?> update(@PathVariable String id, AdminUserDto adminUserDto, HttpServletRequest request) {
        AdminUser adminUser = AdminUserDto.toAdminUser(adminUserDto);
        SharedUserDetails sharedUserDetails = adminService.update(id, adminUser);
        AppSuccessResponse<SharedUserDetails> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", sharedUserDetails);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/read/{id}", method = RequestMethod.GET)
    public ResponseEntity<?> readById(@PathVariable String id, HttpServletRequest request) {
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
