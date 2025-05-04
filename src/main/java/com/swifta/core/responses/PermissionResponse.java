package com.swifta.core.responses;

import com.swifta.core.models.Permission;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PermissionResponse {
    private Long id;
    private String permissionId;
    private String name;

    public PermissionResponse(Permission p) {
        this.id = p.getId();
        this.permissionId = p.getPermissionId();
        this.name = p.getName();
    }
}
