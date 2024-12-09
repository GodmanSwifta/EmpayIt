package com.swifta.core.responses;

import com.swifta.core.models.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleResponse {
    private long id;
    private String name;

    private List<PermissionResponse> permissions;
    private String createdBy;
    private String updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public RoleResponse(Role role) {
        this.id = role.getId();
        this.name = role.getName();
        this.permissions = role.getPermissions().stream().map(PermissionResponse::new).collect(Collectors.toList());
        this.createdBy = role.getCreatedBy();
        this.updatedBy = role.getUpdatedBy();
        this.createdAt = role.getCreatedAt();
        this.updatedAt = role.getUpdatedAt();
    }
}
