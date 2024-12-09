package com.swifta.core.dto;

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
}
