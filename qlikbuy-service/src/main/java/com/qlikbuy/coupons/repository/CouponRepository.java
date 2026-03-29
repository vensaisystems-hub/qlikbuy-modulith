package com.qlikbuy.coupons.repository;

import com.qlikbuy.coupons.entity.Coupon;
import com.qlikbuy.coupons.entity.enums.CouponStatus;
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
public interface CouponRepository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCouponCode(String couponCode);

    List<Coupon> findByStatus(CouponStatus status);

    List<Coupon> findByMerchantId(Long merchantId);

    List<Coupon> findByDealId(Long dealId);

    Page<Coupon> findByStatus(CouponStatus status, Pageable pageable);

    Page<Coupon> findByMerchantId(Long merchantId, Pageable pageable);

    @Query("SELECT c FROM Coupon c WHERE c.status = :status AND c.validUntil < :now")
    List<Coupon> findExpiringCoupons(@Param("status") CouponStatus status, @Param("now") LocalDateTime now);

    @Query("SELECT c FROM Coupon c WHERE c.validUntil < :now AND c.status != 'EXPIRED'")
    List<Coupon> findExpiredCoupons(@Param("now") LocalDateTime now);

    @Query("SELECT c FROM Coupon c WHERE c.couponName LIKE %:searchTerm% OR c.description LIKE %:searchTerm%")
    Page<Coupon> searchCoupons(@Param("searchTerm") String searchTerm, Pageable pageable);

    @Query("SELECT c FROM Coupon c WHERE c.validFrom <= :now AND c.validUntil >= :now AND c.status = 'ACTIVE'")
    List<Coupon> findActiveCoupons(@Param("now") LocalDateTime now);

    @Query("SELECT COUNT(c) FROM Coupon c WHERE c.status = :status")
    Long countByStatus(@Param("status") CouponStatus status);
}
