package com.qlikbuy.coupons.service;

import com.qlikbuy.coupons.dto.CouponAssignmentDTO;
import com.qlikbuy.coupons.entity.Coupon;
import com.qlikbuy.coupons.entity.CouponAssignment;
import com.qlikbuy.coupons.repository.CouponAssignmentRepository;
import com.qlikbuy.coupons.repository.CouponRepository;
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
public class CouponAssignmentService {

    private final CouponAssignmentRepository assignmentRepository;
    private final CouponRepository couponRepository;
    private static final Logger logger = LoggerFactory.getLogger(CouponAssignmentService.class);

    public CouponAssignmentService(CouponAssignmentRepository assignmentRepository,
                                   CouponRepository couponRepository) {
        this.assignmentRepository = assignmentRepository;
        this.couponRepository = couponRepository;
    }

    @Transactional
    public CouponAssignmentDTO assignCouponToUser(Long couponId, Long userId) {
        logger.info("Assigning coupon id={} to userId={}", couponId, userId);
        Coupon coupon = couponRepository.findById(couponId)
                .orElseThrow(() -> new RuntimeException("Coupon not found"));

        Optional<CouponAssignment> existing = assignmentRepository.findByUserIdAndCouponId(userId, couponId);
        if (existing.isPresent()) {
            throw new RuntimeException("Coupon already assigned to this user");
        }

        CouponAssignment assignment = new CouponAssignment();
        assignment.setCouponId(couponId);
        assignment.setUserId(userId);
        assignment.setAssignedAt(LocalDateTime.now());
        assignment.setExpiresAt(coupon.getValidUntil());
        assignment.setIsUsed(false);

        CouponAssignment saved = assignmentRepository.save(assignment);
        logger.info("Coupon assigned id={} assignmentId={}", couponId, saved.getId());
        return convertToDTO(saved, coupon);
    }

    public Page<CouponAssignmentDTO> getUserCoupons(Long userId, Pageable pageable) {
        logger.info("Fetching coupons for userId={} page={}", userId, pageable.getPageNumber());
        return assignmentRepository.findByUserId(userId, pageable)
                .map(assignment -> {
                    Coupon coupon = couponRepository.findById(assignment.getCouponId()).orElse(null);
                    return convertToDTO(assignment, coupon);
                });
    }

    public List<CouponAssignmentDTO> getUnusedCouponsByUser(Long userId) {
        logger.info("Fetching unused coupons for userId={}", userId);
        return assignmentRepository.findUnusedCouponsByUser(userId)
                .stream()
                .map(assignment -> {
                    Coupon coupon = couponRepository.findById(assignment.getCouponId()).orElse(null);
                    return convertToDTO(assignment, coupon);
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public void markCouponAsUsed(Long assignmentId, Long orderId) {
        logger.info("Marking assignmentId={} as used for orderId={}", assignmentId, orderId);
        CouponAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));
        assignment.setIsUsed(true);
        assignment.setUsedAt(LocalDateTime.now());
        assignment.setOrderId(orderId);
        assignmentRepository.save(assignment);
        logger.info("Assignment marked used id={}", assignmentId);
    }

    public Long countUserCouponUsage(Long userId, Long couponId) {
        Long count = assignmentRepository.countUsageByUserAndCoupon(userId, couponId);
        logger.info("User {} has used coupon {} {} times", userId, couponId, count);
        return count;
    }

    private CouponAssignmentDTO convertToDTO(CouponAssignment assignment, Coupon coupon) {
        CouponAssignmentDTO dto = new CouponAssignmentDTO();
        dto.setId(assignment.getId());
        dto.setCouponId(assignment.getCouponId());
        dto.setUserId(assignment.getUserId());
        dto.setIsUsed(assignment.getIsUsed());
        if (coupon != null) {
            dto.setCouponCode(coupon.getCouponCode());
            dto.setCouponName(coupon.getCouponName());
        }
        return dto;
    }
}
