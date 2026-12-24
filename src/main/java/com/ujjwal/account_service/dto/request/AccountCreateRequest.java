package com.ujjwal.account_service.dto.request;

import com.ujjwal.account_service.enums.AccountType;
import com.ujjwal.account_service.enums.Currency;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class AccountCreateRequest {

    @NotNull(message = "Customer id is required")
    @Positive(message = "Customer id must be positive")
    private Long customerId;

    // Stores joint account holder customer IDs, ensuring each ID is non-null and positive
    @NotNull(message = "Joint customer IDs list is required")
    private List<
                @NotNull(message = "Joint customer ID cannot be null")
                @Positive(message = "Joint customer ID must be positive")
                        Long
                > jointCustomerIds = new ArrayList<>();

    @NotNull(message = "Branch id is required")
    @Positive(message = "Branch id must be positive")
    private Long branchId;

    @NotNull(message = "Account type is required")
    private AccountType accountType;

    @NotNull(message = "Currency is required")
    private Currency currency;

}
