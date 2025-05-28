package com.swifta.core.responses;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.request.AuthUserRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminUserResponse {
    @JsonIgnore
    private long id;

    private String adminId;

    private String creator;
    private boolean active;
    private int deleted;

    private Timestamp lastLogin;

    private String token;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime tokenSentAt;

    private AuthUserResponse authUserResponse;


    private String roleId;

//    public AdminUserResponse(String adminId, AuthUserRequest authUserRequest) {
//        this(authUserRequest);
//        this.adminId = adminId;
//    }
//
//    public AdminUserResponse(AuthUserRequest authUserRequest) {
//        this.authUser = new AuthUserResponse();
//
//        this.authUser.setFirstName(authUserRequest.getFirstName());
//        this.authUser.setLastName(authUserRequest.getLastName());
//        this.authUser.setEmail(authUserRequest.getEmail());
//        this.authUser.setPhone(authUserRequest.getPhone());
//        this.authUser.setMale(authUserRequest.getMale());
//        this.roleId = authUserRequest.getRole();
//
//
//        this.active = authUserRequest.isActive();
//    }
//
    public AdminUserResponse(AdminUser adminUser) {
        this.adminId = adminUser.getAdminId();
        this.creator = adminUser.getCreator();
        this.active = adminUser.isActive();
        this.deleted = adminUser.getDeleted();
        this.roleId = adminUser.getRole().getRoleId();
        this.authUserResponse= new AuthUserResponse(adminUser.getAuthUser());
    }

    public AdminUserResponse(AdminUserDto adminUserDto) {
        this.adminId = adminUserDto.getAdminId();
        this.creator = adminUserDto.getCreator();
        this.active = adminUserDto.isActive();
        this.deleted = adminUserDto.getDeleted();
        this.roleId = adminUserDto.getRoleId();
        this.authUserResponse= new AuthUserResponse(adminUserDto.getAuthUser());
    }
//
//    public AdminUserResponse(AuthUserDto authUserDto) {
//        this.authUser = authUserDto;
//    }
//
    public AdminUserResponse(SharedUserDetails sharedUserDetails) {
        this((AdminUser) sharedUserDetails);
    }
//
//
//    public static AdminUser toAdminUser(AdminUserResponse adminUserDto) {
//        AdminUser adminUser = new AdminUser();
//        adminUser.setAdminId(adminUserDto.getAdminId());
//        adminUser.setAuthUser(AuthUserDto.toAuthUser(adminUserDto.getAuthUser()));
//        adminUser.setActive(adminUserDto.isActive());
//        adminUser.setDeleted(adminUserDto.getDeleted());
//        adminUser.setId(adminUserDto.getId());
//        adminUser.setRole(null);
//        return adminUser;
//    }


}
