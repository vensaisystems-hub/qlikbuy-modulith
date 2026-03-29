package com.qlikbuy.coupons.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "coupon_redemptions", indexes = {
    @Index(name = "idx_redemption_user_id", columnList = "user_id"),
    @Index(name = "idx_redemption_coupon_id", columnList = "coupon_id"),
    @Index(name = "idx_redemption_order_id", columnList = "order_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponRedemption {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "coupon_id", nullable = false)
    private Long couponId;

    @Column(name = "coupon_code", nullable = false)
    private String couponCode;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "redeemed_amount", nullable = false)
    private BigDecimal redeemedAmount;

    @Column(name = "redeemed_at", nullable = false)
    private LocalDateTime redeemedAt = LocalDateTime.now();

    @Column(name = "is_rollback", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isRollback = false;

    @Column(name = "rollback_at")
    private LocalDateTime rollbackAt;

    @Column(name = "transaction_id", unique = true)
    private String transactionId;
}
