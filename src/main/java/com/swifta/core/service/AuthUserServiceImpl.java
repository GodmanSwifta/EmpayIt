package com.swifta.core.service;

import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.repository.AuthUserRepository;
import com.swifta.core.repository.AuthUserRepository;
import com.swifta.core.ro.AuthUserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class AuthUserServiceImpl implements AuthUserService{

    private final AuthUserRepository authUserRepository;
    private static AdminService adminService;
    private static RoleService roleService;
    private static AuthUserService authUserService;
    @Override
    public AuthUserDto save(AuthUserDto authUserDto) {
        AuthUser authUser = authUserRepository.save(AuthUserDto.toAuthUser(authUserDto));
        return new AuthUserDto(authUser);
    }

    @Override
    public AuthUserDto findById(long id) {
        AuthUser authUser = authUserRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("AuthUser", "id", id));
        return new AuthUserDto(authUser);
    }

    @Override
    public AuthUserDto findByEmail(String email) {
//        AuthUser authUser = authUserRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("AuthUser", "id", email));
        AuthUser authUser = authUserRepository.findByEmail(email).orElse(null);
        return new AuthUserDto(authUser);
    }

    @Override
    public List<AuthUserDto> findAll() {
        List<AuthUser> authUserList = authUserRepository.findAll();
        List<AuthUserDto> authUserDtoList = new ArrayList<>();
        authUserList.stream().forEach(x -> {
            authUserDtoList.add(new AuthUserDto(x));
        });
        return authUserDtoList;
    }

    @Override
    public AuthUserDto findByUserId(String authUserId) {
        AuthUser authUser = authUserRepository.findByUserId(authUserId).orElseThrow(() -> new ResourceNotFoundException("AuthUser", "authUserId", authUserId));
        return new AuthUserDto(authUser);
    }

    @Override
    public AuthUserDto update(String authUserId, AuthUserDto authUserDto) {
        AuthUserDto authUserDtoExist = findByUserId(authUserId);
        authUserDto.setId(authUserDtoExist.getId());
        return save(authUserDto);

    }

    @Override
    public String generateUserId() {
        return IdConfig.generateAuthUserId();
    }

    @Override
    public SharedUserDetails createAurthUser(AuthUserRequest authUserRequest) {
        AdminUser adminUser = null;
        AdminUserDto adminUserDto = null;
        AuthUserDto authUserDto = authUserService.findByEmail(authUserRequest.getEmail());
        if(authUserDto != null) {
            adminUserDto = new AdminUserDto(authUserDto);
        } else {
            authUserDto = new AuthUserDto(authUserRequest);
            authUserDto.setUserId(authUserService.generateUserId());
            authUserDto = authUserService.save(authUserDto);
            adminUserDto = new AdminUserDto(authUserDto);
        }
        adminUser = AdminUserDto.toAdminUser(adminUserDto);
        adminUser.setRole(roleService.findByName(adminUserDto.getRoleName()));
        SharedUserDetails sharedUserDetails = adminService.save(adminUser);
        return sharedUserDetails;
    }
}
