package com.ujjwal.payment_service.repository;

import com.ujjwal.payment_service.entity.Payment;
import com.ujjwal.payment_service.enums.PaymentStatus;
import com.ujjwal.payment_service.enums.PaymentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {

    boolean existsByPaymentReference(String paymentReference);

    Optional<Payment> findByPaymentReference(String paymentReference);

    // Retrieves outgoing payments of an account, newest first
    List<Payment> findAllBySourceAccountIdOrderByCreatedAtDesc(Long sourceAccountId);

    // Retrieves incoming internal payments of an account, newest first
    List<Payment> findAllByDestinationAccountIdOrderByCreatedAtDesc(Long destinationAccountId);

    // Retrieves all payments associated with a particular merchant, newest first
    List<Payment> findAllByMerchant_IdOrderByCreatedAtDesc(Long merchantId);

    List<Payment> findAllByPaymentTypeAndStatus(PaymentType paymentType, PaymentStatus status);

}
