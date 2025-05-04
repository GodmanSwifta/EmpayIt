package com.swifta.core.service;

import com.swifta.core.dto.PermissionDto;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.Permission;
import com.swifta.core.repository.PermissionRepository;
import com.swifta.core.responses.PermissionResponse;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

@Service
public class PermissionService {

    private final PermissionRepository permissionRepository;
    private final ModelMapper modelMapper;

    public PermissionService(PermissionRepository permissionRepository, ModelMapper modelMapper) {
        this.permissionRepository = permissionRepository;
        this.modelMapper = modelMapper;
    }

    public Permission save(Permission permission) {
        return permissionRepository.save(permission);
    }

    public List<Permission> findAll() {
        return permissionRepository.findAll();
    }

    public List<PermissionResponse> findAllPermission() {

        List<Permission> permissions = permissionRepository.findAll();
        List<PermissionResponse> permissionResponses = new ArrayList<>();

        if (!permissions.isEmpty()) {
            Type listType = new TypeToken<List<PermissionResponse>>() {
            }.getType();
            permissionResponses = new ModelMapper().map(permissions, listType);
        }

        return permissionResponses;

    }

    public PermissionResponse createPermission(PermissionDto permissionDto) {
        Permission permission = modelMapper.map(permissionDto, Permission.class);
        permission.setPermissionId(IdConfig.generatePermissionId());
        permission = save(permission);
        return modelMapper.map(permission, PermissionResponse.class);
    }


    public Permission findByName(String name) {
        return this.permissionRepository.findByName(name);
    }
}
