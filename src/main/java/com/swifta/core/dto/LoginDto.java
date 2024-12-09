package com.swifta.core.dto;

import com.swifta.core.enums.UserType;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginDto {
    @NotEmpty(message = "Email is Required")
    private String email;
    @NotEmpty(message = "Password is Required")
    private String password;
    @NotEmpty(message = "UserType is Required")
    private UserType userType;
}
