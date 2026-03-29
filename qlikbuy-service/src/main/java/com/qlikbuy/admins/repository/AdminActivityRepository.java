package com.qlikbuy.admins.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.qlikbuy.admins.entity.AdminActivity;
import java.util.List;

@Repository
public interface AdminActivityRepository extends JpaRepository<AdminActivity, Long> {
    List<AdminActivity> findByAdmin_AdminId(Long adminId);
    List<AdminActivity> findByTargetEntity(String targetEntity);
    List<AdminActivity> findByActivityType(String activityType);
}
