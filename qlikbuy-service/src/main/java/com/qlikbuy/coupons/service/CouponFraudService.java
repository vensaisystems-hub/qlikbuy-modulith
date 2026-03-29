package com.qlikbuy.coupons.service;

import com.qlikbuy.coupons.entity.Coupon;
import com.qlikbuy.coupons.entity.CouponFraudReport;
import com.qlikbuy.coupons.entity.CouponUsageHistory;
import com.qlikbuy.coupons.entity.enums.CouponStatus;
import com.qlikbuy.coupons.repository.CouponFraudReportRepository;
import com.qlikbuy.coupons.repository.CouponRepository;
import com.qlikbuy.coupons.repository.CouponUsageHistoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CouponFraudService {

    private final CouponFraudReportRepository fraudReportRepository;
    private final CouponRepository couponRepository;
    private final CouponUsageHistoryRepository usageHistoryRepository;
    private static final Logger logger = LoggerFactory.getLogger(CouponFraudService.class);

    public CouponFraudService(CouponFraudReportRepository fraudReportRepository,
                              CouponRepository couponRepository,
                              CouponUsageHistoryRepository usageHistoryRepository) {
        this.fraudReportRepository = fraudReportRepository;
        this.couponRepository = couponRepository;
        this.usageHistoryRepository = usageHistoryRepository;
    }

    @Transactional
    public CouponFraudReport reportFraud(String couponCode, String reason, Long reportedBy, String severity) {
        logger.info("Reporting fraud for couponCode={} reportedBy={} severity={}", couponCode, reportedBy, severity);
        Coupon coupon = couponRepository.findByCouponCode(couponCode).orElse(null);

        CouponFraudReport report = new CouponFraudReport();
        report.setCouponCode(couponCode);
        if (coupon != null) {
            report.setCouponId(coupon.getId());
        }
        report.setReason(reason);
        report.setReportedBy(reportedBy);
        report.setSeverity(severity != null ? severity : "MEDIUM");
        report.setStatus("OPEN");
        report.setReportedAt(LocalDateTime.now());

        CouponFraudReport saved = fraudReportRepository.save(report);
        logger.info("Fraud report created id={} code={}", saved.getId(), couponCode);
        return saved;
    }

    public List<CouponFraudReport> getSuspectedFraudCases() {
        return fraudReportRepository.findSuspectedFraudCases();
    }

    @Transactional
    public void invalidateCoupon(String couponCode) {
        logger.info("Invalidating coupon code={}", couponCode);
        Coupon coupon = couponRepository.findByCouponCode(couponCode)
            .orElseThrow(() -> new RuntimeException("Coupon not found"));
        coupon.setStatus(CouponStatus.INVALIDATED);
        coupon.setIsActive(false);
        couponRepository.save(coupon);
        logger.info("Coupon invalidated code={}", couponCode);
    }

    public List<CouponUsageHistory> getCouponUsageHistory(String couponCode) {
        return usageHistoryRepository.findByCouponCode(couponCode);
    }

    @Transactional
    public void resolveCase(Long reportId, String actionTaken, String notes) {
        logger.info("Resolving fraud report id={} action={}", reportId, actionTaken);
        CouponFraudReport report = fraudReportRepository.findById(reportId)
            .orElseThrow(() -> new RuntimeException("Report not found"));
        report.setStatus("RESOLVED");
        report.setActionTaken(actionTaken);
        report.setNotes(notes);
        report.setResolvedAt(LocalDateTime.now());
        fraudReportRepository.save(report);
        logger.info("Fraud report resolved id={}", reportId);
    }
}
