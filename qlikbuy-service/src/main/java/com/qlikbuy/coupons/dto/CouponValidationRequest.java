package com.qlikbuy.coupons.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponValidationRequest {
    private String couponCode;
    private Long userId;
    private BigDecimal purchaseAmount;
    private Long orderId;
    private String ipAddress;
}
