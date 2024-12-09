package com.swifta.core.models;

import com.swifta.core.enums.UserType;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public interface SharedUserDetails {
    String getEntityId();

    Role getRole();

    UserType getUserType();

    AuthUser getAuthUser();

    String getPassword();

    void setToken(String token);
    String getToken();

    void setTokenSentAt(LocalDateTime date);

    void setActive(boolean active);

    boolean isActive();

    void setLastLogin(Timestamp currentTimeStamp);
}
