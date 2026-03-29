package com.qlikbuy.admins.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.qlikbuy.admins.dto.AdminActivityDTO;
import com.qlikbuy.admins.entity.Admin;
import com.qlikbuy.admins.entity.AdminActivity;
import com.qlikbuy.admins.exception.ResourceNotFoundException;
import com.qlikbuy.admins.repository.AdminActivityRepository;
import com.qlikbuy.admins.repository.AdminRepository;
import com.qlikbuy.admins.service.AdminActivityService;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminActivityServiceImpl implements AdminActivityService {

    @Autowired
    private AdminActivityRepository activityRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public AdminActivityDTO logActivity(AdminActivityDTO activityDTO) {
        Admin admin = adminRepository.findById(activityDTO.getAdminId())
            .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + activityDTO.getAdminId()));

        AdminActivity activity = new AdminActivity();
        activity.setAdmin(admin);
        activity.setActivityType(activityDTO.getActivityType());
        activity.setTargetEntity(activityDTO.getTargetEntity());
        activity.setTargetEntityId(activityDTO.getTargetEntityId());
        activity.setActivityDescription(activityDTO.getActivityDescription());
        activity.setChangesDetail(activityDTO.getChangesDetail());
        activity.setIpAddress(activityDTO.getIpAddress());

        AdminActivity savedActivity = activityRepository.save(activity);
        return convertToDTO(savedActivity);
    }

    @Override
    public List<AdminActivityDTO> getActivityByAdminId(Long adminId) {
        adminRepository.findById(adminId)
            .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + adminId));

        return activityRepository.findByAdmin_AdminId(adminId)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<AdminActivityDTO> getActivityByTargetEntity(String targetEntity) {
        return activityRepository.findByTargetEntity(targetEntity)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public List<AdminActivityDTO> getActivityByType(String activityType) {
        return activityRepository.findByActivityType(activityType)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public List<AdminActivityDTO> getAllActivities() {
        return activityRepository.findAll()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    private AdminActivityDTO convertToDTO(AdminActivity activity) {
        AdminActivityDTO dto = new AdminActivityDTO();
        dto.setActivityId(activity.getActivityId());
        dto.setAdminId(activity.getAdmin().getAdminId());
        dto.setAdminEmail(activity.getAdmin().getEmail());
        dto.setActivityType(activity.getActivityType());
        dto.setTargetEntity(activity.getTargetEntity());
        dto.setTargetEntityId(activity.getTargetEntityId());
        dto.setActivityDescription(activity.getActivityDescription());
        dto.setChangesDetail(activity.getChangesDetail());
        dto.setIpAddress(activity.getIpAddress());
        dto.setActivityTimestamp(activity.getActivityTimestamp());
        return dto;
    }
}
