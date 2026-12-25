package com.ujjwal.payment_service.repository;

import com.ujjwal.payment_service.entity.Merchant;
import com.ujjwal.payment_service.enums.MerchantStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant,Long> {

    boolean existsByMerchantCode(String merchantCode);

    // Returns an Optional containing the merchant if found, or empty if no merchant exists
    Optional<Merchant> findByMerchantCode(String merchantCode);

    List<Merchant> findAllByStatus(MerchantStatus status);

}
