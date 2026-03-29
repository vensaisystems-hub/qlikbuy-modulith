package com.qlikbuy.coupons.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponRedemptionRequest {
    private String couponCode;
    private Long userId;
    private Long orderId;
    private String transactionId;
    private String ipAddress;
}
