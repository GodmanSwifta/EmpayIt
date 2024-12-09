package com.swifta.core.responses;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.swifta.core.models.AuthUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String state;
    private String lga;
    private String profileUrl;
    private boolean active;
    private Boolean otpSent;

    public UserResponse(AuthUser user) {
        this.id = user.getUserId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.email = user.getEmail();
        this.phone = user.getPhone();
        this.profileUrl = user.getProfileUrl();
        this.active = user.isActive();
    }
}
