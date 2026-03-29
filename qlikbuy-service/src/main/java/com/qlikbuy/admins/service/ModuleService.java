package com.qlikbuy.admins.service;

import com.qlikbuy.admins.dto.ModuleDTO;
import java.util.List;

public interface ModuleService {
    ModuleDTO createModule(ModuleDTO moduleDTO);
    ModuleDTO getModuleById(Long moduleId);
    ModuleDTO getModuleByCode(String moduleCode);
    List<ModuleDTO> getAllModules();
    List<ModuleDTO> getModulesByType(String moduleType);
    ModuleDTO updateModule(Long moduleId, ModuleDTO moduleDTO);
    void deleteModule(Long moduleId);
    List<ModuleDTO> getModulesByRole(Long roleId);
}
