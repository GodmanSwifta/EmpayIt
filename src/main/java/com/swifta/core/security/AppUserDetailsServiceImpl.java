package com.swifta.core.security;

import com.swifta.core.enums.UserType;
import com.swifta.core.service.AuthenticationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class AppUserDetailsServiceImpl implements AppUserDetailsService {

    private final AuthenticationService authenticationService;

    public AppUserDetailsServiceImpl(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @Override
    public AppUserDetails loadUserByIdAndUserType(String id, UserType userType) throws UsernameNotFoundException {
        return new AppUserDetailsImpl(authenticationService.findById(id, userType));
    }

    @Override
    public AppUserDetails loadUserByEmailAndUserType(String email, UserType userType, boolean isGoogleAuth) throws UsernameNotFoundException {
        AppUserDetails appUserDetails = new AppUserDetailsImpl(authenticationService.findByEmail(email, userType));
        appUserDetails.setGoogleAuth(isGoogleAuth);
        return appUserDetails;
    }
}
