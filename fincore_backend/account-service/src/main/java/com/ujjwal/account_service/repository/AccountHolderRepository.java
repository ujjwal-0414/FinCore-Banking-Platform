package com.ujjwal.account_service.repository;

import com.ujjwal.account_service.entity.AccountHolder;
import com.ujjwal.account_service.enums.AccountHolderRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountHolderRepository extends JpaRepository<AccountHolder,Long> {

    List<AccountHolder> findAllByAccount_Id(Long accountId);

    Optional<AccountHolder> findByAccount_IdAndCustomer_Id(Long accountId, Long customerId);

    //Check whether a customer is already a holder
    boolean existsByAccount_IdAndCustomer_Id(Long accountId, Long customerId);

    //Find the primary holder
    Optional<AccountHolder> findByAccount_IdAndHolderRole(Long accountId, AccountHolderRole holderRole);

}
