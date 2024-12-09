package com.swifta.core.repository;

import com.swifta.core.models.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    Permission findByName(String name);

    List<Permission> findPermissionsByNameContains(String names);
}
