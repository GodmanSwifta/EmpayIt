package com.swifta.core.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.enums.UserType;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.errors.ErrorResponse;
import com.swifta.core.errors.TokenExpiredException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Date;

@Slf4j
public class JwtAuthorizationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider tokenProvider;
    private final AppUserDetailsService appUserDetailsService;

    public JwtAuthorizationFilter(ApplicationContext context) {
        tokenProvider = context.getBean(JwtTokenProvider.class);
        appUserDetailsService = context.getBean(AppUserDetailsService.class);
    }

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws IOException {
        try {
            String token = getJwtFromRequest(request);

            if (StringUtils.hasText(token) && tokenProvider.validateToken(token)) {
                String userId = tokenProvider.getUserIdFromJWT(token);
                String userType = tokenProvider.getUserTypeFromJWT(token);
                boolean isGoogleAuth = tokenProvider.getIssuerIsGoogleFromJWT(token);

                AppUserDetails userDetails = appUserDetailsService.loadUserByIdAndUserType(userId,
                        UserType.valueOf(userType));

                if (!userDetails.isVerified()) {
                    throw new BadRequestException("Account not yet verified");
                }

                if (!userDetails.isEnabled()) {
                    throw new Exception("Account is inactive");
                }

                AppAuthenticationToken authentication =
                        new AppAuthenticationToken(userDetails.getUsername(),
                                userDetails.getPassword(),
                                userDetails.getUserType(),
                                isGoogleAuth,
                                userDetails.getAuthorities());

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }

            filterChain.doFilter(request, response);

        } catch (TokenExpiredException ex) {
            log.error("Could not set user authentication in security context ", ex);
            generateErrorResponse("Token Expired", ResponseStatusCode.TOKEN_EXPIRED, response);

        } catch (Exception ex) {
            log.error("Could not set user authentication in security context ", ex);
            generateErrorResponse(ex.getMessage(), ResponseStatusCode.UNAUTHORIZED, response);
        }

    }

    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    private void generateErrorResponse(String message, String responseCode, HttpServletResponse response) throws IOException {
        response.setStatus(HttpStatus.UNAUTHORIZED.value());

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setTimestamp(new Date());
        errorResponse.setResponseCode(responseCode);
        errorResponse.setError("Unauthorized");
        errorResponse.setMessage(message);

        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(response.getWriter(), errorResponse);
    }

}
