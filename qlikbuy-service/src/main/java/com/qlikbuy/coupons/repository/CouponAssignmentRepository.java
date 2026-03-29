package com.qlikbuy.coupons.repository;

import com.qlikbuy.coupons.entity.CouponAssignment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CouponAssignmentRepository extends JpaRepository<CouponAssignment, Long> {
    List<CouponAssignment> findByUserId(Long userId);

    Page<CouponAssignment> findByUserId(Long userId, Pageable pageable);

    List<CouponAssignment> findByCouponId(Long couponId);

    Optional<CouponAssignment> findByUserIdAndCouponId(Long userId, Long couponId);

    @Query("SELECT ca FROM CouponAssignment ca WHERE ca.userId = :userId AND ca.isUsed = FALSE")
    List<CouponAssignment> findUnusedCouponsByUser(@Param("userId") Long userId);

    @Query("SELECT COUNT(ca) FROM CouponAssignment ca WHERE ca.userId = :userId AND ca.couponId = :couponId AND ca.isUsed = TRUE")
    Long countUsageByUserAndCoupon(@Param("userId") Long userId, @Param("couponId") Long couponId);

    @Query("SELECT ca FROM CouponAssignment ca WHERE ca.couponId = :couponId AND ca.isUsed = FALSE")
    List<CouponAssignment> findUnusedAssignmentsByCoupon(@Param("couponId") Long couponId);
}
