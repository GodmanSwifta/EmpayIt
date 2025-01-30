package com.swifta.core.service;

import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.repository.AdminUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service("ADMIN")
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminUserRepository repository;

    @Override
    public SharedUserDetails findById(String id) {
        return repository.findByAdminId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin", "id", id));
    }

    @Override
    public <T extends SharedUserDetails> SharedUserDetails save(T user) {
        return repository.save((AdminUser) user);
    }

    @Override
    public <T extends SharedUserDetails> SharedUserDetails update(String userId, T user) {
        return null;
    }

    @Override
    public SharedUserDetails findByAuthUser(AuthUser authUser) {
        return Optional.ofNullable(authUser.getAdminUser())
                .orElseThrow(() -> new ResourceNotFoundException("Admin", "id", authUser.getId()));
    }

    @Override
    public boolean isUserEmpty() {
        return repository.count() == 0;
    }
}
