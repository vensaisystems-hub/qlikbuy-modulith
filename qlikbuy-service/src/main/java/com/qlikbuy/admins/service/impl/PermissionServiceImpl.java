package com.qlikbuy.admins.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.qlikbuy.admins.dto.PermissionDTO;
import com.qlikbuy.admins.entity.Permission;
import com.qlikbuy.admins.exception.ResourceNotFoundException;
import com.qlikbuy.admins.repository.PermissionRepository;
import com.qlikbuy.admins.repository.RoleRepository;
import com.qlikbuy.admins.service.PermissionService;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private PermissionRepository permissionRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public PermissionDTO createPermission(PermissionDTO permissionDTO) {
        Permission permission = new Permission();
        permission.setPermissionName(permissionDTO.getPermissionName());
        permission.setDescription(permissionDTO.getDescription());
        permission.setPermissionCode(permissionDTO.getPermissionCode());
        permission.setIsActive(true);

        Permission savedPermission = permissionRepository.save(permission);
        return convertToDTO(savedPermission);
    }

    @Override
    public PermissionDTO getPermissionById(Long permissionId) {
        Permission permission = permissionRepository.findById(permissionId)
            .orElseThrow(() -> new ResourceNotFoundException("Permission not found with id: " + permissionId));  
        return convertToDTO(permission);
    }

    @Override
    public PermissionDTO getPermissionByCode(String permissionCode) {
        Permission permission = permissionRepository.findByPermissionCode(permissionCode)
            .orElseThrow(() -> new ResourceNotFoundException("Permission not found with code: " + permissionCode));
        return convertToDTO(permission);
    }

    @Override
    public List<PermissionDTO> getAllPermissions() {
        return permissionRepository.findAll()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public PermissionDTO updatePermission(Long permissionId, PermissionDTO permissionDTO) {
        Permission permission = permissionRepository.findById(permissionId)
            .orElseThrow(() -> new ResourceNotFoundException("Permission not found with id: " + permissionId));  

        if (permissionDTO.getPermissionName() != null) {
            permission.setPermissionName(permissionDTO.getPermissionName());
        }
        if (permissionDTO.getDescription() != null) {
            permission.setDescription(permissionDTO.getDescription());
        }
        if (permissionDTO.getIsActive() != null) {
            permission.setIsActive(permissionDTO.getIsActive());
        }

        permission.setUpdatedAt(System.currentTimeMillis());
        Permission updatedPermission = permissionRepository.save(permission);
        return convertToDTO(updatedPermission);
    }

    @Override
    public void deletePermission(Long permissionId) {
        Permission permission = permissionRepository.findById(permissionId)
            .orElseThrow(() -> new ResourceNotFoundException("Permission not found with id: " + permissionId));  
        permissionRepository.delete(permission);
    }

    @Override
    public List<PermissionDTO> getPermissionsByRole(Long roleId) {
        roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));

        return roleRepository.findById(roleId).get().getPermissions()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    private PermissionDTO convertToDTO(Permission permission) {
        PermissionDTO dto = new PermissionDTO();
        dto.setPermissionId(permission.getPermissionId());
        dto.setPermissionName(permission.getPermissionName());
        dto.setDescription(permission.getDescription());
        dto.setPermissionCode(permission.getPermissionCode());
        dto.setIsActive(permission.getIsActive());
        return dto;
    }
}
