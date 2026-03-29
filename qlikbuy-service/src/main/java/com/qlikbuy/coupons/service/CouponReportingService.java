package com.qlikbuy.coupons.service;

import com.qlikbuy.coupons.dto.CouponStatsDTO;
import com.qlikbuy.coupons.entity.enums.CouponStatus;
import com.qlikbuy.coupons.repository.*;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

@Service
public class CouponReportingService {

    private final CouponRepository couponRepository;
    private final CouponAssignmentRepository assignmentRepository;
    private final CouponRedemptionRepository redemptionRepository;
    private final CouponFraudReportRepository fraudReportRepository;
    private static final Logger logger = LoggerFactory.getLogger(CouponReportingService.class);

    public CouponReportingService(CouponRepository couponRepository,
                                  CouponAssignmentRepository assignmentRepository,
                                  CouponRedemptionRepository redemptionRepository,
                                  CouponFraudReportRepository fraudReportRepository) {
        this.couponRepository = couponRepository;
        this.assignmentRepository = assignmentRepository;
        this.redemptionRepository = redemptionRepository;
        this.fraudReportRepository = fraudReportRepository;
    }

    public CouponStatsDTO getCouponStats() {
        logger.info("Generating coupon statistics");
        CouponStatsDTO stats = new CouponStatsDTO();
        stats.setTotalCoupons(couponRepository.count());
        stats.setActiveCoupons(couponRepository.countByStatus(CouponStatus.ACTIVE));
        stats.setExpiredCoupons(couponRepository.countByStatus(CouponStatus.EXPIRED));
        stats.setSuspendedCoupons(couponRepository.countByStatus(CouponStatus.SUSPENDED));
        stats.setTotalRedemptions(redemptionRepository.count());
        stats.setTotalAssignments(assignmentRepository.count());
        stats.setTotalFraudCases(fraudReportRepository.countOpenCases());
        stats.setGeneratedAt(LocalDateTime.now());
        logger.info("Coupon stats generated: total={}, active={}, redemptions={}", stats.getTotalCoupons(), stats.getActiveCoupons(), stats.getTotalRedemptions());
        return stats;
    }

    public Long getMerchantRedemptionCount(Long merchantId) {
        logger.info("Calculating merchant redemption count for merchantId={}", merchantId);
        return couponRepository.findByMerchantId(merchantId)
                .stream()
                .mapToLong(c -> redemptionRepository.countRedemptionsByCouponCode(c.getCouponCode()))
                .sum();
    }
}
