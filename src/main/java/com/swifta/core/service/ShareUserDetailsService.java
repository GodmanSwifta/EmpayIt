package com.swifta.core.service;

import com.swifta.core.models.AuthUser;
import com.swifta.core.models.SharedUserDetails;

public interface ShareUserDetailsService {
    SharedUserDetails findById(String id);

    <T extends SharedUserDetails> SharedUserDetails save(T user);

    <T extends SharedUserDetails> SharedUserDetails update(String userId, T user);

    SharedUserDetails findByAuthUser(AuthUser authUser);

    boolean isUserEmpty();
}
