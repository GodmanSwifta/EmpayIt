package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.enums.UserType;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.Role;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.ro.AuthUserRo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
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


    private String roleName;

    public AdminUserDto (String adminId, AuthUserRo authUserRo) {
        this(authUserRo);
        this.adminId = adminId;
    }

    public AdminUserDto (AuthUserRo authUserRo) {
        this.authUser = new AuthUserDto();

        String fullName = authUserRo.getName().trim();
        this.authUser.setFirstName(fullName.split(" ").length > 1 ? fullName.split(" ")[0] : fullName);

        String lastName = "";
        boolean first = true;
        for(String name : fullName.split(" ")){
            if(first) {
                first = false;
            } else {
                lastName = lastName.concat(name).concat(" ");
            }
        }
        this.authUser.setLastName(lastName.trim());
        this.authUser.setEmail(authUserRo.getEmail());
        this.authUser.setPhone(authUserRo.getPhone());
        this.authUser.setMale(authUserRo.getMale());
        this.roleName = authUserRo.getRole();

        this.adminId = IdConfig.generateAdminId();
        this.active = authUserRo.isActive();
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
