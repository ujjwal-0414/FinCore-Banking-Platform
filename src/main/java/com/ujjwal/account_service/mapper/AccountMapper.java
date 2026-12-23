package com.ujjwal.account_service.mapper;

import com.ujjwal.account_service.dto.request.AccountCreateRequest;
import com.ujjwal.account_service.dto.response.AccountResponse;
import com.ujjwal.account_service.entity.Account;
import com.ujjwal.account_service.entity.Branch;
import com.ujjwal.account_service.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public Account toEntity(AccountCreateRequest request, Customer customer, Branch branch){
        Account account = new Account();

        account.setAccountType(request.getAccountType());
        account.setCurrency(request.getCurrency());
        account.setCustomer(customer);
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
        response.setCustomerId(account.getCustomer().getId());
        response.setCustomerName(account.getCustomer().getFirstName() + " " + account.getCustomer().getLastName());
        response.setBranchId(account.getBranch().getId());
        response.setBranchName(account.getBranch().getBranchName());
        response.setBranchCode(account.getBranch().getBranchCode());
        response.setIfscCode(account.getBranch().getIfscCode());
        response.setCreatedAt(account.getCreatedAt());
        response.setUpdatedAt(account.getUpdatedAt());

        return response;
    }

}
