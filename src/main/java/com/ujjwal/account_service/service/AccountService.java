package com.ujjwal.account_service.service;

import com.ujjwal.account_service.dto.request.AccountCreateRequest;
import com.ujjwal.account_service.dto.request.AccountStatusUpdateRequest;
import com.ujjwal.account_service.dto.response.AccountResponse;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(AccountCreateRequest request);

    List<AccountResponse> getCustomerAccounts(Long customerId);

    AccountResponse getAccountById(Long accountId);

    AccountResponse updateAccountStatus(Long accountId, AccountStatusUpdateRequest request);

}
