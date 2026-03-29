package com.qlikbuy.admins.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "admin_activities")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long activityId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id")
    private Admin admin;

    @Column(nullable = false)
    private String activityType; // CREATE, UPDATE, DELETE, VIEW, APPROVE, REJECT, etc.

    @Column(nullable = false)
    private String targetEntity; // USER, MERCHANT, PRODUCT, ROLE, PERMISSION, etc.

    @Column(nullable = false)
    private Long targetEntityId;

    @Column(columnDefinition = "TEXT")
    private String activityDescription;

    @Column(columnDefinition = "TEXT")
    private String changesDetail;

    @Column(nullable = false)
    private String ipAddress;

    @Column(nullable = false)
    private Long activityTimestamp = System.currentTimeMillis();
}
