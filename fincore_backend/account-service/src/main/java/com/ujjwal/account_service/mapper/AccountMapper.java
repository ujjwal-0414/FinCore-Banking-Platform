package com.ujjwal.account_service.mapper;

import com.ujjwal.account_service.dto.request.AccountCreateRequest;
import com.ujjwal.account_service.dto.response.AccountHolderResponse;
import com.ujjwal.account_service.dto.response.AccountResponse;
import com.ujjwal.account_service.entity.Account;
import com.ujjwal.account_service.entity.AccountHolder;
import com.ujjwal.account_service.entity.Branch;
import com.ujjwal.account_service.entity.Customer;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AccountMapper {

    public Account toEntity(AccountCreateRequest request, Branch branch){
        Account account = new Account();

        account.setAccountType(request.getAccountType());
        account.setCurrency(request.getCurrency());
        account.setBranch(branch);

        return account;
    }

    public AccountResponse toResponse(Account account){
        AccountResponse response = new AccountResponse();

        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setBalance(account.getBalance());
        response.setCurrency(account.getCurrency());
        response.setAccountStatus(account.getAccountStatus());
        response.setAccountType(account.getAccountType());
        response.setJointAccount(account.isJointAccount());

        List<AccountHolderResponse> holderResponses =
                account.getAccountHolders()
                        .stream()
                        .map(this::toAccountHolderResponse)
                        .toList();

        response.setAccountHolders(holderResponses);

        response.setBranchId(account.getBranch().getId());
        response.setBranchName(account.getBranch().getBranchName());
        response.setBranchCode(account.getBranch().getBranchCode());
        response.setIfscCode(account.getBranch().getIfscCode());
        response.setCreatedAt(account.getCreatedAt());
        response.setUpdatedAt(account.getUpdatedAt());

        return response;
    }

    private AccountHolderResponse toAccountHolderResponse(
            AccountHolder accountHolder
    ) {

        AccountHolderResponse response = new AccountHolderResponse();

        Customer customer = accountHolder.getCustomer();

        response.setCustomerId(customer.getId());

        response.setCustomerName(
                customer.getFirstName() + " " + customer.getLastName()
        );

        response.setHolderRole(accountHolder.getHolderRole());

        return response;
    }

}
