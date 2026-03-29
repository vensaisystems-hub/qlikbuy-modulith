package com.qlikbuy.admins.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ManagedEntityDTO {
    private Long entityId;
    private String entityType;
    private Long entityRefId;
    private String entityName;
    private String entityDetails;
    private Boolean isActive;
    private Long managedByAdminId;
}
