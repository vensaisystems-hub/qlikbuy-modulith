package com.qlikbuy.admins.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.qlikbuy.admins.dto.AdminDTO;
import com.qlikbuy.admins.entity.Admin;
import com.qlikbuy.admins.entity.Role;
import com.qlikbuy.admins.exception.ResourceNotFoundException;
import com.qlikbuy.admins.exception.UnauthorizedException;
import com.qlikbuy.admins.repository.AdminRepository;
import com.qlikbuy.admins.repository.RoleRepository;
import com.qlikbuy.admins.service.AdminService;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public AdminDTO createAdmin(AdminDTO adminDTO, String password) {
        Admin admin = new Admin();
        admin.setEmail(adminDTO.getEmail());
        admin.setPassword(passwordEncoder.encode(password));
        admin.setFirstName(adminDTO.getFirstName());
        admin.setLastName(adminDTO.getLastName());
        admin.setPhone(adminDTO.getPhone());
        admin.setIsActive(true);
        admin.setIsSuperAdmin(false);

        if (adminDTO.getRoleId() != null) {
            Role role = roleRepository.findById(adminDTO.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + adminDTO.getRoleId()));
            admin.setRole(role);
        }

        Admin savedAdmin = adminRepository.save(admin);
        return convertToDTO(savedAdmin);
    }

    @Override
    public AdminDTO getAdminById(Long adminId) {
        Admin admin = adminRepository.findById(adminId)
            .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + adminId));
        return convertToDTO(admin);
    }

    @Override
    public AdminDTO getAdminByEmail(String email) {
        Admin admin = adminRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Admin not found with email: " + email));
        return convertToDTO(admin);
    }

    @Override
    public List<AdminDTO> getAllAdmins() {
        return adminRepository.findAll()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public List<AdminDTO> getAdminsByRole(Long roleId) {
        roleRepository.findById(roleId)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));

        return adminRepository.findByRole_RoleId(roleId)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public AdminDTO updateAdmin(Long adminId, AdminDTO adminDTO) {
        Admin admin = adminRepository.findById(adminId)
            .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + adminId));

        if (adminDTO.getFirstName() != null) {
            admin.setFirstName(adminDTO.getFirstName());
        }
        if (adminDTO.getLastName() != null) {
            admin.setLastName(adminDTO.getLastName());
        }
        if (adminDTO.getPhone() != null) {
            admin.setPhone(adminDTO.getPhone());
        }
        if (adminDTO.getRoleId() != null) {
            Role role = roleRepository.findById(adminDTO.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + adminDTO.getRoleId()));
            admin.setRole(role);
        }

        admin.setUpdatedAt(System.currentTimeMillis());
        Admin updatedAdmin = adminRepository.save(admin);
        return convertToDTO(updatedAdmin);
    }

    @Override
    public void deleteAdmin(Long adminId) {
        Admin admin = adminRepository.findById(adminId)
            .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + adminId));
        adminRepository.delete(admin);
    }

    @Override
    public void activateAdmin(Long adminId) {
        Admin admin = adminRepository.findById(adminId)
            .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + adminId));
        admin.setIsActive(true);
        admin.setUpdatedAt(System.currentTimeMillis());
        adminRepository.save(admin);
    }

    @Override
    public void deactivateAdmin(Long adminId) {
        Admin admin = adminRepository.findById(adminId)
            .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + adminId));
        admin.setIsActive(false);
        admin.setUpdatedAt(System.currentTimeMillis());
        adminRepository.save(admin);
    }

    @Override
    public boolean authenticateAdmin(String email, String password) {
        Admin admin = adminRepository.findByEmail(email)
            .orElseThrow(() -> new UnauthorizedException("Invalid email or password"));

        if (!admin.getIsActive()) {
            throw new UnauthorizedException("Admin account is inactive");
        }

        return passwordEncoder.matches(password, admin.getPassword());
    }

    private AdminDTO convertToDTO(Admin admin) {
        AdminDTO dto = new AdminDTO();
        dto.setAdminId(admin.getAdminId());
        dto.setEmail(admin.getEmail());
        dto.setFirstName(admin.getFirstName());
        dto.setLastName(admin.getLastName());
        dto.setPhone(admin.getPhone());
        dto.setIsActive(admin.getIsActive());
        dto.setIsSuperAdmin(admin.getIsSuperAdmin());
        if (admin.getRole() != null) {
            dto.setRoleId(admin.getRole().getRoleId());
            dto.setRoleName(admin.getRole().getRoleName());
        }
        return dto;
    }
}
