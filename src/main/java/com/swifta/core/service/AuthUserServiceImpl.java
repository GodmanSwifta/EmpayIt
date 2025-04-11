package com.swifta.core.service;

import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.repository.AuthUserRepository;
import com.swifta.core.ro.AuthUserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class AuthUserServiceImpl implements AuthUserService{

    private final AuthUserRepository authUserRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public AuthUserDto save(AuthUserDto authUserDto) {
        AuthUser authUser = AuthUserDto.toAuthUser(authUserDto);
        authUser.setPassword(passwordEncoder.encode(authUser.getPassword()));
        System.out.println("last: " + authUser.getUserId());
        authUser = authUserRepository.save(authUser);
        System.out.println("pass");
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
        return authUser != null ? new AuthUserDto(authUser) : null;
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

    @Transactional
    @Override
    public AuthUserDto update(String authUserId, AuthUserDto authUserDto) {
        AuthUserDto authUserDtoExist = findByUserId(authUserId);

        authUserDtoExist.setFirstName(authUserDto.getFirstName()==null || authUserDto.getFirstName().isEmpty() ? authUserDtoExist.getFirstName() : authUserDto.getFirstName());
        authUserDtoExist.setLastName(authUserDto.getLastName()==null || authUserDto.getLastName().isEmpty() ? authUserDtoExist.getLastName() : authUserDto.getLastName());
        authUserDtoExist.setPhone(authUserDto.getPhone()==null || authUserDto.getPhone().isEmpty() ? authUserDtoExist.getPhone() : authUserDto.getPhone());
        authUserDtoExist.setEmail(authUserDto.getEmail()==null || authUserDto.getEmail().isEmpty() ? authUserDtoExist.getEmail() : authUserDto.getEmail());
        authUserDtoExist.setPassword(authUserDto.getPassword()==null || authUserDto.getPassword().isEmpty() ? authUserDtoExist.getPassword() : authUserDto.getPassword());

        return save(authUserDtoExist);

    }

    @Override
    public String generateUserId() {
        return IdConfig.generateAuthUserId();
    }

//    @Override
//    public SharedUserDetails createAuthUser(AuthUserRequest authUserRequest) {
//        AdminUser adminUser = null;
//        AdminUserDto adminUserDto = null;
//        AuthUserDto authUserDto = findByEmail(authUserRequest.getEmail());
//        if(authUserDto != null) {
//            adminUserDto = new AdminUserDto(authUserDto);
//        } else {
//            authUserDto = new AuthUserDto(authUserRequest);
//            authUserDto.setUserId(generateUserId());
//            authUserDto = authUserService.save(authUserDto);
//            adminUserDto = new AdminUserDto(authUserDto);
//        }
//        adminUser = AdminUserDto.toAdminUser(adminUserDto);
//        adminUser.setRole(roleService.findByRoleId(adminUserDto.getRoleId()));
//        SharedUserDetails sharedUserDetails = adminService.save(adminUser);
//        return sharedUserDetails;
//    }
}
