package com.swifta.core.service;

import com.swifta.core.dto.*;
import com.swifta.core.enums.UserType;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.repository.AuthUserRepository;
import com.swifta.core.responses.AuthenticationLoginResponse;
import com.swifta.core.responses.UserResponse;
import com.swifta.core.security.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.IterableUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UtilityService utilityService;
    private final AuthUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final Map<String, ShareUserDetailsService> userServices;
    private final ApplicationEventPublisher applicationEventPublisher;


    @Override
    public boolean isUserEmpty() {
        return IterableUtils.isEmpty(repository.findAll());
    }

    @Override
    public AuthenticationLoginResponse login(LoginDto loginDto) {
        SharedUserDetails user = findByEmail(loginDto.getEmail(), loginDto.getUserType());
        AuthUser authUser = user.getAuthUser();

        authUser.setLastLogin(UtilityService.getCurrentTimeStamp());
        user.setLastLogin(UtilityService.getCurrentTimeStamp());

        save(authUser);
        user = save(user);
        return getLoginTokenResponse(user);
    }

    @Override
    public AuthUser findAuthUserByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    @Override
    public AuthUser findAuthUserByPhone(String phone) {
        return repository.findByPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("User", "phone", phone));
    }

    @Override
    public SharedUserDetails findById(String id, UserType userType) {
        return userServices.get(userType.name()).findById(id);
    }

    @Override
    public AuthUser save(AuthUser user) {
        return repository.save(user);
    }

    @Override
    public AuthUser createAuthUser(AuthUserDto dto) {
        var user = repository.findByEmail(dto.getEmail());
        return user.orElseGet(() -> save(AuthUser.builder()
                .email(dto.getEmail())
                .userId(String.valueOf(UUID.randomUUID()).concat("_auth_uid"))
                .password(passwordEncoder.encode(dto.getPassword()))
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .phone(dto.getPhone())
                .active(false)
                .deleted(false)
                .verified(true)
                .isMale(dto.getMale())
                .resetPassword(0)
                .build()));
    }

    @Override
    public SharedUserDetails save(SharedUserDetails user) {
        return userServices.get(user.getUserType().name()).save(user);
    }

    @Override
    public SharedUserDetails findByEmail(String email, UserType userType) {
        AuthUser authUser = findAuthUserByEmail(email);
        return userServices.get(userType.name()).findByAuthUser(authUser);
    }

    @Override
    public String resendOtpCode(String email, UserType userType) {
        SharedUserDetails user = findByEmail(email, userType);

        AuthUser authUser = user.getAuthUser();
        authUser.setVerified(false);
        authUser = save(authUser);

        String otp = sendConfirmationOTPSMS(authUser.getPhone());

        user.setToken(otp);
        user.setTokenSentAt(LocalDateTime.now());
        user = save(user);

//        applicationEventPublisher.publishEvent(new ResendOTPEvent(user, otp));

        return otp;
    }


    public String sendConfirmationOTPSMS(String phone) {
        String otp = UtilityService.generateOtp(4);
        String message = "Your OTP is " + otp;
//        applicationEventPublisher.publishEvent(new SMSNotificationEvent(phone, message, "OTP"));
        return otp;
    }

    @Override
    public void changePassword(ChangePasswordDto changePasswordDto, PasswordEncoder passwordEncoder) {
        String oldPassword = changePasswordDto.getCurrentPassword();
        String newPassword = changePasswordDto.getNewPassword();
        String confirmPassword = changePasswordDto.getConfirmPassword();

        AuthUser user = utilityService.getLoggedInUser();

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BadRequestException("Incorrect old password");
        }

        if (!newPassword.equals(confirmPassword)) {
            throw new BadRequestException("New and Confirm password do not match");
        }

        String encryptedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encryptedPassword);
        user.setResetPassword(0);

        save(user);
    }

    @Override
    public void forgotPassword(ForgotPasswordDto forgotPasswordDto, PasswordEncoder passwordEncoder) {
        String email = cleanUpEmail(forgotPasswordDto.getEmail());
        AuthUser user = findAuthUserByEmail(email);
        String plainPassword = UtilityService.generateRandomChars(7);
        String encryptedPassword = passwordEncoder.encode(plainPassword);

        user.setPassword(encryptedPassword);
        user.setResetPassword(1);
        user = save(user);
//        emailService.sendForgotPasswordEmail(user, plainPassword);
    }

    @Override
    public AuthenticationLoginResponse refreshToken(RefreshTokenDto refreshTokenDto) {

        return null;
    }

    private AuthenticationLoginResponse getLoginTokenResponse(SharedUserDetails user) {
        AuthUser authUser = user.getAuthUser();
        AppUserDetails userDetails = new AppUserDetailsImpl(user);
        AccessTokenDetails accessTokenDetails = this.jwtTokenProvider.generateToken(userDetails);
        RefreshTokenDetails refreshTokenDetails = this.jwtTokenProvider.generateRefreshToken(userDetails);

        return new AuthenticationLoginResponse(new UserResponse(authUser),
                authUser.isVerified(),
                accessTokenDetails.getAccessToken(),
                refreshTokenDetails.getRefreshToken(),
                accessTokenDetails.getExpireTime(),
                refreshTokenDetails.getExpireTime());
    }

    private String cleanUpEmail(String email) {
        return email.toLowerCase().replaceAll("\\s+", "").trim();
    }
}
