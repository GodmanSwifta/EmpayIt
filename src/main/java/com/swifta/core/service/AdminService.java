package com.swifta.core.service;

import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.ro.AuthUserRequest;

public interface AdminService extends ShareUserDetailsService {
    AdminUserDto findByAdminId(String id);

    AdminUserDto update(String userId, AdminUserDto adminUserDto);

    SharedUserDetails createAdminUser(AuthUserRequest authUserRequest);

    String generateAdminUserId();
}
