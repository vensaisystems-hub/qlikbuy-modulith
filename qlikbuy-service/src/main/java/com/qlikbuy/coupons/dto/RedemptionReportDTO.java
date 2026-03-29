package com.qlikbuy.coupons.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RedemptionReportDTO {
    private String couponCode;
    private Long totalRedemptions;
    private BigDecimal totalDiscountGiven;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Double redemptionRate;
}
