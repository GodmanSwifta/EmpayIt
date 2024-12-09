package com.swifta.core.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationLoginResponse {
    private UserResponse userResponse;
    private boolean verified;
    private String accessToken;
    private String refreshToken;
    private long accessTokenExpireTime;
    private long refreshTokenExpireTime;
}
