package com.ujjwal.payment_service.entity;

import com.ujjwal.payment_service.enums.Currency;
import com.ujjwal.payment_service.enums.PaymentStatus;
import com.ujjwal.payment_service.enums.PaymentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "payments",
        // Ensures that every payment has a unique payment reference in the database
        uniqueConstraints = {@UniqueConstraint(name = "uk_payment_reference",columnNames = "payment_reference")})
public class Payment extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //A payment reference is useful for receipts, customer support and payment tracking, as we should not expose database IDs as the primary identifier in customer-facing payment references.
    @Column(name = "payment_reference",nullable = false,unique = true,length = 50)
    private String paymentReference;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 30)
    private PaymentType paymentType;

    @Column(nullable = false,precision = 19,scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 3)
    private Currency currency;

    @Column(name = "source_account_id",nullable = false)
    private Long sourceAccountId;

    @Column(name = "destination_account_id") //Not nullable here bcz then database will reject external and merchant payments because they don't have a FinCore destination account ID
    private Long destinationAccountId;

    // Allows multiple payments to reference one merchant
    @ManyToOne(fetch = FetchType.LAZY) // Not using optional=false bcz a payment not always have an associated Merchant
    @JoinColumn(name = "merchant_id")
    private Merchant merchant;

    // Preserves the merchant code at payment time
    @Column(name = "merchant_code_snapshot",length = 30)
    private String merchantCodeSnapshot;

    // Preserves the merchant name at payment time
    @Column(name = "merchant_name_snapshot",length = 100)
    private String merchantNameSnapshot;

    // Stores the merchant's optional order reference
    @Column(name = "merchant_order_reference",length = 100)
    private String merchantOrderReference;

    @Column(name = "beneficiary_name", length = 100)
    private String beneficiaryName;

    @Column(name = "beneficiary_bank_name", length = 100)
    private String beneficiaryBankName;

    // Stores the encrypted external bank account number
    @Column(name = "beneficiary_account_encrypted", length = 500)
    private String beneficiaryAccountEncrypted;

    // Stores only the last four digits for masked display
    @Column(name = "beneficiary_account_last_four", length = 4)
    private String beneficiaryAccountLastFour;

    // Stores the external beneficiary's IFSC code
    @Column(name = "beneficiary_ifsc_code", length = 11)
    private String beneficiaryIfscCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentStatus status = PaymentStatus.INITIATED;

    @Column(name = "failure_reason", length = 500)
    private String failureReason;

    // Enables optimistic locking to detect conflicting updates
    @Version
    private Long version;

}
