package com.swifta.core.security;

import com.swifta.core.enums.UserType;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

public class AppAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    public static final String USER_TYPE_KEY = "userType";

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request,
                                                HttpServletResponse response) throws AuthenticationException {
        if (!request.getMethod().equals("POST")) {
            throw new AuthenticationServiceException("Authentication method not supported: "
                    + request.getMethod());
        }
        AppAuthenticationToken authRequest = getAuthRequest(request);
        setDetails(request, authRequest);
        return this.getAuthenticationManager().authenticate(authRequest);
    }

    private AppAuthenticationToken getAuthRequest(HttpServletRequest request) {
        String username = obtainUsername(request);
        String password = obtainPassword(request);
        String userType = obtainUserType(request);

        if (username == null) {
            username = "";
        }
        if (password == null) {
            password = "";
        }
        if (userType == null) {
            userType = "";
        }

        return new AppAuthenticationToken(username, password, UserType.valueOf(userType));
    }

    private String obtainUserType(HttpServletRequest request) {
        return request.getParameter(USER_TYPE_KEY);
    }
}
