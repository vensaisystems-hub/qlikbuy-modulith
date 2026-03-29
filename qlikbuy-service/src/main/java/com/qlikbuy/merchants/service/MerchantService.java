package com.qlikbuy.merchants.service;

import com.qlikbuy.merchants.dto.MerchantDTO;
import com.qlikbuy.merchants.entity.Merchant;
import com.qlikbuy.merchants.repository.MerchantRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public MerchantService(MerchantRepository merchantRepository) {
        this.merchantRepository = merchantRepository;
    }

    public String getMerchant(String merchant) {
        return merchantRepository.getMerchant(merchant);
    }

    public MerchantDTO createMerchant(MerchantDTO merchantDTO) {
        Merchant merchant = new Merchant();
        copyProperties(merchantDTO, merchant);
        Merchant savedMerchant = merchantRepository.save(merchant);
        return convertToDTO(savedMerchant);
    }

    public MerchantDTO getMerchantById(Long merchantId) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + merchantId));
        return convertToDTO(merchant);
    }

    public MerchantDTO getMerchantByEmail(String email) {
        Merchant merchant = merchantRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Merchant not found with email: " + email));
        return convertToDTO(merchant);
    }

    public List<MerchantDTO> getAllMerchants() {
        return merchantRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public MerchantDTO updateMerchant(Long merchantId, MerchantDTO merchantDTO) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + merchantId));

        if (merchantDTO.getMerchantName() != null) merchant.setMerchantName(merchantDTO.getMerchantName());
        if (merchantDTO.getPhone() != null) merchant.setPhone(merchantDTO.getPhone());
        if (merchantDTO.getBusinessName() != null) merchant.setBusinessName(merchantDTO.getBusinessName());
        if (merchantDTO.getBusinessDescription() != null) merchant.setBusinessDescription(merchantDTO.getBusinessDescription());
        if (merchantDTO.getLocation() != null) merchant.setLocation(merchantDTO.getLocation());
        if (merchantDTO.getLatitude() != null) merchant.setLatitude(merchantDTO.getLatitude());
        if (merchantDTO.getLongitude() != null) merchant.setLongitude(merchantDTO.getLongitude());
        if (merchantDTO.getCompanyLogoUrl() != null) merchant.setCompanyLogoUrl(merchantDTO.getCompanyLogoUrl());

        merchant.setUpdatedAt(System.currentTimeMillis());
        Merchant updatedMerchant = merchantRepository.save(merchant);
        return convertToDTO(updatedMerchant);
    }

    public void deleteMerchant(Long merchantId) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + merchantId));
        merchantRepository.delete(merchant);
    }

    private void copyProperties(MerchantDTO dto, Merchant entity) {
        entity.setEmail(dto.getEmail());
        entity.setMerchantName(dto.getMerchantName());
        entity.setPhone(dto.getPhone());
        entity.setBusinessName(dto.getBusinessName());
        entity.setBusinessDescription(dto.getBusinessDescription());
        entity.setLocation(dto.getLocation());
        entity.setLatitude(dto.getLatitude());
        entity.setLongitude(dto.getLongitude());
        entity.setCompanyLogoUrl(dto.getCompanyLogoUrl());
    }

    private MerchantDTO convertToDTO(Merchant merchant) {
        MerchantDTO dto = new MerchantDTO();
        dto.setMerchantId(merchant.getMerchantId());
        dto.setEmail(merchant.getEmail());
        dto.setMerchantName(merchant.getMerchantName());
        dto.setPhone(merchant.getPhone());
        dto.setBusinessName(merchant.getBusinessName());
        dto.setBusinessDescription(merchant.getBusinessDescription());
        dto.setLocation(merchant.getLocation());
        dto.setLatitude(merchant.getLatitude());
        dto.setLongitude(merchant.getLongitude());
        dto.setCompanyLogoUrl(merchant.getCompanyLogoUrl());
        return dto;
    }
}
