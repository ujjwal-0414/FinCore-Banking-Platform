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

    // Retrieves all accounts associated with the given customer ID
    @EntityGraph(attributePaths = {"customer", "branch"})
    List<Account> findAllByCustomer_Id(Long customerId);

    // Eagerly fetches customer and branch associations while retrieving an account by its ID.
    @EntityGraph(attributePaths = {"customer", "branch"})
    Optional<Account> findWithCustomerAndBranchById(Long id);

}
