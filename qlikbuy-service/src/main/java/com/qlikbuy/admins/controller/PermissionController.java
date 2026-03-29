package com.qlikbuy.admins.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.admins.dto.PermissionDTO;
import com.qlikbuy.admins.service.PermissionService;
import java.util.List;

@RestController
@RequestMapping("/api/permissions")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    @PostMapping
    public ResponseEntity<ApiResponse<PermissionDTO>> createPermission(@RequestBody PermissionDTO permissionDTO) {
        PermissionDTO createdPermission = permissionService.createPermission(permissionDTO);
        ApiResponse<PermissionDTO> response = new ApiResponse<>(
            true,
            "Permission created successfully",
            createdPermission
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PermissionDTO>>> getAllPermissions() {
        List<PermissionDTO> permissions = permissionService.getAllPermissions();
        ApiResponse<List<PermissionDTO>> response = new ApiResponse<>(
            true,
            "Permissions retrieved successfully",
            permissions
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PermissionDTO>> getPermissionById(@PathVariable Long id) {
        PermissionDTO permission = permissionService.getPermissionById(id);
        ApiResponse<PermissionDTO> response = new ApiResponse<>(
            true,
            "Permission retrieved successfully",
            permission
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<PermissionDTO>> getPermissionByCode(@PathVariable String code) {
        PermissionDTO permission = permissionService.getPermissionByCode(code);
        ApiResponse<PermissionDTO> response = new ApiResponse<>(
            true,
            "Permission retrieved successfully",
            permission
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/role/{roleId}")
    public ResponseEntity<ApiResponse<List<PermissionDTO>>> getPermissionsByRole(@PathVariable Long roleId) {    
        List<PermissionDTO> permissions = permissionService.getPermissionsByRole(roleId);
        ApiResponse<List<PermissionDTO>> response = new ApiResponse<>(
            true,
            "Permissions by role retrieved successfully",
            permissions
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PermissionDTO>> updatePermission(
            @PathVariable Long id,
            @RequestBody PermissionDTO permissionDTO) {
        PermissionDTO updatedPermission = permissionService.updatePermission(id, permissionDTO);
        ApiResponse<PermissionDTO> response = new ApiResponse<>(
            true,
            "Permission updated successfully",
            updatedPermission
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deletePermission(@PathVariable Long id) {
        permissionService.deletePermission(id);
        ApiResponse<String> response = new ApiResponse<>(
            true,
            "Permission deleted successfully",
            null
        );
        return ResponseEntity.ok(response);
    }
}
