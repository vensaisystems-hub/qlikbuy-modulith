package com.qlikbuy.coupons.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "coupon_usage_history", indexes = {
    @Index(name = "idx_usage_coupon_code", columnList = "coupon_code"),
    @Index(name = "idx_usage_user_id", columnList = "user_id"),
    @Index(name = "idx_usage_action", columnList = "action"),
    @Index(name = "idx_usage_timestamp", columnList = "timestamp")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponUsageHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "coupon_code", nullable = false)
    private String couponCode;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "action", nullable = false, length = 50)
    private String action; // VIEWED, VALIDATED, REDEEMED, EXPIRED, FAILED

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "device_info")
    private String deviceInfo;

    @Column(name = "reason", columnDefinition = "TEXT")
    private String reason;

    @Column(name = "order_id")
    private Long orderId;
}
