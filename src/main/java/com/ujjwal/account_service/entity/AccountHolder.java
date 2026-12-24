package com.ujjwal.account_service.entity;

import com.ujjwal.account_service.enums.AccountHolderRole;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "account_holders",
        // Ensures that the same customer cannot be added more than once to the same bank account
        uniqueConstraints ={@UniqueConstraint(name = "uk_account_holder_customer",columnNames = {"account_id", "customer_id"})})
public class AccountHolder extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many account holders can be associated with one bank account and optional = false makes the account association mandatory
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    // Creates a foreign key column 'account_id' in the account_holders table and nullable = false ensures that every account holder must belong to an account
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Enumerated(EnumType.STRING)
    @Column(name = "holder_role", nullable = false, length = 20)
    private AccountHolderRole holderRole;

}
