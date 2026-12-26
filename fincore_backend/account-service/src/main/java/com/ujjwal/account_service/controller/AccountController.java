package com.ujjwal.account_service.controller;

import com.ujjwal.account_service.dto.request.AccountCreateRequest;
import com.ujjwal.account_service.dto.request.AccountStatusUpdateRequest;
import com.ujjwal.account_service.dto.response.AccountResponse;
import com.ujjwal.account_service.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Validated
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountCreateRequest request) {

        AccountResponse response = accountService.createAccount(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);

    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<AccountResponse>> getCustomerAccounts(@PathVariable Long customerId) {

        List<AccountResponse> responses = accountService.getCustomerAccounts(customerId);

        return ResponseEntity.ok(responses);

    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable Long accountId) {

        AccountResponse response = accountService.getAccountById(accountId);

        return ResponseEntity.ok(response);

    }

    @PatchMapping("/{accountId}/status")
    public ResponseEntity<AccountResponse> updateAccountStatus(@PathVariable Long accountId, @Valid @RequestBody AccountStatusUpdateRequest request) {

        AccountResponse response = accountService.updateAccountStatus(accountId, request);

        return ResponseEntity.ok(response);

    }

}