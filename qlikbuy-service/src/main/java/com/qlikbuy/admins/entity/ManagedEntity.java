package com.qlikbuy.admins.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "managed_entities")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ManagedEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long entityId;

    @Column(nullable = false)
    private String entityType; // USER, MERCHANT, PRODUCT, ORDER, etc.

    @Column(nullable = false)
    private Long entityRefId; // ID of the actual entity (user_id, merchant_id, product_id)

    @Column(nullable = false)
    private String entityName;

    @Column(columnDefinition = "TEXT")
    private String entityDetails;

    @Column(nullable = false)
    private Boolean isActive = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id")
    private Admin managedBy;

    @Column(nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(nullable = false)
    private Long updatedAt = System.currentTimeMillis();
}
