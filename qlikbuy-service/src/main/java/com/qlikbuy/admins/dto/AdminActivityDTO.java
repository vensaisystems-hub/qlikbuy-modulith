package com.qlikbuy.admins.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminActivityDTO {
    private Long activityId;
    private Long adminId;
    private String adminEmail;
    private String activityType;
    private String targetEntity;
    private Long targetEntityId;
    private String activityDescription;
    private String changesDetail;
    private String ipAddress;
    private Long activityTimestamp;
}
