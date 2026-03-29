package com.qlikbuy.coupons.controller;

import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.coupons.service.CouponFraudService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coupons/fraud")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CouponFraudController {

    private final CouponFraudService fraudService;

    public CouponFraudController(CouponFraudService fraudService) {
        this.fraudService = fraudService;
    }

    @PostMapping("/{couponCode}/report")
    public ResponseEntity<ApiResponse<?>> reportFraud(
            @PathVariable String couponCode,
            @RequestParam String reason,
            @RequestParam(required = false) String severity,
            @RequestHeader(value = "X-User-Id", required = false, defaultValue = "1") Long userId) {
        var report = fraudService.reportFraud(couponCode, reason, userId, severity);
        return ResponseEntity.ok(new ApiResponse<>(true, "Fraud reported successfully", report));
    }

    @GetMapping("/suspected")
    public ResponseEntity<ApiResponse<java.util.List<?>>> getSuspectedFraudCases() {
        var cases = fraudService.getSuspectedFraudCases();
        return ResponseEntity.ok(new ApiResponse<>(true, "Suspected fraud cases retrieved", cases));
    }

    @PostMapping("/{couponCode}/invalidate")
    public ResponseEntity<ApiResponse<Void>> invalidateCoupon(@PathVariable String couponCode) {
        fraudService.invalidateCoupon(couponCode);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon invalidated successfully", null));
    }

    @GetMapping("/{couponCode}/usage-history")
    public ResponseEntity<ApiResponse<java.util.List<?>>> getCouponUsageHistory(@PathVariable String couponCode) {
        var history = fraudService.getCouponUsageHistory(couponCode);
        return ResponseEntity.ok(new ApiResponse<>(true, "Usage history retrieved successfully", history));
    }

    @PutMapping("/{reportId}/resolve")
    public ResponseEntity<ApiResponse<Void>> resolveCase(
            @PathVariable Long reportId,
            @RequestParam String actionTaken,
            @RequestParam(required = false) String notes) {
        fraudService.resolveCase(reportId, actionTaken, notes);
        return ResponseEntity.ok(new ApiResponse<>(true, "Case resolved successfully", null));
    }
}
