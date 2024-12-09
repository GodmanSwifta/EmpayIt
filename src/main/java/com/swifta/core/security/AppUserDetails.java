package com.swifta.core.security;

import com.swifta.core.enums.UserType;
import com.swifta.core.models.SharedUserDetails;
import org.springframework.security.core.userdetails.UserDetails;

public interface AppUserDetails extends UserDetails {

    SharedUserDetails getAppUser();

    String getUserId();

    UserType getUserType();

    String getUserTypeString();

    boolean isGoogleAuth();

    void setGoogleAuth(boolean googleAuth);

    boolean isVerified();

    boolean isOnboardingComplete();
}
