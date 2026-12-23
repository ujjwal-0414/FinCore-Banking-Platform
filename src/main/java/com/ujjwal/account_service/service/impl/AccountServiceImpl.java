package com.ujjwal.account_service.service.impl;

import com.ujjwal.account_service.dto.request.AccountCreateRequest;
import com.ujjwal.account_service.dto.request.AccountStatusUpdateRequest;
import com.ujjwal.account_service.dto.response.AccountResponse;
import com.ujjwal.account_service.entity.Account;
import com.ujjwal.account_service.entity.Branch;
import com.ujjwal.account_service.entity.Customer;
import com.ujjwal.account_service.enums.AccountStatus;
import com.ujjwal.account_service.enums.KycStatus;
import com.ujjwal.account_service.exception.AccountConflictException;
import com.ujjwal.account_service.exception.AccountNotFoundException;
import com.ujjwal.account_service.exception.BranchNotFoundException;
import com.ujjwal.account_service.exception.CustomerNotFoundException;
import com.ujjwal.account_service.mapper.AccountMapper;
import com.ujjwal.account_service.repository.AccountRepository;
import com.ujjwal.account_service.repository.BranchRepository;
import com.ujjwal.account_service.repository.CustomerRepository;
import com.ujjwal.account_service.repository.KycVerificationRepository;
import com.ujjwal.account_service.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.EnumSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final CustomerRepository customerRepository;
    private final KycVerificationRepository kycVerificationRepository;
    private final BranchRepository branchRepository;
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    // Initializes SecureRandom to generate cryptographically strong random account numbers
    private final SecureRandom secureRandom = new SecureRandom();

    @Override
    @Transactional
    public AccountResponse createAccount(AccountCreateRequest request) {

        //Validating customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));

        //Verifying customer kyc
        boolean isKycVerified = kycVerificationRepository.existsByCustomer_IdAndStatus(customer.getId(), KycStatus.VERIFIED);

        if (!isKycVerified) {
            throw new AccountConflictException("Account cannot be opened without at least one VERIFIED KYC document");
        }

        //Validating branch
        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new BranchNotFoundException(request.getBranchId()));

        if (!branch.isActive()) {
            throw new AccountConflictException("Cannot open an account at an inactive branch");
        }

        String accountNumber = generateUniqueAccountNumber();
        //Map request and initialize banking fields
        Account account = accountMapper.toEntity(request, customer, branch);
        account.setAccountNumber(accountNumber);
        account.setBalance(BigDecimal.ZERO);
        account.setAccountStatus(AccountStatus.ACTIVE);
        account.setJointAccount(false);

        Account savedAccount = accountRepository.save(account);
        return accountMapper.toResponse(savedAccount);

    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponse> getCustomerAccounts(Long customerId) {

        // Ensure customer exists
        if (!customerRepository.existsById(customerId)) {
            throw new CustomerNotFoundException(customerId);
        }

        return accountRepository.findAllByCustomer_Id(customerId)
                .stream()
                .map(accountMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getAccountById(Long accountId) {

        Account account = accountRepository.findWithCustomerAndBranchById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with ID: " + accountId));

        return accountMapper.toResponse(account);

    }

    @Override
    @Transactional
    public AccountResponse updateAccountStatus(Long accountId, AccountStatusUpdateRequest request) {

        Account account = accountRepository.findWithCustomerAndBranchById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with ID: " + accountId));

        AccountStatus currentStatus = account.getAccountStatus();
        AccountStatus newStatus = request.getAccountStatus();

        // Prevent unnecessary status updates
        if (currentStatus == newStatus) {
            throw new AccountConflictException("Account is already in " + currentStatus + " status");
        }

        if (!isValidStatusTransition(currentStatus, newStatus)) {
            throw new AccountConflictException("Cannot change account status from " + currentStatus + " to " + newStatus);
        }

        account.setAccountStatus(newStatus);
        Account updatedAccount = accountRepository.save(account);

        return accountMapper.toResponse(updatedAccount);

    }

    // Generates a unique 12-digit account number using SecureRandom, checking the database and retrying up to 10 times if a duplicate exists
    private String generateUniqueAccountNumber() {

        for (int attempt = 1; attempt <= 10; attempt++) {

            // It generates a random 12-digit number
            Long number = secureRandom.nextLong(100_000_000_000L, 1_000_000_000_000L);

            //It converts the number into a String.
            String accountNumber = String.valueOf(number);

            // Returns the account number if it does not already exist in the database
            if (!accountRepository.existsByAccountNumber(accountNumber)) {
                return accountNumber;
            }
        }

        // Throws an exception if a unique account number cannot be generated after 10 attempts.
        throw new AccountConflictException("Unable to generate a unique account number. Please try again.");

    }

    // Validates account status transitions based on predefined banking business rules, preventing invalid transitions and ensuring CLOSED accounts cannot be reactivated
    private boolean isValidStatusTransition(AccountStatus currentStatus, AccountStatus newStatus){

        return switch (currentStatus){

            // Allows an ACTIVE account to transition to FROZEN, SUSPENDED, or CLOSED status
            case ACTIVE -> EnumSet.of(AccountStatus.FROZEN,AccountStatus.SUSPENDED,AccountStatus.CLOSED).contains(newStatus);

            // Allows an FROZEN account to transition to ACTIVE, SUSPENDED, or CLOSED status
            case FROZEN -> EnumSet.of(AccountStatus.ACTIVE,AccountStatus.SUSPENDED,AccountStatus.CLOSED).contains(newStatus);

            // Allows an ACTIVE account to transition to ACTIVE, FROZEN, or CLOSED status
            case SUSPENDED -> EnumSet.of(AccountStatus.ACTIVE,AccountStatus.FROZEN,AccountStatus.CLOSED).contains(newStatus);

            case CLOSED -> false;

        };

    }

}