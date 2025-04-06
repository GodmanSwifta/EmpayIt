package com.swifta.core.service;

import com.swifta.core.dto.RoleDto;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.Permission;
import com.swifta.core.models.Role;
import com.swifta.core.repository.PermissionRepository;
import com.swifta.core.repository.RoleRepository;
import com.swifta.core.responses.PermissionResponse;
import com.swifta.core.responses.RoleResponse;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UtilityService utilityService;
    private final ModelMapper modelMapper;

    public RoleService(RoleRepository roleRepository, PermissionRepository permissionRepository, UtilityService utilityService, ModelMapper modelMapper) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.utilityService = utilityService;
        this.modelMapper = modelMapper;
    }

    public Role save(Role role) {
        return this.roleRepository.save(role);
    }

    public Role findByName(String name) {
        return roleRepository.findByName(name);
    }

    public Role findByRoleId(String roleId) {
        return roleRepository.findByRoleId(roleId);
    }

    public Object findAll(int page, int pageSize) {


        if (pageSize == 0) {
            List<Role> roles = roleRepository.findAll();
            List<RoleResponse> roleResponses = new ArrayList<>();

            if (!roles.isEmpty()) {
                Type listType = new TypeToken<List<RoleResponse>>() {
                }.getType();
                roleResponses = new ModelMapper().map(roles, listType);
            }

            return roleResponses;
        } else {
            Pageable pageable = PageRequest.of(page - 1, pageSize, Sort.by(Sort.Direction.DESC, "id"));

            Page<Role> rolePage = this.roleRepository.findAll(pageable);

            long totalRecords = rolePage.getTotalElements();
            long totalPages = rolePage.getTotalPages();
            boolean isLast = rolePage.isLast();
            boolean isFirst = rolePage.isFirst();
            List<RoleResponse> roles = rolePage.getContent().stream().map(RoleResponse::new).collect(Collectors.toList());

            /*Map responseBody = UtilityService.getPaginatedResponse(rolePage, page, pageSize, roles);
            responseBody.put("totalRecords",totalRecords);
            responseBody.put("totalPages",totalPages);
            responseBody.put("page",page);
            responseBody.put("pageSize",pageSize);
            responseBody.put("isLast",isLast);
            responseBody.put("isFirst",isFirst);
            responseBody.put("content", roles);*/

            return UtilityService.getPaginatedResponse(rolePage, page, pageSize, roles);
        }
    }

    public RoleResponse findRole(Long id) {
        Role role = this.roleRepository.findById(id).orElse(null);
        if (role == null) {
            throw new BadRequestException("Role with id: " + id + " does not exist");
        }
        return modelMapper.map(role, RoleResponse.class);
    }

    public RoleResponse createRole(RoleDto roleDto) {

        if (!StringUtils.hasText(roleDto.getName())) throw new BadRequestException("Role name is required");
        if (roleDto.getPermissions() == null || roleDto.getPermissions().size() == 0) {
            throw new BadRequestException("At least one permission is required to create a role");
        }
        Role role = this.roleRepository.findByName(roleDto.getName());
        if (role != null) {
            throw new BadRequestException("Role name already exist");
        }

        AuthUser user = utilityService.getLoggedInUser();

        List<Permission> permissions = roleDto.getPermissions().stream().map(pId -> {
            Permission permission = permissionRepository.findById(pId).orElse(null);
            if (permission == null) {
                throw new BadRequestException("Permission with id: " + pId + " doesn't exist");
            }
            return permission;
        }).collect(Collectors.toList());


        role = new Role();
        role.setRoleId(IdConfig.generateRoleId());
        role.setName(roleDto.getName());
        role.setPermissions(permissions);
        role.setCreatedBy(user.getUserId());
        role.setUpdatedBy(user.getUserId());

        role = roleRepository.save(role);

        return modelMapper.map(role, RoleResponse.class);
    }

    public RoleResponse updateRole(RoleDto roleDto, Long id) {

        Role role = this.roleRepository.findById(id).orElse(null);
        if (role == null) {
            throw new BadRequestException("Role does not exist");
        }

        if (!StringUtils.hasText(roleDto.getName())) throw new BadRequestException("Role name is required");
        if (roleDto.getPermissions() == null || roleDto.getPermissions().size() == 0) {
            throw new BadRequestException("At least one permission is required to create a role");
        }

        AuthUser user = utilityService.getLoggedInUser();

        List<Permission> permissions = roleDto.getPermissions().stream().map(pId -> {
            Permission permission = permissionRepository.findById(pId).orElse(null);
            if (permission == null) {
                throw new BadRequestException("Permission with id: " + pId + " doesn't exist");
            }
            return permission;
        }).collect(Collectors.toList());


        if (!role.getName().equalsIgnoreCase(roleDto.getName())) {
            if (this.roleRepository.findByName(roleDto.getName()) != null) {
                throw new BadRequestException("Role name already exist");
            }
        }

//        role = new Role();
        role.setName(roleDto.getName());
        role.setPermissions(permissions);
        role.setUpdatedBy(user.getUserId());

        save(role);

        RoleResponse roleResponse = new RoleResponse();

        roleResponse.setName(role.getName());

        List<Permission> permissionList = role.getPermissions();
        List<PermissionResponse> permissionResponse = new ArrayList<>();

        for (Permission p : permissionList) {
            PermissionResponse response = new PermissionResponse();
            response.setId(p.getId());
            response.setName(p.getName());
            permissionResponse.add(response);
        }

        roleResponse.setPermissions(permissionResponse);
        roleResponse.setCreatedBy(role.getCreatedBy());
        roleResponse.setCreatedAt(role.getCreatedAt());
        roleResponse.setUpdatedBy(role.getUpdatedBy());
        roleResponse.setUpdatedAt(role.getUpdatedAt());

        return roleResponse;
    }

    public void deleteRole(long id) {
        Role role = this.roleRepository.findById(id).orElse(null);
        if (role == null) throw new BadRequestException("Role with Id: " + id + " not found");
        if (role.getName().equalsIgnoreCase("super admin"))
            throw new BadRequestException("You cannot delete this role");
        this.roleRepository.delete(role);
    }
}
