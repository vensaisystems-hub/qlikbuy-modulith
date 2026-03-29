package com.qlikbuy.coupons.repository;

import com.qlikbuy.coupons.entity.CouponFraudReport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CouponFraudReportRepository extends JpaRepository<CouponFraudReport, Long> {
    List<CouponFraudReport> findByCouponCode(String couponCode);

    List<CouponFraudReport> findByStatus(String status);

    Page<CouponFraudReport> findByStatus(String status, Pageable pageable);

    @Query("SELECT cfr FROM CouponFraudReport cfr WHERE cfr.status = 'OPEN' OR cfr.status = 'INVESTIGATING'")
    List<CouponFraudReport> findSuspectedFraudCases();

    @Query("SELECT cfr FROM CouponFraudReport cfr WHERE cfr.severity = :severity AND cfr.status = 'OPEN'")
    List<CouponFraudReport> findOpenCasesBySeverity(@Param("severity") String severity);

    @Query("SELECT COUNT(cfr) FROM CouponFraudReport cfr WHERE cfr.status = 'OPEN'")
    Long countOpenCases();
}
