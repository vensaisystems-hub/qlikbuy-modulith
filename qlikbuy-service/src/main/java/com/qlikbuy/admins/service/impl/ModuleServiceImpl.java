package com.qlikbuy.admins.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.qlikbuy.admins.dto.ModuleDTO;
import com.qlikbuy.admins.entity.Module;
import com.qlikbuy.admins.exception.ResourceNotFoundException;
import com.qlikbuy.admins.repository.ModuleRepository;
import com.qlikbuy.admins.repository.RoleRepository;
import com.qlikbuy.admins.service.ModuleService;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleServiceImpl implements ModuleService {

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public ModuleDTO createModule(ModuleDTO moduleDTO) {
        Module module = new Module();
        module.setModuleName(moduleDTO.getModuleName());
        module.setDescription(moduleDTO.getDescription());
        module.setModuleCode(moduleDTO.getModuleCode());
        module.setModuleType(moduleDTO.getModuleType());
        module.setIsActive(true);

        Module savedModule = moduleRepository.save(module);
        return convertToDTO(savedModule);
    }

    @Override
    public ModuleDTO getModuleById(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
            .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + moduleId));
        return convertToDTO(module);
    }

    @Override
    public ModuleDTO getModuleByCode(String moduleCode) {
        Module module = moduleRepository.findByModuleCode(moduleCode)
            .orElseThrow(() -> new ResourceNotFoundException("Module not found with code: " + moduleCode));      
        return convertToDTO(module);
    }

    @Override
    public List<ModuleDTO> getAllModules() {
        return moduleRepository.findAll()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public List<ModuleDTO> getModulesByType(String moduleType) {
        return moduleRepository.findByModuleType(moduleType)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public ModuleDTO updateModule(Long moduleId, ModuleDTO moduleDTO) {
        Module module = moduleRepository.findById(moduleId)
            .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + moduleId));

        if (moduleDTO.getModuleName() != null) {
            module.setModuleName(moduleDTO.getModuleName());
        }
        if (moduleDTO.getDescription() != null) {
            module.setDescription(moduleDTO.getDescription());
        }
        if (moduleDTO.getIsActive() != null) {
            module.setIsActive(moduleDTO.getIsActive());
        }
        if (moduleDTO.getModuleType() != null) {
            module.setModuleType(moduleDTO.getModuleType());
        }

        module.setUpdatedAt(System.currentTimeMillis());
        Module updatedModule = moduleRepository.save(module);
        return convertToDTO(updatedModule);
    }

    @Override
    public void deleteModule(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
            .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + moduleId));
        moduleRepository.delete(module);
    }

    @Override
    public List<ModuleDTO> getModulesByRole(Long roleId) {
        roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));

        return roleRepository.findById(roleId).get().getModules()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    private ModuleDTO convertToDTO(Module module) {
        ModuleDTO dto = new ModuleDTO();
        dto.setModuleId(module.getModuleId());
        dto.setModuleName(module.getModuleName());
        dto.setDescription(module.getDescription());
        dto.setModuleCode(module.getModuleCode());
        dto.setIsActive(module.getIsActive());
        dto.setModuleType(module.getModuleType());
        return dto;
    }
}
