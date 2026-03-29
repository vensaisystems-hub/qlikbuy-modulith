package com.qlikbuy.admins.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModuleDTO {
    private Long moduleId;
    private String moduleName;
    private String description;
    private String moduleCode;
    private Boolean isActive;
    private String moduleType;
}
