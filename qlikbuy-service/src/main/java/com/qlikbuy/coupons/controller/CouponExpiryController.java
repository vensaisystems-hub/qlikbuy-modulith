package com.qlikbuy.coupons.controller;

import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.coupons.service.CouponExpiryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/coupons/expiry")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CouponExpiryController {

    private final CouponExpiryService expiryService;

    public CouponExpiryController(CouponExpiryService expiryService) {
        this.expiryService = expiryService;
    }

    @GetMapping("/expiring")
    public ResponseEntity<ApiResponse<java.util.List<?>>> getExpiringCoupons() {
        var expiringCoupons = expiryService.getExpiringCoupons();
        return ResponseEntity.ok(new ApiResponse<>(true, "Expiring coupons retrieved successfully", expiringCoupons));
    }

    @GetMapping("/expired")
    public ResponseEntity<ApiResponse<java.util.List<?>>> getExpiredCoupons() {
        var expiredCoupons = expiryService.getExpiredCoupons();
        return ResponseEntity.ok(new ApiResponse<>(true, "Expired coupons retrieved successfully", expiredCoupons));
    }

    @PostMapping("/expire/batch")
    public ResponseEntity<ApiResponse<Void>> batchExpireCoupons(@RequestBody List<Long> couponIds) {
        expiryService.batchExpireCoupons(couponIds);
        return ResponseEntity.ok(new ApiResponse<>(true, "Batch expiry completed successfully", null));
    }

    @PostMapping("/process-all")
    public ResponseEntity<ApiResponse<Void>> processAllExpiredCoupons() {
        expiryService.expireAllExpiredCoupons();
        return ResponseEntity.ok(new ApiResponse<>(true, "All expired coupons processed successfully", null));
    }
}
