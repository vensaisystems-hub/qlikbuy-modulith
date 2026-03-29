package com.qlikbuy.admins.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "modules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long moduleId;

    @Column(nullable = false, unique = true)
    private String moduleName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String moduleCode;

    @Column(nullable = false)
    private Boolean isActive = true;

    @Column(nullable = false)
    private String moduleType; // USER_MANAGEMENT, MERCHANT_MANAGEMENT, PRODUCT_MANAGEMENT, ANALYTICS, etc.      

    @Column(nullable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(nullable = false)
    private Long updatedAt = System.currentTimeMillis();
}
