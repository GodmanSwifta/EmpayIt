package com.swifta.core.service;

import com.swifta.core.dto.*;
import com.swifta.core.enums.UserType;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.responses.AuthenticationLoginResponse;
import org.springframework.security.crypto.password.PasswordEncoder;

public interface AuthenticationService {

    boolean isUserEmpty();

    AuthenticationLoginResponse login(LoginDto loginDto);

    AuthUser findAuthUserByEmail(String email);

    AuthUser findAuthUserByPhone(String phone);

    SharedUserDetails findById(String id, UserType userType);

    AuthUser save(AuthUser user);

    AuthUser createAuthUser(AuthUserDto dto);

    SharedUserDetails save(SharedUserDetails user);

    SharedUserDetails findByEmail(String email, UserType userType);

    String resendOtpCode(String email, UserType userType);

    void changePassword(ChangePasswordDto changePasswordDto, PasswordEncoder passwordEncoder);

    void forgotPassword(ForgotPasswordDto forgotPasswordDto, PasswordEncoder passwordEncoder);

    AuthenticationLoginResponse refreshToken(RefreshTokenDto refreshTokenDto);
}
