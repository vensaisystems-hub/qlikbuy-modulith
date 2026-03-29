package com.qlikbuy.admins.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.qlikbuy.admins.dto.RoleDTO;
import com.qlikbuy.admins.entity.Module;
import com.qlikbuy.admins.entity.Permission;
import com.qlikbuy.admins.entity.Role;
import com.qlikbuy.admins.exception.ResourceNotFoundException;
import com.qlikbuy.admins.repository.ModuleRepository;
import com.qlikbuy.admins.repository.PermissionRepository;
import com.qlikbuy.admins.repository.RoleRepository;
import com.qlikbuy.admins.service.RoleService;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PermissionRepository permissionRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Override
    public RoleDTO createRole(RoleDTO roleDTO) {
        Role role = new Role();
        role.setRoleName(roleDTO.getRoleName());
        role.setDescription(roleDTO.getDescription());
        role.setIsActive(true);

        Role savedRole = roleRepository.save(role);
        return convertToDTO(savedRole);
    }

    @Override
    public RoleDTO getRoleById(Long roleId) {
        Role role = roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));
        return convertToDTO(role);
    }

    @Override
    public RoleDTO getRoleByName(String roleName) {
        Role role = roleRepository.findByRoleName(roleName)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with name: " + roleName));
        return convertToDTO(role);
    }

    @Override
    public List<RoleDTO> getAllRoles() {
        return roleRepository.findAll()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public RoleDTO updateRole(Long roleId, RoleDTO roleDTO) {
        Role role = roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));

        if (roleDTO.getRoleName() != null) {
            role.setRoleName(roleDTO.getRoleName());
        }
        if (roleDTO.getDescription() != null) {
            role.setDescription(roleDTO.getDescription());
        }
        if (roleDTO.getIsActive() != null) {
            role.setIsActive(roleDTO.getIsActive());
        }

        role.setUpdatedAt(System.currentTimeMillis());
        Role updatedRole = roleRepository.save(role);
        return convertToDTO(updatedRole);
    }

    @Override
    public void deleteRole(Long roleId) {
        Role role = roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));
        roleRepository.delete(role);
    }

    @Override
    public void assignPermissionsToRole(Long roleId, List<Long> permissionIds) {
        Role role = roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));

        Set<Permission> permissions = permissionIds.stream()
            .map(id -> permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found with id: " + id)))        
            .collect(Collectors.toSet());
        
        role.setPermissions(permissions);
        role.setUpdatedAt(System.currentTimeMillis());
        roleRepository.save(role);
    }

    @Override
    public void assignModulesToRole(Long roleId, List<Long> moduleIds) {
        Role role = roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));

        Set<Module> modules = moduleIds.stream()
            .map(id -> moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + id)))
            .collect(Collectors.toSet());

        role.setModules(modules);
        role.setUpdatedAt(System.currentTimeMillis());
        roleRepository.save(role);
    }

    @Override
    public RoleDTO getRoleWithPermissionsAndModules(Long roleId) {
        Role role = roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));
        return convertToDTOWithDetails(role);
    }

    private RoleDTO convertToDTO(Role role) {
        RoleDTO dto = new RoleDTO();
        dto.setRoleId(role.getRoleId());
        dto.setRoleName(role.getRoleName());
        dto.setDescription(role.getDescription());
        dto.setIsActive(role.getIsActive());
        return dto;
    }

    private RoleDTO convertToDTOWithDetails(Role role) {
        RoleDTO dto = convertToDTO(role);
        dto.setPermissionIds(role.getPermissions().stream()
            .map(Permission::getPermissionId)
            .collect(Collectors.toSet()));
        dto.setModuleIds(role.getModules().stream()
            .map(Module::getModuleId)
            .collect(Collectors.toSet()));
        return dto;
    }
}
