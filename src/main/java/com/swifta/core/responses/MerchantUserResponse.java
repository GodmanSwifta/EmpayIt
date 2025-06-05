package com.swifta.core.responses;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.dto.MerchantUserDto;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.MerchantUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.request.AuthUserRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter

@AllArgsConstructor
@NoArgsConstructor
public class MerchantUserResponse {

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

    private AuthUserResponse authUserResponse;

    private String merchantId;

    private String roleId;

    public MerchantUserResponse(MerchantUser merchantUser) {
        this.id = merchantUser.getId();
        this.userId = merchantUser.getUserId();
        this.merchantId = merchantUser.getMerchant().getMerchantId();
        this.roleId = merchantUser.getRole() != null ? merchantUser.getRole().getRoleId() : null;
        this.active = merchantUser.isActive();
        this.authUserResponse = new AuthUserResponse(merchantUser.getAuthUser());
        this.owner = merchantUser.isOwner();
    }

    public MerchantUserResponse(MerchantUserDto merchantUserDto) {
        this.id = merchantUserDto.getId();
        this.userId = merchantUserDto.getUserId();
        this.merchantId = merchantUserDto.getMerchantId();
        this.roleId = merchantUserDto.getRoleId();
        this.active = merchantUserDto.isActive();
        this.authUserResponse = new AuthUserResponse(merchantUserDto.getAuthUser());
        this.owner = merchantUserDto.isOwner();
    }

//
//    public MerchantUserResponse(String merchantId, AuthUserRequest authUserRequest) {
//        this(authUserRequest);
//        this.merchantId = merchantId;
//    }
//
//    public MerchantUserResponse(AuthUserRequest authUserRequest) {
//        this.authUser = new AuthUserDto();
//        this.authUser.setEmail(authUserRequest.getEmail());
//        this.authUser.setFirstName(authUserRequest.getFirstName());
//        this.authUser.setLastName(authUserRequest.getLastName());
//        this.authUser.setPhone(authUserRequest.getPhone());
//        this.authUser.setMale(authUserRequest.getMale());
//        this.roleId = authUserRequest.getRole();
//
//
//        this.active = authUserRequest.isActive();
//    }
//
//    public MerchantUserResponse(AuthUserDto authUserDto) {
//        this.authUser = authUserDto;
//    }

    public MerchantUserResponse(SharedUserDetails sharedUserDetails) {
        this((MerchantUser) sharedUserDetails);
    }
//
//
//    public static MerchantUser toMerchantUser(MerchantUserResponse merchantUserDto){
//        MerchantUser merchantUser = new MerchantUser();
//        merchantUser.setMerchant(null);
//        merchantUser.setRole(null);
//        merchantUser.setUserId(merchantUserDto.getUserId());
//        merchantUser.setAuthUser(AuthUserDto.toAuthUser(merchantUserDto.getAuthUser()));
//        merchantUser.setActive(merchantUserDto.isActive());
//        return merchantUser;
//    }


}
