package com.swifta.core.ro;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthUserRequest {
    @NotEmpty(message = "Email is Required")
    private String email;
    @NotEmpty(message = "Password is Required")
    private String password;
    @NotEmpty(message = "Firstname is Required")
    private String firstName;
    @NotEmpty(message = "Lastname is Required")
    private String lastName;
    @NotEmpty(message = "role is Required")
    private String role; //Todo: long or string to be decided
    @NotEmpty(message = "Phone is Required")
    private String phone;
    @NotEmpty(message = "Male is Required")
    private int male;
    private boolean active;
    private String merchantId;
}
