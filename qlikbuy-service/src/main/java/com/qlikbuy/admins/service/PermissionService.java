package com.qlikbuy.admins.service;

import com.qlikbuy.admins.dto.PermissionDTO;
import java.util.List;

public interface PermissionService {
    PermissionDTO createPermission(PermissionDTO permissionDTO);
    PermissionDTO getPermissionById(Long permissionId);
    PermissionDTO getPermissionByCode(String permissionCode);
    List<PermissionDTO> getAllPermissions();
    PermissionDTO updatePermission(Long permissionId, PermissionDTO permissionDTO);
    void deletePermission(Long permissionId);
    List<PermissionDTO> getPermissionsByRole(Long roleId);
}
