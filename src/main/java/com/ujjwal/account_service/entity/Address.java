package com.ujjwal.account_service.entity;

import com.ujjwal.account_service.enums.AddressType;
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
@Table(name = "addresses")
public class Address extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 10)
    private AddressType addressType;

    @Column(nullable = false,length = 150)
    private String addressLine1;

    @Column(length = 150)
    private String addressLine2;

    @Column(nullable = false,length = 50)
    private String city;

    @Column(nullable = false,length = 50)
    private String state;

    @Column(nullable = false,length = 50)
    private String country;

    @Column(nullable = false,length = 10)
    private String pincode;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

}
