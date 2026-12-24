package com.ujjwal.account_service.entity;

import com.ujjwal.account_service.enums.AccountStatus;
import com.ujjwal.account_service.enums.AccountType;
import com.ujjwal.account_service.enums.Currency;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="accounts")
public class Account extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length = 12)
    private String accountNumber;

    @Column(nullable = false,precision = 19,scale = 2)
    private BigDecimal balance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 3)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private AccountStatus accountStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private AccountType accountType;

    @Column(nullable = false)
    private boolean jointAccount = false;

    @OneToMany(mappedBy = "account")
    private List<AccountHolder> accountHolders = new ArrayList<>();

    //Account is the owning side here
    @ManyToOne(fetch = FetchType.LAZY,optional = false) // optional used bcz account must have a branch,it cannot be null
    @JoinColumn(name = "branch_id",nullable = false)
    private Branch branch;

}
