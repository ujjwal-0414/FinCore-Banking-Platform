package com.ujjwal.account_service.dto.request;

import com.ujjwal.account_service.enums.AccountType;
import com.ujjwal.account_service.enums.Currency;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AccountCreateRequest {

    @NotNull(message = "Customer id is required")
    @Positive(message = "Customer id must be positive")
    private Long customerId;

    @NotNull(message = "Branch id is required")
    @Positive(message = "Branch id must be positive")
    private Long branchId;

    @NotNull(message = "Account type is required")
    private AccountType accountType;

    @NotNull(message = "Currency is required")
    private Currency currency;

}
