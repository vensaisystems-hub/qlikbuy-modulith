package com.qlikbuy.coupons.repository;

import com.qlikbuy.coupons.entity.CouponRedemption;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CouponRedemptionRepository extends JpaRepository<CouponRedemption, Long> {
    List<CouponRedemption> findByUserId(Long userId);

    List<CouponRedemption> findByCouponCode(String couponCode);

    Optional<CouponRedemption> findByOrderId(Long orderId);

    Optional<CouponRedemption> findByTransactionId(String transactionId);

    @Query("SELECT cr FROM CouponRedemption cr WHERE cr.userId = :userId AND cr.isRollback = FALSE")
    List<CouponRedemption> findRedemptionsByUser(@Param("userId") Long userId);

    @Query("SELECT COUNT(cr) FROM CouponRedemption cr WHERE cr.couponCode = :couponCode AND cr.isRollback = FALSE")
    Long countRedemptionsByCouponCode(@Param("couponCode") String couponCode);

    @Query("SELECT cr FROM CouponRedemption cr WHERE cr.couponCode = :couponCode AND cr.redeemedAt BETWEEN :startDate AND :endDate")
    List<CouponRedemption> findRedemptionsByDateRange(@Param("couponCode") String couponCode, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    Page<CouponRedemption> findByUserId(Long userId, Pageable pageable);

    @Query("SELECT cr FROM CouponRedemption cr WHERE cr.isRollback = FALSE")
    Page<CouponRedemption> findActiveRedemptions(Pageable pageable);
}
