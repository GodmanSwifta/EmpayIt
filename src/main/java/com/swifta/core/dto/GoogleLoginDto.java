package com.swifta.core.dto;

import com.swifta.core.enums.UserType;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GoogleLoginDto {
    @NotBlank
    private String googleIdToken;
    private UserType userType;
}
