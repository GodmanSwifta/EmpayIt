package com.swifta.core.service;

import com.swifta.core.models.PermissionGroup;
import com.swifta.core.repository.PermissionGroupRepository;
import org.springframework.stereotype.Service;

@Service
public class PermissionGroupService {

    private final PermissionGroupRepository permissionGroupRepository;

    public PermissionGroupService(PermissionGroupRepository permissionGroupRepository) {
        this.permissionGroupRepository = permissionGroupRepository;
    }

    public PermissionGroup save(PermissionGroup permissionGroup) {

        return this.permissionGroupRepository.save(permissionGroup);
    }

    public PermissionGroup findByName(String name) {
        return this.permissionGroupRepository.findByName(name);
    }

}
