package com.swifta.core.service;

import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.ro.AuthUserRequest;

public interface AdminService extends ShareUserDetailsService {
    SharedUserDetails createAdminUser(AuthUserRequest authUserRequest);

    String generateAdminUserId();
}
