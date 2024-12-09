package com.swifta.core.dto;

import com.swifta.core.enums.UserType;
import lombok.Data;

@Data
public class RefreshTokenDto {

    private String refreshToken;
    private UserType userType;

}
