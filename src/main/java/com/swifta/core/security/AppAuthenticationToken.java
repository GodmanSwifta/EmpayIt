package com.swifta.core.security;

import com.swifta.core.enums.UserType;
import lombok.Getter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class AppAuthenticationToken extends UsernamePasswordAuthenticationToken {

    @Getter
    private final UserType userType;
    private final boolean isGoogleAuth;

    public AppAuthenticationToken(Object principal, Object credentials, UserType userType) {
        super(principal, credentials);
        this.userType = userType;
        this.isGoogleAuth = false;
        super.setAuthenticated(false);
    }

    public AppAuthenticationToken(Object principal, Object credentials, UserType userType, boolean isGoogleAuth) {
        super(principal, credentials);
        this.userType = userType;
        this.isGoogleAuth = isGoogleAuth;
        super.setAuthenticated(false);
    }

    public AppAuthenticationToken(Object principal, Object credentials, UserType userType, boolean isGoogleAuth,
                                  Collection<? extends GrantedAuthority> authorities) {
        super(principal, !isGoogleAuth ? credentials : "", authorities);
        this.userType = userType;
        this.isGoogleAuth = isGoogleAuth;
    }

    public boolean isGoogleAuth() {
        return isGoogleAuth;
    }
}
