package com.qlikbuy.coupons.controller;

import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.coupons.dto.CouponAssignmentDTO;
import com.qlikbuy.coupons.service.CouponAssignmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coupons/assignments")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CouponAssignmentController {

    private final CouponAssignmentService assignmentService;

    public CouponAssignmentController(CouponAssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping("/{couponId}/assign")
    public ResponseEntity<ApiResponse<CouponAssignmentDTO>> assignCoupon(
            @PathVariable Long couponId,
            @RequestHeader(value = "X-User-Id", required = false, defaultValue = "1") Long userId) {
        CouponAssignmentDTO assignment = assignmentService.assignCouponToUser(couponId, userId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Coupon assigned successfully", assignment));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<ApiResponse<Page<CouponAssignmentDTO>>> getUserCoupons(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CouponAssignmentDTO> coupons = assignmentService.getUserCoupons(userId, pageable);
        return ResponseEntity.ok(new ApiResponse<>(true, "User coupons retrieved successfully", coupons));
    }

    @GetMapping("/users/{userId}/unused")
    public ResponseEntity<ApiResponse<java.util.List<CouponAssignmentDTO>>> getUnusedCoupons(@PathVariable Long userId) {
        var coupons = assignmentService.getUnusedCouponsByUser(userId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Unused coupons retrieved successfully", coupons));
    }
}
