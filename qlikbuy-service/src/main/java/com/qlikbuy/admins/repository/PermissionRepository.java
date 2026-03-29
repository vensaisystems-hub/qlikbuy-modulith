package com.qlikbuy.admins.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.qlikbuy.admins.entity.Permission;
import java.util.Optional;
import java.util.List;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    Optional<Permission> findByPermissionCode(String permissionCode);
    Optional<Permission> findByPermissionName(String permissionName);
    List<Permission> findByIsActive(Boolean isActive);
}
