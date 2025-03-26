package com.swifta.core.ro;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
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
    private boolean active = true;
}
