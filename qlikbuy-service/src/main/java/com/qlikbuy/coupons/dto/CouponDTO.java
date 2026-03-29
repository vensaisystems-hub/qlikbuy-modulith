package com.qlikbuy.coupons.dto;

import com.qlikbuy.coupons.entity.enums.CouponStatus;
import com.qlikbuy.coupons.entity.enums.DiscountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponDTO {
    private Long id;
    private String couponCode;
    private String couponName;
    private String description;
    private DiscountType discountType;
    private BigDecimal discountValue;
    private BigDecimal minPurchaseAmount;
    private BigDecimal maxDiscountAmount;
    private Integer maxUses;
    private Integer usageCount;
    private LocalDateTime validFrom;
    private LocalDateTime validUntil;
    private CouponStatus status;
    private Long merchantId;
    private Long dealId;
    private Boolean isReusable;
    private Integer maxUsesPerUser;
    private String applicableCategories;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean isActive;
}
