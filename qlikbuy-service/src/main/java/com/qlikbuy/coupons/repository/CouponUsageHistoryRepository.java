package com.qlikbuy.coupons.repository;

import com.qlikbuy.coupons.entity.CouponUsageHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CouponUsageHistoryRepository extends JpaRepository<CouponUsageHistory, Long> {
    List<CouponUsageHistory> findByCouponCode(String couponCode);

    List<CouponUsageHistory> findByUserId(Long userId);

    Page<CouponUsageHistory> findByCouponCode(String couponCode, Pageable pageable);

    @Query("SELECT cuh FROM CouponUsageHistory cuh WHERE cuh.couponCode = :couponCode AND cuh.action = :action")
    List<CouponUsageHistory> findByCodeAndAction(@Param("couponCode") String couponCode, @Param("action") String action);

    @Query("SELECT cuh FROM CouponUsageHistory cuh WHERE cuh.couponCode = :couponCode AND cuh.timestamp BETWEEN :startDate AND :endDate")
    List<CouponUsageHistory> findHistoryByDateRange(@Param("couponCode") String couponCode, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(cuh) FROM CouponUsageHistory cuh WHERE cuh.couponCode = :couponCode AND cuh.action = :action")
    Long countByCodeAndAction(@Param("couponCode") String couponCode, @Param("action") String action);
}
