package com.swifta.core.service;

import com.swifta.core.dto.AdminUserDto;
import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.repository.AdminUserRepository;
import com.swifta.core.request.AuthUserRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service("ADMIN")
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminUserRepository repository;
    private final AuthUserService authUserService;
    private final RoleService roleService;

    @Override
    public SharedUserDetails findById(String id) {
        return repository.findByAdminId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin", "id", id));
    }

    @Override
    public AdminUserDto findByAdminId(String id) {
        AdminUser adminUser = repository.findByAdminId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin", "id", id));
        return new AdminUserDto(adminUser);
    }

    @Override
    public <T extends SharedUserDetails> SharedUserDetails save(T user) {
        return repository.save((AdminUser) user);
    }

    @Override
    public <T extends SharedUserDetails> SharedUserDetails update(String userId, T user) {
        AdminUser adminUserExist = (AdminUser) findById(userId);
        AuthUserDto authUserDto = authUserService.update(adminUserExist.getAuthUser().getUserId(), new AuthUserDto(user.getAuthUser()));

        AuthUser authUser = AuthUserDto.toAuthUser(authUserDto);
        adminUserExist.setAuthUser(authUser);

        return adminUserExist;
    }

    @Override
    public AdminUserDto update(String userId, AdminUserDto adminUserDto) {
        AdminUser adminUserExist = (AdminUser) findById(userId);
        AuthUserDto authUserDto = authUserService.update(adminUserExist.getAuthUser().getUserId(), adminUserDto.getAuthUser());

        AuthUser authUser = AuthUserDto.toAuthUser(authUserDto);
        adminUserExist.setAuthUser(authUser);

        return new AdminUserDto(adminUserExist);
    }

    @Override
    public SharedUserDetails findByAuthUser(AuthUser authUser) {

        Optional<AdminUser> adminUserOp = repository.findByAuthUser(authUser);
        if(adminUserOp.isPresent()) {
            return adminUserOp.get();
        } else {
            throw new ResourceNotFoundException("Admin", "id", authUser.getId());
        }


//        return repository.findByAuthUser(authUser)
//                .orElseThrow(() -> new ResourceNotFoundException("Admin", "id", authUser.getId()));
    }

    @Override
    public boolean isUserEmpty() {
        return repository.count() == 0;
    }

    @Override
    public SharedUserDetails createAdminUser(AuthUserRequest authUserRequest) {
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
        adminUser.setRole(roleService.findByName(authUserRequest.getRole()));
        adminUser.setAdminId(generateAdminUserId());
        //TODO: After implementing Authentication
        //adminUser.setCreator(getLoggedInUser());
        SharedUserDetails sharedUserDetails = save(adminUser);
        return sharedUserDetails;
    }

    private String getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        if(authUserService.findByEmail(userEmail) == null)
            throw new ResourceNotFoundException("AuthUser", "id", "email");
        return userEmail;
    }

    @Override
    public String generateAdminUserId() {
        return IdConfig.generateAdminId();
    }
}
