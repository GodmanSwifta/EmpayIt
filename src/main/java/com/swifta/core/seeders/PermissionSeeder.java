package com.swifta.core.seeders;

import com.swifta.core.models.Permission;
import com.swifta.core.models.PermissionGroup;
import com.swifta.core.service.PermissionGroupService;
import com.swifta.core.service.PermissionService;
import com.swifta.core.service.UtilityService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

//The class is used only for new permission groups
@Component
public class PermissionSeeder implements CommandLineRunner, Ordered {

    public static final String UserManagement = "USER_MANAGEMENT";
    public static final String RoleManagement = "ROLE_MANAGEMENT";
    public static final String EventManagement = "EVENT_MANAGEMENT";
    public static final String TicketManagement = "TICKET_MANAGEMENT";
    public static final String MerchantManagement = "MERCHANT_MANAGEMENT";
    public static final String AgentManagement = "AGENT_MANAGEMENT";
    private final PermissionGroupService permissionGroupService;
    private final PermissionService permissionService;

    public PermissionSeeder(PermissionGroupService permissionGroupService,
                            PermissionService permissionService) {
        this.permissionGroupService = permissionGroupService;
        this.permissionService = permissionService;
    }

    @Override
    public void run(String... strings) {
        createUserManagementPermGroup();
        createRolePermGroup();
        createEventManagementPermGroup();
        createTicketManagementPermGroup();
        createMerchantManagementPermGroup();
        createAgentManagementPermGroup();
    }

    private void createUserManagementPermGroup() {
        PermissionGroup finalPermissionGroup = createPermGroup(UserManagement);
        persistPermissions(getUserManagementPermissions(), finalPermissionGroup);
    }

    private void createRolePermGroup() {
        PermissionGroup finalPermissionGroup = createPermGroup(RoleManagement);
        persistPermissions(getRolePermissions(), finalPermissionGroup);
    }

    private void createEventManagementPermGroup() {
        PermissionGroup finalPermissionGroup = createPermGroup(EventManagement);
        persistPermissions(getEventManagementPermissions(), finalPermissionGroup);
    }

    private void createTicketManagementPermGroup() {
        PermissionGroup finalPermissionGroup = createPermGroup(TicketManagement);
        persistPermissions(getTicketManagementPermissions(), finalPermissionGroup);
    }

    private void createMerchantManagementPermGroup() {
        PermissionGroup finalPermissionGroup = createPermGroup(MerchantManagement);
        persistPermissions(getMerchantManagementPermissions(), finalPermissionGroup);
    }

    private void createAgentManagementPermGroup() {
        PermissionGroup finalPermissionGroup = createPermGroup(AgentManagement);
        persistPermissions(getAgentManagementPermissions(), finalPermissionGroup);
    }

    private PermissionGroup createPermGroup(String group) {
        PermissionGroup permissionGroup = this.permissionGroupService.findByName(group);

        if (permissionGroup == null) {
            permissionGroup = new PermissionGroup();
            permissionGroup.setName(group);
            permissionGroup.setCreatedDate(UtilityService.getCurrentTimeStamp());
            permissionGroup = this.permissionGroupService.save(permissionGroup);
        }

        return permissionGroup;
    }

    private void persistPermissions(List<String> permissions, PermissionGroup finalPermissionGroup) {
        permissions.forEach(p -> {
            Permission permission = this.permissionService.findByName(p);
            if (permission == null) {
                permission = new Permission();
                permission.setName(p);
                permission.setPermissionGroup(finalPermissionGroup);
                this.permissionService.save(permission);
            } else if (permission.getPermissionGroup() == null) {
                permission.setPermissionGroup(finalPermissionGroup);
                this.permissionService.save(permission);
            }
        });
    }

    private List<String> getUserManagementPermissions() {
        List<String> permissions = new ArrayList<>();
        permissions.add("user.create");
        permissions.add("user.view");
        permissions.add("user.edit");
        permissions.add("user.delete");
        permissions.add("user.block");
        permissions.add("user.unblock");

        return permissions;
    }

    private List<String> getRolePermissions() {
        List<String> permissions = new ArrayList<>();
        permissions.add("role.create");
        permissions.add("role.view");
        permissions.add("role.edit");
        permissions.add("role.delete");
        return permissions;
    }

    private List<String> getEventManagementPermissions() {

        List<String> permissions = new ArrayList<>();
        permissions.add("event.create");
        permissions.add("event.edit");
        permissions.add("event.view");
        permissions.add("event.delete");
        permissions.add("event.settings");
        permissions.add("event.analytics");
        return permissions;
    }

    private List<String> getTicketManagementPermissions() {
        List<String> permissions = new ArrayList<>();
        permissions.add("ticket.create");
        permissions.add("ticket.edit");
        permissions.add("ticket.view");
        permissions.add("ticket.delete");
        permissions.add("ticket.refund");
        permissions.add("ticket.validate");
        return permissions;
    }

    private List<String> getMerchantManagementPermissions() {
        List<String> permissions = new ArrayList<>();
        permissions.add("merchant.create");
        permissions.add("merchant.edit");
        permissions.add("merchant.view");
        permissions.add("merchant.delete");
        return permissions;
    }

    private List<String> getAgentManagementPermissions() {
        List<String> permissions = new ArrayList<>();
        permissions.add("agent.create");
        permissions.add("agent.edit");
        permissions.add("agent.view");
        permissions.add("agent.delete");
        return permissions;
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
