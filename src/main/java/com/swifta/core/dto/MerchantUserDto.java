package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.enums.UserType;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.*;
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

    public MerchantUserDto(String merchantId, AuthUserRo authUserRo) {
        this(authUserRo);
        this.merchantId = merchantId;
    }

    public MerchantUserDto(AuthUserRo authUserRo) {
        this.authUser = new AuthUserDto();
        this.authUser.setEmail(authUserRo.getEmail());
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
        this.authUser.setPhone(authUserRo.getPhone());
        this.authUser.setMale(authUserRo.getMale());
        this.roleName = authUserRo.getRole();

        this.merchantId = IdConfig.generateMerchantId();
        this.active = authUserRo.isActive();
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
