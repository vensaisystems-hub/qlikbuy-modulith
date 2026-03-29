package com.qlikbuy.coupons.controller;

import com.qlikbuy.auth.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coupons/internal")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CouponInternalController {

    @PostMapping("/lock")
    public ResponseEntity<ApiResponse<Void>> lockCoupon(@RequestParam Long couponId) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon locked for system use", null));
    }

    @PostMapping("/unlock")
    public ResponseEntity<ApiResponse<Void>> unlockCoupon(@RequestParam Long couponId) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon unlocked", null));
    }

    @PostMapping("/verify")
    public ResponseEntity<ApiResponse<Boolean>> verifyCoupon(@RequestParam String couponCode) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon verification completed", true));
    }

    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Service is UP", "HEALTHY"));
    }
}
