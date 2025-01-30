package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.enums.UserType;
import com.swifta.core.models.*;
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
public class MerchantUserDto {

    @JsonIgnore
    private long id;
    private String userId;

    private String creator;
    private boolean active;
    private boolean owner;
    private int deleted;

//    private Timestamp lastLogin;

//    private String token;

//    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
//    private LocalDateTime tokenSentAt;

    private AuthUserDto authUser;

    private String merchantId;

    private String roleName;

    public MerchantUserDto(MerchantUser merchantUser) {
        this.id = merchantUser.getId();
        this.userId = merchantUser.getUserId();
        this.merchantId = merchantUser.getMerchant().getMerchantId();
        this.roleName = merchantUser.getRole().getName();
        this.active = merchantUser.isActive();
        this.authUser = new AuthUserDto(merchantUser.getAuthUser());
        this.owner = merchantUser.isOwner();
    }

    public static MerchantUser toMerchantUser(MerchantUserDto merchantUserDto){
        MerchantUser merchantUser = new MerchantUser();
        merchantUser.setMerchant(null);
        merchantUser.setRole(null);
        merchantUser.setUserId(merchantUserDto.getUserId());
        merchantUser.setAuthUser(AuthUserDto.toAuthUser(merchantUserDto.getAuthUser()));

        return merchantUser;
    }


}
