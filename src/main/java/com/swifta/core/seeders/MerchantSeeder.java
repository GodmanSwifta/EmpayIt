package com.swifta.core.seeders;

import com.swifta.core.dto.MerchantDto;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.Permission;
import com.swifta.core.models.Role;
import com.swifta.core.repository.*;
import com.swifta.core.ro.AuthUserRequest;
import com.swifta.core.ro.MerchantRequest;
import com.swifta.core.service.AuthenticationService;
import com.swifta.core.service.MerchantService;
import com.swifta.core.service.MerchantUserService;
import com.swifta.core.service.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

import static com.swifta.core.seeders.PermissionSeeder.EventManagement;
import static com.swifta.core.seeders.PermissionSeeder.TicketManagement;

@Slf4j
@Component
@RequiredArgsConstructor
public class MerchantSeeder implements CommandLineRunner, Ordered {

    private final RoleService roleService;
    private final MerchantService merchantService;
    private final MerchantRepository merchantRepository;
    private final MerchantUserService merchantUserService;
    private final AuthenticationService authenticationService;
    private final PermissionGroupRepository permissionGroupRepository;
    private final MerchantUserRepository merchantUserRepository;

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
        String merchantId = createRootMerchant();
        createRootMerchantUser(merchantId);
    }

    private String createRootMerchant() {
        String merchantId = "rootmerchantId001";
        boolean isEmpty = this.merchantRepository.count() == 0;

        if (!isEmpty) {
            return merchantRepository.findByMerchantId(merchantId)
                    .orElseThrow(() -> new RuntimeException("Merchant not found"))
                    .getMerchantId();
        }

//        MerchantDto merchantDto = merchantService.createMerchant(MerchantDto.builder()
//                .merchantId(merchantId)
//                .name("Root Merchant Enterprises")
//                .email(rootEmail)
//                .active(true)
//                .build());
//
//        return merchantDto.getMerchantId();

        MerchantRequest merchantRequest = new MerchantRequest();
        merchantRequest.setEmail(rootEmail);
        merchantRequest.setName("Root Merchant Enterprises");
        merchantRequest.setActive(true);
        merchantRequest.setMerchantId(merchantId);
//        merchantRequest.setType();
//        merchantRequest.setPhone();
//        merchantRequest.setRole();
        return merchantService.createMerchant(merchantRequest).getMerchantId();
    }

    private void createRootMerchantUser(String merchantId) {
        boolean isEmpty = this.merchantUserService.isUserEmpty();

        if (!isEmpty) {
            return;
        }
        String merchantUserId = "merchantUserId001";
        AuthUserRequest authUserRequest = new AuthUserRequest();
        authUserRequest.setPhone(rootMobileNo);
        authUserRequest.setPassword("test");
        authUserRequest.setLastName("Merchant");
        authUserRequest.setFirstName("Root");
        authUserRequest.setEmail(rootEmail);
        authUserRequest.setMerchantId(merchantId);
        authUserRequest.setRole(createMerchantUserRole().getRoleId());
        var user = merchantUserService.createMerchantUser(authUserRequest);

        var merchantUser = merchantUserRepository.findByUserId(user.getEntityId())
                .orElseThrow(() -> new RuntimeException("Merchant not found"));
        merchantUser.setUserId(merchantUserId);
        merchantUserRepository.save(merchantUser);

    }

    private Role createMerchantUserRole() {

        AuthUser authUser = authenticationService.findAuthUserByEmail(rootEmail);
        List<Permission> permissions = permissionGroupRepository.findByNameIn(List.of(EventManagement, TicketManagement))
                .stream()
                .flatMap(permissionGroup -> permissionGroup.getPermissions().stream())
                .collect(Collectors.toList());

        Role role = this.roleService.findByName("merchant_user");

        if (role == null) {
            role = new Role();
            role.setRoleId("rootMerchantUserRoleId");
            role.setName("merchant_user");
            role.setCreatedBy(authUser.getUserId());
            role.setUpdatedBy(authUser.getUserId());
            role.setPermissions(permissions);
            role = this.roleService.save(role);
            log.info("Merchant User role created");
        } else {
            permissions.removeAll(role.getPermissions());
            role.setPermissions(permissions);
            role = this.roleService.save(role);
        }
        return role;
    }

    @Override
    public int getOrder() {
        return 3;
    }
}

