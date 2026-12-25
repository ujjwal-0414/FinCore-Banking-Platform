package com.ujjwal.payment_service.entity;

import com.ujjwal.payment_service.enums.MerchantCategory;
import com.ujjwal.payment_service.enums.MerchantStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "merchants",
        // Ensures that each merchant_code is unique in the merchants table
        uniqueConstraints = {@UniqueConstraint(name = "uk_merchant_code",columnNames = "merchant_code")})
public class Merchant extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // For providing a public business identifier for payment requests without exposing the database ID
    @Column(name = "merchant_code", nullable = false, unique = true, length = 30)
    private String merchantCode;

    @Column(name = "merchant_name", nullable = false, length = 100)
    private String merchantName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private MerchantCategory category;

    @Column(nullable = false, length = 100)
    private String email;

    @Column(nullable = false, length = 15)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MerchantStatus status = MerchantStatus.ACTIVE;

}
