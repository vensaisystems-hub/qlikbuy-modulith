package com.qlikbuy.coupons.controller;

import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.coupons.dto.CouponDTO;
import com.qlikbuy.coupons.entity.enums.CouponStatus;
import com.qlikbuy.coupons.service.CouponService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coupons")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CouponManagementController {

    private final CouponService couponService;

    public CouponManagementController(CouponService couponService) {
        this.couponService = couponService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CouponDTO>> createCoupon(@RequestBody CouponDTO couponDTO,
                                                                 @RequestHeader(value = "X-User-Id", required = false, defaultValue = "1") Long userId) {
        CouponDTO created = couponService.createCoupon(couponDTO, userId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon created successfully", created));
    }

    @PutMapping("/{couponId}")
    public ResponseEntity<ApiResponse<CouponDTO>> updateCoupon(@PathVariable Long couponId,
                                                                @RequestBody CouponDTO couponDTO) {
        CouponDTO updated = couponService.updateCoupon(couponId, couponDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon updated successfully", updated));
    }

    @DeleteMapping("/{couponId}")
    public ResponseEntity<ApiResponse<Void>> deleteCoupon(@PathVariable Long couponId) {
        couponService.deleteCoupon(couponId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon deleted successfully", null));
    }

    @GetMapping("/{couponId}")
    public ResponseEntity<ApiResponse<CouponDTO>> getCouponById(@PathVariable Long couponId) {
        CouponDTO coupon = couponService.getCouponById(couponId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon retrieved successfully", coupon));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CouponDTO>>> getAllCoupons(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CouponDTO> coupons = couponService.getAllCoupons(pageable);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupons retrieved successfully", coupons));
    }

    @GetMapping("/code/{couponCode}")
    public ResponseEntity<ApiResponse<CouponDTO>> getCouponByCode(@PathVariable String couponCode) {
        CouponDTO coupon = couponService.getCouponByCode(couponCode);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon retrieved successfully", coupon));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<Page<CouponDTO>>> getCouponsByStatus(
            @PathVariable String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        CouponStatus couponStatus = CouponStatus.valueOf(status.toUpperCase());
        Pageable pageable = PageRequest.of(page, size);
        Page<CouponDTO> coupons = couponService.getCouponsByStatus(couponStatus, pageable);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupons retrieved successfully", coupons));
    }

    @GetMapping("/merchant/{merchantId}")
    public ResponseEntity<ApiResponse<Page<CouponDTO>>> getCouponsByMerchant(
            @PathVariable Long merchantId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CouponDTO> coupons = couponService.getCouponsByMerchant(merchantId, pageable);
        return ResponseEntity.ok(new ApiResponse<>(true, "Merchant coupons retrieved successfully", coupons));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<CouponDTO>>> searchCoupons(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CouponDTO> results = couponService.searchCoupons(q, pageable);
        return ResponseEntity.ok(new ApiResponse<>(true, "Search completed successfully", results));
    }

    @GetMapping("/by-deal/{dealId}")
    public ResponseEntity<ApiResponse<java.util.List<CouponDTO>>> getCouponsByDeal(@PathVariable Long dealId) {
        var coupons = couponService.getCouponsByDeal(dealId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Deal coupons retrieved successfully", coupons));
    }
}
