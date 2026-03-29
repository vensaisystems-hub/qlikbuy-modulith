package com.qlikbuy.coupons.service;

import com.qlikbuy.coupons.dto.CouponRedemptionDTO;
import com.qlikbuy.coupons.dto.CouponRedemptionRequest;
import com.qlikbuy.coupons.entity.Coupon;
import com.qlikbuy.coupons.entity.CouponRedemption;
import com.qlikbuy.coupons.entity.CouponUsageHistory;
import com.qlikbuy.coupons.repository.CouponRepository;
import com.qlikbuy.coupons.repository.CouponRedemptionRepository;
import com.qlikbuy.coupons.repository.CouponUsageHistoryRepository;
import com.qlikbuy.coupons.util.CouponUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CouponRedemptionService {

    private final CouponRedemptionRepository redemptionRepository;
    private final CouponRepository couponRepository;
    private final CouponUsageHistoryRepository usageHistoryRepository;
    private static final Logger logger = LoggerFactory.getLogger(CouponRedemptionService.class);

    public CouponRedemptionService(CouponRedemptionRepository redemptionRepository,
                                   CouponRepository couponRepository,
                                   CouponUsageHistoryRepository usageHistoryRepository) {
        this.redemptionRepository = redemptionRepository;
        this.couponRepository = couponRepository;
        this.usageHistoryRepository = usageHistoryRepository;
    }

    @Transactional
    public CouponRedemptionDTO redeemCoupon(CouponRedemptionRequest request) {
        logger.info("Redeeming coupon code={} for userId={} orderId={}", request.getCouponCode(), request.getUserId(), request.getOrderId());
        Coupon coupon = couponRepository.findByCouponCode(request.getCouponCode())
            .orElseThrow(() -> new RuntimeException("Coupon not found"));

        BigDecimal discountAmount = CouponUtil.calculateDiscount(coupon, BigDecimal.valueOf(100));
        discountAmount = CouponUtil.applyMaxDiscount(discountAmount, coupon.getMaxDiscountAmount());

        CouponRedemption redemption = new CouponRedemption();
        redemption.setCouponId(coupon.getId());
        redemption.setCouponCode(request.getCouponCode());
        redemption.setUserId(request.getUserId());
        redemption.setOrderId(request.getOrderId());
        redemption.setRedeemedAmount(discountAmount);
        redemption.setRedeemedAt(LocalDateTime.now());
        redemption.setTransactionId(request.getTransactionId());
        redemption.setIsRollback(false);

        CouponRedemption saved = redemptionRepository.save(redemption);
        coupon.setUsageCount((coupon.getUsageCount() != null ? coupon.getUsageCount() : 0) + 1);
        couponRepository.save(coupon);

        logUsageHistory(request.getCouponCode(), request.getUserId(), "REDEEMED", request.getIpAddress(), request.getOrderId());
        logger.info("Coupon redeemed id={} transactionId={}", saved.getId(), saved.getTransactionId());

        return convertToDTO(saved);
    }

    @Transactional
    public CouponRedemptionDTO rollbackRedemption(Long redemptionId) {
        logger.info("Rolling back redemption id={}", redemptionId);
        CouponRedemption redemption = redemptionRepository.findById(redemptionId)
                .orElseThrow(() -> new RuntimeException("Redemption not found"));

        if (redemption.getIsRollback()) {
            logger.warn("Redemption already rolled back id={}", redemptionId);
            throw new RuntimeException("Redemption already rolled back");
        }

        redemption.setIsRollback(true);
        redemption.setRollbackAt(LocalDateTime.now());

        CouponRedemption saved = redemptionRepository.save(redemption);

        Coupon coupon = couponRepository.findById(redemption.getCouponId()).orElse(null);
        if (coupon != null) {
            coupon.setUsageCount((coupon.getUsageCount() != null ? coupon.getUsageCount() : 0) - 1);
            couponRepository.save(coupon);
            logger.info("Decremented usage count for coupon id={}", coupon.getId());
        }

        logUsageHistory(redemption.getCouponCode(), redemption.getUserId(), "ROLLBACK", null, redemption.getOrderId());
        logger.info("Redemption rolled back id={}", saved.getId());

        return convertToDTO(saved);
    }

    public List<CouponRedemptionDTO> getRedemptionsByUser(Long userId) {
        logger.info("Fetching redemptions for userId={}", userId);
        return redemptionRepository.findRedemptionsByUser(userId)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    public Long getRedemptionCount(String couponCode) {
        Long count = redemptionRepository.countRedemptionsByCouponCode(couponCode);
        logger.info("Redemption count for code={} -> {}", couponCode, count);
        return count;
    }

    private void logUsageHistory(String couponCode, Long userId, String action, String ipAddress, Long orderId) {
        CouponUsageHistory history = new CouponUsageHistory();
        history.setCouponCode(couponCode);
        history.setUserId(userId);
        history.setAction(action);
        history.setIpAddress(ipAddress);
        history.setOrderId(orderId);
        usageHistoryRepository.save(history);
    }

    private CouponRedemptionDTO convertToDTO(CouponRedemption redemption) {
        CouponRedemptionDTO dto = new CouponRedemptionDTO();
        BeanUtils.copyProperties(redemption, dto);
        return dto;
    }
}
