package com.qlikbuy.admins.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.qlikbuy.admins.entity.ManagedEntity;
import java.util.List;

@Repository
public interface ManagedEntityRepository extends JpaRepository<ManagedEntity, Long> {
    List<ManagedEntity> findByEntityType(String entityType);
    List<ManagedEntity> findByManagedBy_AdminId(Long adminId);
    List<ManagedEntity> findByIsActive(Boolean isActive);
}
