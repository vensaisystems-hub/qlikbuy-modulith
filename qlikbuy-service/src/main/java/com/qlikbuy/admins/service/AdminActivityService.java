package com.qlikbuy.admins.service;

import com.qlikbuy.admins.dto.AdminActivityDTO;
import java.util.List;

public interface AdminActivityService {
    AdminActivityDTO logActivity(AdminActivityDTO activityDTO);
    List<AdminActivityDTO> getActivityByAdminId(Long adminId);
    List<AdminActivityDTO> getActivityByTargetEntity(String targetEntity);
    List<AdminActivityDTO> getActivityByType(String activityType);
    List<AdminActivityDTO> getAllActivities();
}
