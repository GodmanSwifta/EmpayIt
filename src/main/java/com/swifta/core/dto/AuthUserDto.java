package com.swifta.core.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.MerchantUser;
import com.swifta.core.request.AuthUserRequest;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthUserDto {
    @JsonIgnore
    private long id;
    private String userId;
    @NotEmpty(message = "Email is Required")
    private String email;
    @NotEmpty(message = "Firstname is Required")
    private String firstName;
    @NotEmpty(message = "Lastname is Required")
    private String lastName;
    @NotEmpty(message = "Password is Required")
    private String password;
    @NotEmpty(message = "Phone is Required")
    private String phone;
    private int male;

    public AuthUserDto(AuthUser authUser) {
        this.id = authUser.getId();
        this.email = authUser.getEmail();
        this.firstName = authUser.getFirstName();
        this.lastName = authUser.getLastName();
        this.password = authUser.getPassword();
        this.phone = authUser.getPhone();
        this.male = authUser.getIsMale();
        this.userId = authUser.getUserId();
    }

    public AuthUserDto(AuthUserRequest authUserRequest) {
        this.email = authUserRequest.getEmail();
        this.firstName = authUserRequest.getFirstName();
        this.lastName = authUserRequest.getLastName();
        this.password = authUserRequest.getPassword();
        this.phone = authUserRequest.getPhone();
        this.male = authUserRequest.getMale();
    }

    public static AuthUser toAuthUser(AuthUserDto authUserDto) {
        AuthUser authUser = new AuthUser();
        authUser.setId(authUserDto.getId());
        authUser.setUserId(authUserDto.getUserId());
        authUser.setEmail(authUserDto.getEmail());
        authUser.setFirstName(authUserDto.getFirstName());
        authUser.setLastName(authUserDto.getLastName());
        authUser.setPassword(authUserDto.getPassword());
        authUser.setPhone(authUserDto.getPhone());
        authUser.setIsMale(authUserDto.getMale());
        return authUser;
    }
}
