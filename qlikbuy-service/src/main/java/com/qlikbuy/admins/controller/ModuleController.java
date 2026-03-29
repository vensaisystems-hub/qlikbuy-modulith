package com.qlikbuy.admins.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.admins.dto.ModuleDTO;
import com.qlikbuy.admins.service.ModuleService;
import java.util.List;

@RestController
@RequestMapping("/api/modules")
public class ModuleController {

    @Autowired
    private ModuleService moduleService;

    @PostMapping
    public ResponseEntity<ApiResponse<ModuleDTO>> createModule(@RequestBody ModuleDTO moduleDTO) {
        ModuleDTO createdModule = moduleService.createModule(moduleDTO);
        ApiResponse<ModuleDTO> response = new ApiResponse<>(
            true,
            "Module created successfully",
            createdModule
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ModuleDTO>>> getAllModules() {
        List<ModuleDTO> modules = moduleService.getAllModules();
        ApiResponse<List<ModuleDTO>> response = new ApiResponse<>(
            true,
            "Modules retrieved successfully",
            modules
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ModuleDTO>> getModuleById(@PathVariable Long id) {
        ModuleDTO module = moduleService.getModuleById(id);
        ApiResponse<ModuleDTO> response = new ApiResponse<>(
            true,
            "Module retrieved successfully",
            module
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<ModuleDTO>> getModuleByCode(@PathVariable String code) {
        ModuleDTO module = moduleService.getModuleByCode(code);
        ApiResponse<ModuleDTO> response = new ApiResponse<>(
            true,
            "Module retrieved successfully",
            module
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<ApiResponse<List<ModuleDTO>>> getModulesByType(@PathVariable String type) {
        List<ModuleDTO> modules = moduleService.getModulesByType(type);
        ApiResponse<List<ModuleDTO>> response = new ApiResponse<>(
            true,
            "Modules by type retrieved successfully",
            modules
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/role/{roleId}")
    public ResponseEntity<ApiResponse<List<ModuleDTO>>> getModulesByRole(@PathVariable Long roleId) {
        List<ModuleDTO> modules = moduleService.getModulesByRole(roleId);
        ApiResponse<List<ModuleDTO>> response = new ApiResponse<>(
            true,
            "Modules by role retrieved successfully",
            modules
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ModuleDTO>> updateModule(
            @PathVariable Long id,
            @RequestBody ModuleDTO moduleDTO) {
        ModuleDTO updatedModule = moduleService.updateModule(id, moduleDTO);
        ApiResponse<ModuleDTO> response = new ApiResponse<>(
            true,
            "Module updated successfully",
            updatedModule
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteModule(@PathVariable Long id) {
        moduleService.deleteModule(id);
        ApiResponse<String> response = new ApiResponse<>(
            true,
            "Module deleted successfully",
            null
        );
        return ResponseEntity.ok(response);
    }
}
