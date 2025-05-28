package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
public class AdminUserDto {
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

    private AuthUserDto authUser;


    private String roleId;

    public AdminUserDto (String adminId, AuthUserRequest authUserRequest) {
        this(authUserRequest);
        this.adminId = adminId;
    }

    public AdminUserDto (AuthUserRequest authUserRequest) {
        this.authUser = new AuthUserDto();

        this.authUser.setFirstName(authUserRequest.getFirstName());
        this.authUser.setLastName(authUserRequest.getLastName());
        this.authUser.setEmail(authUserRequest.getEmail());
        this.authUser.setPhone(authUserRequest.getPhone());
        this.authUser.setMale(authUserRequest.getMale());
        this.roleId = authUserRequest.getRole();


        this.active = authUserRequest.isActive();
    }

    public AdminUserDto (AdminUser adminUser) {
        this.adminId = adminUser.getAdminId();
        this.creator = adminUser.getCreator();
        this.active = adminUser.isActive();
        this.deleted = adminUser.getDeleted();
        this.roleId = adminUser.getRole().getRoleId();
        this.authUser= new AuthUserDto(adminUser.getAuthUser());
    }

    public AdminUserDto(AuthUserDto authUserDto) {
        this.authUser = authUserDto;
    }

    public AdminUserDto(SharedUserDetails sharedUserDetails) {
        this((AdminUser) sharedUserDetails);
    }


    public static AdminUser toAdminUser(AdminUserDto adminUserDto) {
        AdminUser adminUser = new AdminUser();
        adminUser.setAdminId(adminUserDto.getAdminId());
        adminUser.setAuthUser(AuthUserDto.toAuthUser(adminUserDto.getAuthUser()));
        adminUser.setActive(adminUserDto.isActive());
        adminUser.setDeleted(adminUserDto.getDeleted());
        adminUser.setId(adminUserDto.getId());
        adminUser.setRole(null);
        return adminUser;
    }

//    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
//    @Column(name = "created_at", nullable = false, updatable = false)
//    @CreationTimestamp
//    private LocalDateTime createdAt;
//
//    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
//    @Column(name = "updated_at")
//    @UpdateTimestamp
//    private LocalDateTime updatedAt;

//    @Override
//    public String getEntityId() {
//        return adminId;
//    }
//
//    @Override
//    public UserType getUserType() {
//        return UserType.ADMIN;
//    }
//
//    @Override
//    public String getPassword() {
//        return authUser.getPassword();
//    }
//
//    @Override
//    public boolean isActive() {
//        return authUser.isActive();
//    }
}
