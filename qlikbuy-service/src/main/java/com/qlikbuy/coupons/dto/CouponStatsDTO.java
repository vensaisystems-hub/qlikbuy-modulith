package com.qlikbuy.coupons.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponStatsDTO {
    private Long totalCoupons;
    private Long activeCoupons;
    private Long expiredCoupons;
    private Long suspendedCoupons;
    private Long totalRedemptions;
    private Long totalAssignments;
    private Long totalFraudCases;
    private LocalDateTime generatedAt;
}
