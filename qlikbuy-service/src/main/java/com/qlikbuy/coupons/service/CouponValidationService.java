package com.qlikbuy.coupons.service;

import com.qlikbuy.coupons.dto.CouponValidationRequest;
import com.qlikbuy.coupons.dto.CouponValidationResponse;
import com.qlikbuy.coupons.entity.Coupon;
import com.qlikbuy.coupons.entity.CouponUsageHistory;
import com.qlikbuy.coupons.entity.enums.CouponStatus;
import com.qlikbuy.coupons.repository.CouponAssignmentRepository;
import com.qlikbuy.coupons.repository.CouponRepository;
import com.qlikbuy.coupons.repository.CouponRedemptionRepository;
import com.qlikbuy.coupons.repository.CouponUsageHistoryRepository;
import com.qlikbuy.coupons.util.CouponUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CouponValidationService {

    private final CouponRepository couponRepository;
    private final CouponAssignmentRepository assignmentRepository;
    private final CouponUsageHistoryRepository usageHistoryRepository;
    private final CouponRedemptionRepository redemptionRepository;

    public CouponValidationService(CouponRepository couponRepository,
                                   CouponAssignmentRepository assignmentRepository,
                                   CouponUsageHistoryRepository usageHistoryRepository,
                                   CouponRedemptionRepository redemptionRepository) {
        this.couponRepository = couponRepository;
        this.assignmentRepository = assignmentRepository;
        this.usageHistoryRepository = usageHistoryRepository;
        this.redemptionRepository = redemptionRepository;
    }

    private static final Logger logger = LoggerFactory.getLogger(CouponValidationService.class);

    @Transactional
    public CouponValidationResponse validateCoupon(CouponValidationRequest request) {
        logger.info("Validating coupon code={} for userId={}", request.getCouponCode(), request.getUserId());
        CouponValidationResponse response = new CouponValidationResponse();
        response.setCouponCode(request.getCouponCode());
        response.setIsValid(false);

        Optional<Coupon> couponOpt = couponRepository.findByCouponCode(request.getCouponCode());
        if (!couponOpt.isPresent()) {
            logger.warn("Coupon not found code={}", request.getCouponCode());
            response.setMessage("Coupon not found");
            response.setReason("INVALID_CODE");
            logUsageHistory(request.getCouponCode(), request.getUserId(), "FAILED", request.getIpAddress(), "Coupon not found");
            return response;
        }

        Coupon coupon = couponOpt.get();

        if (coupon.getStatus() != CouponStatus.ACTIVE) {
            logger.warn("Coupon not active code={} status={}", request.getCouponCode(), coupon.getStatus());
            response.setMessage("Coupon is " + coupon.getStatus().toString().toLowerCase());
            response.setReason("INVALID_STATUS");
            logUsageHistory(request.getCouponCode(), request.getUserId(), "FAILED", request.getIpAddress(), "Invalid status: " + coupon.getStatus());
            return response;
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(coupon.getValidFrom()) || now.isAfter(coupon.getValidUntil())) {
            logger.warn("Coupon not valid for this time code={} now={} from={} until={}", request.getCouponCode(), now, coupon.getValidFrom(), coupon.getValidUntil());
            response.setMessage("Coupon is not valid for this time period");
            response.setReason("EXPIRED");
            logUsageHistory(request.getCouponCode(), request.getUserId(), "FAILED", request.getIpAddress(), "Not valid for this time");
            return response;
        }

        if (coupon.getMaxUses() != null && coupon.getUsageCount() >= coupon.getMaxUses()) {
            logger.warn("Coupon usage limit exceeded code={} usage={} max={}", request.getCouponCode(), coupon.getUsageCount(), coupon.getMaxUses());
            response.setMessage("Coupon usage limit exceeded");
            response.setReason("LIMIT_EXCEEDED");
            logUsageHistory(request.getCouponCode(), request.getUserId(), "FAILED", request.getIpAddress(), "Usage limit exceeded");
            return response;
        }

        if (!CouponUtil.isValidMinPurchase(coupon, request.getPurchaseAmount())) {
            logger.warn("Min purchase not met code={} required={} provided={}", request.getCouponCode(), coupon.getMinPurchaseAmount(), request.getPurchaseAmount());
            response.setMessage("Minimum purchase amount not met");
            response.setReason("MIN_PURCHASE_NOT_MET");
            logUsageHistory(request.getCouponCode(), request.getUserId(), "FAILED", request.getIpAddress(), "Min purchase not met");
            return response;
        }

        if (coupon.getMaxUsesPerUser() != null) {
            Long userUsageCount = assignmentRepository.countUsageByUserAndCoupon(request.getUserId(), coupon.getId());
            if (userUsageCount >= coupon.getMaxUsesPerUser()) {
                logger.warn("User limit exceeded for userId={} code={} userUsage={} maxPerUser={}", request.getUserId(), request.getCouponCode(), userUsageCount, coupon.getMaxUsesPerUser());
                response.setMessage("You have already used this coupon maximum times");
                response.setReason("USER_LIMIT_EXCEEDED");
                logUsageHistory(request.getCouponCode(), request.getUserId(), "FAILED", request.getIpAddress(), "User limit exceeded");
                return response;
            }
        }

        BigDecimal discount = CouponUtil.calculateDiscount(coupon, request.getPurchaseAmount());
        discount = CouponUtil.applyMaxDiscount(discount, coupon.getMaxDiscountAmount());

        BigDecimal finalAmount = request.getPurchaseAmount().subtract(discount);
        if (finalAmount.compareTo(BigDecimal.ZERO) < 0) {
            finalAmount = BigDecimal.ZERO;
        }

        response.setIsValid(true);
        response.setMessage("Coupon is valid and can be redeemed");
        response.setDiscountAmount(discount);
        response.setFinalAmount(finalAmount);

        logger.info("Coupon validated successfully code={} userId={} discount={}", request.getCouponCode(), request.getUserId(), discount);
        logUsageHistory(request.getCouponCode(), request.getUserId(), "VALIDATED", request.getIpAddress(), "Validation successful");

        return response;
    }

    private void logUsageHistory(String couponCode, Long userId, String action, String ipAddress, String reason) {
        CouponUsageHistory history = new CouponUsageHistory();
        history.setCouponCode(couponCode);
        history.setUserId(userId);
        history.setAction(action);
        history.setIpAddress(ipAddress);
        history.setReason(reason);
        usageHistoryRepository.save(history);
    }
}
