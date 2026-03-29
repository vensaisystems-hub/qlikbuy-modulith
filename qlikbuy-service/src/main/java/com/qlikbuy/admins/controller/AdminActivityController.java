package com.qlikbuy.admins.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.admins.dto.AdminActivityDTO;
import com.qlikbuy.admins.service.AdminActivityService;
import java.util.List;

@RestController
@RequestMapping("/api/activities")
public class AdminActivityController {

    @Autowired
    private AdminActivityService activityService;

    @PostMapping
    public ResponseEntity<ApiResponse<AdminActivityDTO>> logActivity(@RequestBody AdminActivityDTO activityDTO) {
        AdminActivityDTO loggedActivity = activityService.logActivity(activityDTO);
        ApiResponse<AdminActivityDTO> response = new ApiResponse<>(
            true,
            "Activity logged successfully",
            loggedActivity
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AdminActivityDTO>>> getAllActivities() {
        List<AdminActivityDTO> activities = activityService.getAllActivities();
        ApiResponse<List<AdminActivityDTO>> response = new ApiResponse<>(
            true,
            "Activities retrieved successfully",
            activities
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/admin/{adminId}")
    public ResponseEntity<ApiResponse<List<AdminActivityDTO>>> getActivityByAdminId(@PathVariable Long adminId) {
        List<AdminActivityDTO> activities = activityService.getActivityByAdminId(adminId);
        ApiResponse<List<AdminActivityDTO>> response = new ApiResponse<>(
            true,
            "Activities by admin retrieved successfully",
            activities
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/entity/{targetEntity}")
    public ResponseEntity<ApiResponse<List<AdminActivityDTO>>> getActivityByTargetEntity(@PathVariable String targetEntity) {
        List<AdminActivityDTO> activities = activityService.getActivityByTargetEntity(targetEntity);
        ApiResponse<List<AdminActivityDTO>> response = new ApiResponse<>(
            true,
            "Activities by target entity retrieved successfully",
            activities
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/type/{activityType}")
    public ResponseEntity<ApiResponse<List<AdminActivityDTO>>> getActivityByType(@PathVariable String activityType) {
        List<AdminActivityDTO> activities = activityService.getActivityByType(activityType);
        ApiResponse<List<AdminActivityDTO>> response = new ApiResponse<>(
            true,
            "Activities by type retrieved successfully",
            activities
        );
        return ResponseEntity.ok(response);
    }
}
