package com.qlikbuy.coupons.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponAssignmentDTO {
    private Long id;
    private Long couponId;
    private Long userId;
    private String couponCode;
    private String couponName;
    private Boolean isUsed;
}
