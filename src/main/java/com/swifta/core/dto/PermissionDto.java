package com.swifta.core.dto;

import lombok.Data;

@Data
public class PermissionDto {
    private String name;

    public String getName() {
        return name.replace(" ", "_").trim().toUpperCase();
    }
}
