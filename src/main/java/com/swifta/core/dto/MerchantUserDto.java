package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.models.*;
import com.swifta.core.request.AuthUserRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    private String roleId;

    public MerchantUserDto(MerchantUser merchantUser) {
        this.id = merchantUser.getId();
        this.userId = merchantUser.getUserId();
        this.merchantId = merchantUser.getMerchant().getMerchantId();
        this.roleId = merchantUser.getRole() != null ? merchantUser.getRole().getRoleId() : null;
        this.active = merchantUser.isActive();
        this.authUser = new AuthUserDto(merchantUser.getAuthUser());
        this.owner = merchantUser.isOwner();
    }

    public MerchantUserDto(String merchantId, AuthUserRequest authUserRequest) {
        this(authUserRequest);
        this.merchantId = merchantId;
    }

    public MerchantUserDto(AuthUserRequest authUserRequest) {
        this.authUser = new AuthUserDto();
        this.authUser.setEmail(authUserRequest.getEmail());
        this.authUser.setFirstName(authUserRequest.getFirstName());
        this.authUser.setLastName(authUserRequest.getLastName());
        this.authUser.setPhone(authUserRequest.getPhone());
        this.authUser.setMale(authUserRequest.getMale());
        this.roleId = authUserRequest.getRole();


        this.active = authUserRequest.isActive();
    }

    public MerchantUserDto(AuthUserDto authUserDto) {
        this.authUser = authUserDto;
    }


    public static MerchantUser toMerchantUser(MerchantUserDto merchantUserDto){
        MerchantUser merchantUser = new MerchantUser();
        merchantUser.setMerchant(null);
        merchantUser.setRole(null);
        merchantUser.setUserId(merchantUserDto.getUserId());
        merchantUser.setAuthUser(AuthUserDto.toAuthUser(merchantUserDto.getAuthUser()));
        merchantUser.setActive(merchantUserDto.isActive());
        return merchantUser;
    }


}
