package com.swifta.core.security;

import com.swifta.core.enums.UserType;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.Role;
import com.swifta.core.models.SharedUserDetails;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.Objects.isNull;


public class AppUserDetailsImpl implements AppUserDetails {

    private final SharedUserDetails appUser;
    private final String userId;
    private final String username;
    private final String userType;
    private final String password;
    private final boolean isActive;
    private final boolean isVerified;
    private boolean googleAuth;

    public AppUserDetailsImpl(SharedUserDetails appUser) {
        this.appUser = appUser;

        if (isNull(appUser.getUserType())) {
            throw new BadRequestException("Authentication Incomplete");
        }
        AuthUser authUser = appUser.getAuthUser();
        this.userId = appUser.getEntityId();
        this.username = authUser.getEmail();
        this.userType = appUser.getUserType().toString();
        this.password = appUser.getPassword();
        this.isActive = appUser.isActive();
        this.isVerified = authUser.isVerified();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Role role = appUser.getRole();
        if (role == null) {
            return null;
        }
        List<SimpleGrantedAuthority> authorityList = role.getPermissions()
                .stream().map(permission -> new SimpleGrantedAuthority(permission.getName()))
                .collect(Collectors.toList());
        authorityList.add(new SimpleGrantedAuthority(appUser.getRole().getName()));
        return authorityList;
    }

    @Override
    public SharedUserDetails getAppUser() {
        return this.appUser;
    }

    @Override
    public String getUserId() {
        return this.userId;
    }

    @Override
    public UserType getUserType() {
        return appUser.getUserType();
    }

    @Override
    public String getUserTypeString() {
        return userType;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.isActive;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.isActive;
    }

    @Override
    public boolean isGoogleAuth() {
        return this.googleAuth;
    }

    @Override
    public void setGoogleAuth(boolean googleAuth) {
        this.googleAuth = googleAuth;
    }

    @Override
    public boolean isVerified() {
        return this.isVerified;
    }

    @Override
    public boolean isOnboardingComplete() {
        return true;
    }
}
