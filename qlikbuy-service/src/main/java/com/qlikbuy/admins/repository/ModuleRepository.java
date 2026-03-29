package com.qlikbuy.admins.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.qlikbuy.admins.entity.Module;
import java.util.Optional;
import java.util.List;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    Optional<Module> findByModuleCode(String moduleCode);
    Optional<Module> findByModuleName(String moduleName);
    List<Module> findByIsActive(Boolean isActive);
    List<Module> findByModuleType(String moduleType);
}
