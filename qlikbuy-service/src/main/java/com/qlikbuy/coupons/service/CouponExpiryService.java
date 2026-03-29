package com.qlikbuy.coupons.service;

import com.qlikbuy.coupons.entity.Coupon;
import com.qlikbuy.coupons.entity.enums.CouponStatus;
import com.qlikbuy.coupons.repository.CouponRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CouponExpiryService {

    private final CouponRepository couponRepository;
    private static final Logger logger = LoggerFactory.getLogger(CouponExpiryService.class);

    public CouponExpiryService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    public List<Coupon> getExpiringCoupons() {
        logger.info("Fetching expiring coupons (next 30 days)");
        LocalDateTime thirtyDaysFromNow = LocalDateTime.now().plusDays(30);
        return couponRepository.findExpiringCoupons(CouponStatus.ACTIVE, thirtyDaysFromNow);
    }

    public List<Coupon> getExpiredCoupons() {
        logger.info("Fetching expired coupons");
        return couponRepository.findExpiredCoupons(LocalDateTime.now());
    }

    @Transactional
    public void expireAllExpiredCoupons() {
        logger.info("Expiring all expired coupons");
        List<Coupon> expiredCoupons = getExpiredCoupons();
        for (Coupon coupon : expiredCoupons) {
            coupon.setStatus(CouponStatus.EXPIRED);
        }
        couponRepository.saveAll(expiredCoupons);
        logger.info("Expired {} coupons", expiredCoupons.size());
    }

    @Transactional
    public void batchExpireCoupons(List<Long> couponIds) {
        logger.info("Batch expiring {} coupons", couponIds != null ? couponIds.size() : 0);
        List<Coupon> coupons = couponRepository.findAllById(couponIds);
        for (Coupon coupon : coupons) {
            coupon.setStatus(CouponStatus.EXPIRED);
        }
        couponRepository.saveAll(coupons);
        logger.info("Batch expired {} coupons", coupons.size());
    }
}
