package com.swifta.core.security;

import com.swifta.core.enums.UserType;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface AppUserDetailsService {
    AppUserDetails loadUserByIdAndUserType(String id, UserType userType) throws UsernameNotFoundException;

    AppUserDetails loadUserByEmailAndUserType(String email, UserType userType, boolean isGoogleAuth) throws UsernameNotFoundException;

}
