package com.swifta.core.ro;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthUserRo {
    @NotEmpty(message = "Email is Required")
    private String email;
    @NotEmpty(message = "Password is Required")
    private String password;
    @NotEmpty(message = "name is Required")
    private String name;
    @NotEmpty(message = "role is Required")
    private String role;
    @NotEmpty(message = "Phone is Required")
    private String phone;
    @NotEmpty(message = "Male is Required")
    private int male;
    private boolean active = true;
}
