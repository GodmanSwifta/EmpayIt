package com.swifta.core.seeders;

import com.swifta.core.models.AdminUser;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.Permission;
import com.swifta.core.models.Role;
import com.swifta.core.repository.AuthUserRepository;
import com.swifta.core.repository.PermissionRepository;
import com.swifta.core.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class RootSeeder implements CommandLineRunner, Ordered {
    private final AuthUserRepository authUserRepository;

    private final RoleService roleService;
    private final AdminService adminUserService;
    private final PasswordEncoder passwordEncoder;
    private final PermissionRepository permissionRepository;
    private final AuthenticationService authenticationService;

    @Value("${root.email}")
    private String rootEmail;
    @Value("${root.mobile}")
    private String rootMobileNo;
    @Value("${root.firstname}")
    private String rootFirstName;
    @Value("${root.lastname}")
    private String rootLastName;


    @Override
    public void run(String... args) {
        //TODO: ENABLE
        AuthUser user = createRootAuthUser();
        createRootAdminUser(user);
    }

    private AuthUser createRootAuthUser() {
        boolean isEmpty = this.authenticationService.isUserEmpty();

        if (!isEmpty) {
            return authenticationService.findAuthUserByEmail(rootEmail);
        }

        AuthUser user = AuthUser.builder()
                .userId("001")
                .email(rootEmail)
                .lastName(rootLastName)
                .firstName(rootFirstName)
                .password(this.passwordEncoder.encode("test"))
                .phone(UtilityService.formatMobileToE164(rootMobileNo))
                .active(true)
                .deleted(false)
                .verified(true)
                .build();
        log.info("Root Auth User created");
        return authenticationService.save(user);
    }

    private void createRootAdminUser(AuthUser authUser) {
        boolean isEmpty = this.adminUserService.isUserEmpty();

        if (!isEmpty) {
            return;
        }
        AdminUser user = new AdminUser();
        user.setAdminId("001_admin_uid");
        user.setAuthUser(authUser);

        user.setActive(true);
        Role role = this.createSuperAdminRole(authUser);
        user.setRole(role);
        user = (AdminUser) this.adminUserService.save(user);
        authUser.setAdminUser(user);
        authUserRepository.save(authUser);
    }

    private Role createSuperAdminRole(AuthUser authUser) {

        List<Permission> permissions = this.permissionRepository.findAll();

        Role adminRole = this.roleService.findByName("super_admin");

        if (adminRole == null) {
            adminRole = new Role();
            adminRole.setRoleId("superAdminRoleId");
            adminRole.setName("super_admin");
            adminRole.setCreatedBy(authUser.getUserId());
            adminRole.setUpdatedBy(authUser.getUserId());
            adminRole.setPermissions(permissions);
            adminRole = this.roleService.save(adminRole);
            log.info("Super Admin role created");
        } else {
            adminRole.setPermissions(permissions);
            adminRole = this.roleService.save(adminRole);
        }
        return adminRole;
    }

    @Override
    public int getOrder() {
        return 2;
    }
}

