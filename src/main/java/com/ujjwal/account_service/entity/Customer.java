package com.ujjwal.account_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="customers")
public class Customer extends BaseEntity{

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String firstName;
    @Column(nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false,unique = true)
    private String phoneNumber;

    @OneToMany(mappedBy = "customer")
    private List<AccountHolder> accountHolders = new ArrayList<>();// new ArrayList<>() instead of to work immediately without getting NullPointerException

    // @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL) -> cascade = CascadeType.ALL, means operations performed on a Customer can propagate to its associated entities
    @OneToMany(mappedBy = "customer")
    private List<Address> addresses = new ArrayList<>();

    // this means relationship is mapped by the customer field in KycVerification
    @OneToMany(mappedBy = "customer")
    private List<KycVerification> kycVerifications = new ArrayList<>();

}