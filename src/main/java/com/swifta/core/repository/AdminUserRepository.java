package com.swifta.core.repository;

import com.swifta.core.models.AdminUser;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.SharedUserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {

    Optional<AdminUser> findByAdminId(String id);

    Optional<AdminUser> findByAuthUser(AuthUser authUser);
}
