package com.ujjwal.account_service.repository;

import com.ujjwal.account_service.entity.KycVerification;
import com.ujjwal.account_service.enums.KycStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KycVerificationRepository extends JpaRepository<KycVerification,Long> {

    List<KycVerification> findAllByCustomer_Id(Long customerId);

    Optional<KycVerification> findByIdAndCustomer_Id(Long id, Long customerId);

    // Checks whether the customer has a KYC record with the specified status.
    boolean existsByCustomer_IdAndStatus(Long customerId, KycStatus status);

}
