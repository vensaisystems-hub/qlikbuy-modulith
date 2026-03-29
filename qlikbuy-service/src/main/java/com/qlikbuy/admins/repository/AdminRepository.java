package com.qlikbuy.admins.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.qlikbuy.admins.entity.Admin;
import java.util.Optional;
import java.util.List;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmail(String email);
    List<Admin> findByIsActive(Boolean isActive);
    List<Admin> findByRole_RoleId(Long roleId);
}
