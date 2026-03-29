package com.qlikbuy.admins.service;

import com.qlikbuy.admins.dto.AdminDTO;
import java.util.List;

public interface AdminService {
    AdminDTO createAdmin(AdminDTO adminDTO, String password);
    AdminDTO getAdminById(Long adminId);
    AdminDTO getAdminByEmail(String email);
    List<AdminDTO> getAllAdmins();
    List<AdminDTO> getAdminsByRole(Long roleId);
    AdminDTO updateAdmin(Long adminId, AdminDTO adminDTO);
    void deleteAdmin(Long adminId);
    void activateAdmin(Long adminId);
    void deactivateAdmin(Long adminId);
    boolean authenticateAdmin(String email, String password);
}
