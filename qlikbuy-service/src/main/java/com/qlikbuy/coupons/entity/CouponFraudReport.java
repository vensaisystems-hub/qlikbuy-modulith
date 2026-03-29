package com.qlikbuy.coupons.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "coupon_fraud_reports", indexes = {
    @Index(name = "idx_fraud_coupon_code", columnList = "coupon_code"),
    @Index(name = "idx_fraud_reported_at", columnList = "reported_at")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponFraudReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "coupon_code", nullable = false)
    private String couponCode;

    @Column(name = "coupon_id")
    private Long couponId;

    @Column(name = "reported_at", nullable = false)
    private LocalDateTime reportedAt = LocalDateTime.now();

    @Column(name = "reason", nullable = false, columnDefinition = "TEXT")
    private String reason;

    @Column(name = "reported_by", nullable = false)
    private Long reportedBy;

    @Column(name = "severity", length = 20) // LOW, MEDIUM, HIGH
    private String severity;

    @Column(name = "status", length = 20, columnDefinition = "VARCHAR(20) DEFAULT 'OPEN'")
    private String status = "OPEN"; // OPEN, INVESTIGATING, RESOLVED, CLOSED

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "action_taken")
    private String actionTaken; // INVALIDATED, SUSPENDED, WARNING

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;
}
