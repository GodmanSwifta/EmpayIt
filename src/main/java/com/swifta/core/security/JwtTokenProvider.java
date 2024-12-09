package com.swifta.core.security;

import com.swifta.core.errors.TokenExpiredException;
import com.swifta.core.service.UtilityService;
import io.jsonwebtoken.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Slf4j
@Component
public class JwtTokenProvider {

    public static final String GOOGLE = "google";
    public static final String SYSTEM = "system";
    @Value("${app.jwtSecret}")
    private String jwtSecret;
    @Value("${app.jwtExpirationInMs}")
    private long jwtExpirationInMs;
    @Value("${app.jwtRefreshTokenInMs}")
    private long jwtRefreshExpirationInMs;

    public AccessTokenDetails generateToken(AppUserDetails appUserDetails) {

        Date expiryDate = new Date(UtilityService.getCurrentTimeStamp().getTime() + jwtExpirationInMs);

        String accessToken = Jwts.builder()
                .setId(String.valueOf(appUserDetails.getUserId()))
                .setAudience(appUserDetails.getUserTypeString())
                .setIssuer(appUserDetails.isGoogleAuth() ? GOOGLE : SYSTEM)
                .setIssuedAt(new Date())
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS512, jwtSecret)
                .compact();

        return new AccessTokenDetails(accessToken, expiryDate.getTime());
    }

    public RefreshTokenDetails generateRefreshToken(AppUserDetails appUserDetails) {

        Date expiryDate = new Date(UtilityService.getCurrentTimeStamp().getTime() + jwtRefreshExpirationInMs);

        String refreshToken = Jwts.builder()
                .setId(String.valueOf(appUserDetails.getUserId()))
                .setAudience(appUserDetails.getUserTypeString())
                .setIssuer(appUserDetails.isGoogleAuth() ? GOOGLE : SYSTEM)
                .setIssuedAt(new Date())
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS512, jwtSecret)
                .compact();

        return new RefreshTokenDetails(refreshToken, expiryDate.getTime());
    }

    public String getUserIdFromJWT(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody();

        return claims.getId();
    }

    public String getUserTypeFromJWT(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody();

        return claims.getAudience();
    }

    public boolean getIssuerIsGoogleFromJWT(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody();

        return claims.getIssuer().equals(GOOGLE);
    }


    public boolean validateToken(String authToken) {
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(authToken);
            return true;
        } catch (SignatureException ex) {
            log.error("Invalid JWT signature");
            throw new TokenExpiredException("Invalid JWT signature");
        } catch (MalformedJwtException ex) {
            log.error("Invalid JWT token");
            throw new TokenExpiredException("Invalid JWT token");
        } catch (ExpiredJwtException ex) {
            log.error("Expired JWT token");
            throw new TokenExpiredException("Expired JWT token");
        } catch (UnsupportedJwtException ex) {
            log.error("Unsupported JWT token");
            throw new TokenExpiredException("Unsupported JWT token");
        } catch (IllegalArgumentException ex) {
            log.error("JWT claims string is empty.");
            throw new TokenExpiredException("JWT claims string is empty.");
        }

    }
}
