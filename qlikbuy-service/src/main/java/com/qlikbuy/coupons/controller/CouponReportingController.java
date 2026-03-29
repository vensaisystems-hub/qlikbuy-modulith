package com.qlikbuy.coupons.controller;

import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.coupons.dto.CouponStatsDTO;
import com.qlikbuy.coupons.service.CouponReportingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coupons/reporting")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CouponReportingController {

    private final CouponReportingService reportingService;

    public CouponReportingController(CouponReportingService reportingService) {
        this.reportingService = reportingService;
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<CouponStatsDTO>> getCouponStats() {
        var stats = reportingService.getCouponStats();
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon statistics retrieved successfully", stats));
    }

    @GetMapping("/merchant/{merchantId}/report")
    public ResponseEntity<ApiResponse<Long>> getMerchantReport(@PathVariable Long merchantId) {
        Long redemptionCount = reportingService.getMerchantRedemptionCount(merchantId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Merchant report retrieved successfully", redemptionCount));
    }

    @GetMapping("/redemption-report")
    public ResponseEntity<ApiResponse<CouponStatsDTO>> getRedemptionReport() {
        var stats = reportingService.getCouponStats();
        return ResponseEntity.ok(new ApiResponse<>(true, "Redemption report retrieved successfully", stats));
    }
}
