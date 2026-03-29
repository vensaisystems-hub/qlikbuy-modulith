package com.qlikbuy.admins.service;

import com.qlikbuy.admins.dto.RoleDTO;
import java.util.List;

public interface RoleService {
    RoleDTO createRole(RoleDTO roleDTO);
    RoleDTO getRoleById(Long roleId);
    RoleDTO getRoleByName(String roleName);
    List<RoleDTO> getAllRoles();
    RoleDTO updateRole(Long roleId, RoleDTO roleDTO);
    void deleteRole(Long roleId);
    void assignPermissionsToRole(Long roleId, List<Long> permissionIds);
    void assignModulesToRole(Long roleId, List<Long> moduleIds);
    RoleDTO getRoleWithPermissionsAndModules(Long roleId);
}
