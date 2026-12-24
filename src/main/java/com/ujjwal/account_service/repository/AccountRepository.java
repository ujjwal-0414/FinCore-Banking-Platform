package com.ujjwal.account_service.repository;

import com.ujjwal.account_service.entity.Account;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {

    boolean existsByAccountNumber(String accountNumber);

    // Fetches all accounts associated with a customer along with their holders, customers, and branch details
    @EntityGraph(attributePaths = {"accountHolders","accountHolders.customer","branch"})
    List<Account> findAllByAccountHolders_Customer_Id(Long customerId);

    // Fetches an account by ID along with its account holders, customers, and branch details
    @EntityGraph(attributePaths = {"accountHolders","accountHolders.customer","branch"})
    Optional<Account> findWithCustomerAndBranchById(Long id);

}
