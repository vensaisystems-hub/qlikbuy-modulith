package com.qlikbuy.coupons.service;

import com.qlikbuy.coupons.dto.CouponDTO;
import com.qlikbuy.coupons.entity.Coupon;
import com.qlikbuy.coupons.entity.enums.CouponStatus;
import com.qlikbuy.coupons.repository.CouponRepository;
import com.qlikbuy.coupons.util.CouponUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CouponService {

    private final CouponRepository couponRepository;
    private static final Logger logger = LoggerFactory.getLogger(CouponService.class);

    public CouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    @Transactional
    public CouponDTO createCoupon(CouponDTO couponDTO, Long userId) {
        logger.info("Creating coupon by userId={}", userId);
        Coupon coupon = new Coupon();
        BeanUtils.copyProperties(couponDTO, coupon, "id");
        coupon.setCouponCode(CouponUtil.generateCouponCode());
        coupon.setCreatedBy(userId);
        coupon.setStatus(CouponStatus.ACTIVE);
        coupon.setUsageCount(0);

        Coupon saved = couponRepository.save(coupon);
        logger.info("Coupon created id={} code={}", saved.getId(), saved.getCouponCode());
        return convertToDTO(saved);
    }

    @Transactional
    public CouponDTO updateCoupon(Long couponId, CouponDTO couponDTO) {
        logger.info("Updating coupon id={}", couponId);
        Coupon coupon = couponRepository.findById(couponId)
                .orElseThrow(() -> new RuntimeException("Coupon not found"));

        BeanUtils.copyProperties(couponDTO, coupon, "id", "createdBy", "createdAt", "couponCode");
        coupon.setUpdatedAt(LocalDateTime.now());

        Coupon updated = couponRepository.save(coupon);
        logger.info("Coupon updated id={}", updated.getId());
        return convertToDTO(updated);
    }

    @Transactional
    public void deleteCoupon(Long couponId) {
        logger.info("Deleting coupon id={}", couponId);
        Coupon coupon = couponRepository.findById(couponId)
            .orElseThrow(() -> new RuntimeException("Coupon not found"));
        couponRepository.delete(coupon);
        logger.info("Coupon deleted id={}", couponId);
    }

    public CouponDTO getCouponById(Long couponId) {
        logger.info("Fetching coupon by id={}", couponId);
        Coupon coupon = couponRepository.findById(couponId)
            .orElseThrow(() -> new RuntimeException("Coupon not found"));
        return convertToDTO(coupon);
    }

    public CouponDTO getCouponByCode(String couponCode) {
        logger.info("Fetching coupon by code={}", couponCode);
        Coupon coupon = couponRepository.findByCouponCode(couponCode)
            .orElseThrow(() -> new RuntimeException("Coupon code not found"));
        return convertToDTO(coupon);
    }

    public Page<CouponDTO> getAllCoupons(Pageable pageable) {
        logger.info("Listing coupons page={}", pageable.getPageNumber());
        return couponRepository.findAll(pageable).map(this::convertToDTO);
    }

    public Page<CouponDTO> getCouponsByStatus(CouponStatus status, Pageable pageable) {
        logger.info("Listing coupons by status={} page={}", status, pageable.getPageNumber());
        return couponRepository.findByStatus(status, pageable).map(this::convertToDTO);
    }

    public Page<CouponDTO> getCouponsByMerchant(Long merchantId, Pageable pageable) {
        logger.info("Listing coupons for merchantId={} page={}", merchantId, pageable.getPageNumber());
        return couponRepository.findByMerchantId(merchantId, pageable).map(this::convertToDTO);
    }

    public List<CouponDTO> getActiveCoupons() {
        logger.info("Fetching active coupons");
        return couponRepository.findActiveCoupons(LocalDateTime.now())
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Transactional
    public CouponDTO activateCoupon(Long couponId) {
        logger.info("Activating coupon id={}", couponId);
        Coupon coupon = couponRepository.findById(couponId)
            .orElseThrow(() -> new RuntimeException("Coupon not found"));
        coupon.setStatus(CouponStatus.ACTIVE);
        Coupon saved = couponRepository.save(coupon);
        logger.info("Coupon activated id={}", couponId);
        return convertToDTO(saved);
    }

    @Transactional
    public CouponDTO suspendCoupon(Long couponId) {
        logger.info("Suspending coupon id={}", couponId);
        Coupon coupon = couponRepository.findById(couponId)
            .orElseThrow(() -> new RuntimeException("Coupon not found"));
        coupon.setStatus(CouponStatus.SUSPENDED);
        Coupon saved = couponRepository.save(coupon);
        logger.info("Coupon suspended id={}", couponId);
        return convertToDTO(saved);
    }

    @Transactional
    public CouponDTO expireCoupon(Long couponId) {
        logger.info("Expiring coupon id={}", couponId);
        Coupon coupon = couponRepository.findById(couponId)
            .orElseThrow(() -> new RuntimeException("Coupon not found"));
        coupon.setStatus(CouponStatus.EXPIRED);
        Coupon saved = couponRepository.save(coupon);
        logger.info("Coupon expired id={}", couponId);
        return convertToDTO(saved);
    }

    public Page<CouponDTO> searchCoupons(String searchTerm, Pageable pageable) {
        return couponRepository.searchCoupons(searchTerm, pageable).map(this::convertToDTO);
    }

    public List<CouponDTO> getCouponsByDeal(Long dealId) {
        return couponRepository.findByDealId(dealId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void incrementUsageCount(Long couponId) {
        try {
            Optional<Coupon> coupon = couponRepository.findById(couponId);
            if (coupon.isPresent()) {
                Coupon c = coupon.get();
                c.setUsageCount((c.getUsageCount() != null ? c.getUsageCount() : 0) + 1);
                couponRepository.save(c);
                logger.info("Incremented usage count for coupon id={}", couponId);
            } else {
                logger.warn("Attempted to increment usage for non-existent coupon id={}", couponId);
            }
        } catch (Exception e) {
            logger.error("Error incrementing usage for coupon id={}: {}", couponId, e.getMessage(), e);
            throw e;
        }
    }

    private CouponDTO convertToDTO(Coupon coupon) {
        CouponDTO dto = new CouponDTO();
        BeanUtils.copyProperties(coupon, dto);
        return dto;
    }
}
