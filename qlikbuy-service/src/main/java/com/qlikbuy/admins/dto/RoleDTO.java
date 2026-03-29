package com.qlikbuy.admins.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleDTO {
    private Long roleId;
    private String roleName;
    private String description;
    private Boolean isActive;
    private Set<Long> permissionIds;
    private Set<Long> moduleIds;
}
