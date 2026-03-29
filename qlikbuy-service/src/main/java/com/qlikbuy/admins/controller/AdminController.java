package com.qlikbuy.admins.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.admins.dto.AdminDTO;
import com.qlikbuy.admins.service.AdminService;
import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping
    public ResponseEntity<ApiResponse<AdminDTO>> createAdmin(@RequestBody AdminDTO adminDTO) {
        AdminDTO createdAdmin = adminService.createAdmin(adminDTO, "defaultPassword123");
        ApiResponse<AdminDTO> response = new ApiResponse<>(
            true,
            "Admin created successfully",
            createdAdmin
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AdminDTO>>> getAllAdmins() {
        List<AdminDTO> admins = adminService.getAllAdmins();
        ApiResponse<List<AdminDTO>> response = new ApiResponse<>(
            true,
            "Admins retrieved successfully",
            admins
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AdminDTO>> getAdminById(@PathVariable Long id) {
        AdminDTO admin = adminService.getAdminById(id);
        ApiResponse<AdminDTO> response = new ApiResponse<>(
            true,
            "Admin retrieved successfully",
            admin
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<AdminDTO>> getAdminByEmail(@PathVariable String email) {
        AdminDTO admin = adminService.getAdminByEmail(email);
        ApiResponse<AdminDTO> response = new ApiResponse<>(
            true,
            "Admin retrieved successfully",
            admin
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/role/{roleId}")
    public ResponseEntity<ApiResponse<List<AdminDTO>>> getAdminsByRole(@PathVariable Long roleId) {
        List<AdminDTO> admins = adminService.getAdminsByRole(roleId);
        ApiResponse<List<AdminDTO>> response = new ApiResponse<>(
            true,
            "Admins by role retrieved successfully",
            admins
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AdminDTO>> updateAdmin(
            @PathVariable Long id,
            @RequestBody AdminDTO adminDTO) {
        AdminDTO updatedAdmin = adminService.updateAdmin(id, adminDTO);
        ApiResponse<AdminDTO> response = new ApiResponse<>(
            true,
            "Admin updated successfully",
            updatedAdmin
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<String>> activateAdmin(@PathVariable Long id) {
        adminService.activateAdmin(id);
        ApiResponse<String> response = new ApiResponse<>(
            true,
            "Admin activated successfully",
            null
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<String>> deactivateAdmin(@PathVariable Long id) {
        adminService.deactivateAdmin(id);
        ApiResponse<String> response = new ApiResponse<>(
            true,
            "Admin deactivated successfully",
            null
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteAdmin(@PathVariable Long id) {
        adminService.deleteAdmin(id);
        ApiResponse<String> response = new ApiResponse<>(
            true,
            "Admin deleted successfully",
            null
        );
        return ResponseEntity.ok(response);
    }
}
