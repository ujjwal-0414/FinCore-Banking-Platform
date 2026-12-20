package com.ujjwal.account_service.entity;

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
@Table(name="branches")
public class Branch extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length = 20)
    private String branchCode;

    @Column(nullable = false,length = 100)
    private String branchName;

    @Column(nullable = false,unique = true,length = 11)
    private String ifscCode;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false,length = 50)
    private String city;

    @Column(nullable = false,length = 50)
    private String state;

    @Column(nullable = false, length = 50)
    private String country;

    @Column(nullable = false,length = 10)
    private String pincode;

    @Column(length = 15)
    private String phoneNumber;

    @Column(length = 100)
    private String email;

    @Column(nullable = false)
    private boolean active = true;

}
