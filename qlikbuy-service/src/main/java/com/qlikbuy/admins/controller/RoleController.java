package com.qlikbuy.admins.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.admins.dto.RoleDTO;
import com.qlikbuy.admins.service.RoleService;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PostMapping
    public ResponseEntity<ApiResponse<RoleDTO>> createRole(@RequestBody RoleDTO roleDTO) {
        RoleDTO createdRole = roleService.createRole(roleDTO);
        ApiResponse<RoleDTO> response = new ApiResponse<>(
            true,
            "Role created successfully",
            createdRole
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleDTO>>> getAllRoles() {
        List<RoleDTO> roles = roleService.getAllRoles();
        ApiResponse<List<RoleDTO>> response = new ApiResponse<>(
            true,
            "Roles retrieved successfully",
            roles
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleDTO>> getRoleById(@PathVariable Long id) {
        RoleDTO role = roleService.getRoleById(id);
        ApiResponse<RoleDTO> response = new ApiResponse<>(
            true,
            "Role retrieved successfully",
            role
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<ApiResponse<RoleDTO>> getRoleWithDetails(@PathVariable Long id) {
        RoleDTO role = roleService.getRoleWithPermissionsAndModules(id);
        ApiResponse<RoleDTO> response = new ApiResponse<>(
            true,
            "Role with details retrieved successfully",
            role
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<RoleDTO>> getRoleByName(@PathVariable String name) {
        RoleDTO role = roleService.getRoleByName(name);
        ApiResponse<RoleDTO> response = new ApiResponse<>(
            true,
            "Role retrieved successfully",
            role
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleDTO>> updateRole(
            @PathVariable Long id,
            @RequestBody RoleDTO roleDTO) {
        RoleDTO updatedRole = roleService.updateRole(id, roleDTO);
        ApiResponse<RoleDTO> response = new ApiResponse<>(
            true,
            "Role updated successfully",
            updatedRole
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/permissions")
    public ResponseEntity<ApiResponse<String>> assignPermissions(
            @PathVariable Long id,
            @RequestBody List<Long> permissionIds) {
        roleService.assignPermissionsToRole(id, permissionIds);
        ApiResponse<String> response = new ApiResponse<>(
            true,
            "Permissions assigned successfully",
            null
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/modules")
    public ResponseEntity<ApiResponse<String>> assignModules(
            @PathVariable Long id,
            @RequestBody List<Long> moduleIds) {
        roleService.assignModulesToRole(id, moduleIds);
        ApiResponse<String> response = new ApiResponse<>(
            true,
            "Modules assigned successfully",
            null
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        ApiResponse<String> response = new ApiResponse<>(
            true,
            "Role deleted successfully",
            null
        );
        return ResponseEntity.ok(response);
    }
}
