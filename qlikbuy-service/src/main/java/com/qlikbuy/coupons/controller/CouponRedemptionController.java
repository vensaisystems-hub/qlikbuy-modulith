package com.qlikbuy.coupons.controller;

import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.coupons.dto.CouponValidationRequest;
import com.qlikbuy.coupons.dto.CouponValidationResponse;
import com.qlikbuy.coupons.dto.CouponRedemptionRequest;
import com.qlikbuy.coupons.dto.CouponRedemptionDTO;
import com.qlikbuy.coupons.service.CouponValidationService;
import com.qlikbuy.coupons.service.CouponRedemptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coupons/redemption")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CouponRedemptionController {

    private final CouponValidationService validationService;
    private final CouponRedemptionService redemptionService;

    public CouponRedemptionController(CouponValidationService validationService,
                                      CouponRedemptionService redemptionService) {
        this.validationService = validationService;
        this.redemptionService = redemptionService;
    }

    @PostMapping("/validate")
    public ResponseEntity<ApiResponse<CouponValidationResponse>> validateCoupon(
            @RequestBody CouponValidationRequest request) {
        CouponValidationResponse response = validationService.validateCoupon(request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Validation completed", response));
    }

    @PostMapping("/{couponCode}/redeem")
    public ResponseEntity<ApiResponse<CouponRedemptionDTO>> redeemCoupon(
            @PathVariable String couponCode,
            @RequestBody CouponRedemptionRequest request) {
        request.setCouponCode(couponCode);
        CouponRedemptionDTO redemption = redemptionService.redeemCoupon(request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon redeemed successfully", redemption));
    }

    @PostMapping("/{couponCode}/rollback")
    public ResponseEntity<ApiResponse<CouponRedemptionDTO>> rollbackRedemption(
            @PathVariable String couponCode,
            @RequestParam Long redemptionId) {
        CouponRedemptionDTO rollback = redemptionService.rollbackRedemption(redemptionId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Redemption rolled back successfully", rollback));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<java.util.List<CouponRedemptionDTO>>> getUserRedemptions(@PathVariable Long userId) {
        var redemptions = redemptionService.getRedemptionsByUser(userId);
        return ResponseEntity.ok(new ApiResponse<>(true, "User redemptions retrieved successfully", redemptions));
    }
}
