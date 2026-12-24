
package com.ujjwal.account_service.dto.response;

import com.ujjwal.account_service.enums.AccountStatus;
import com.ujjwal.account_service.enums.AccountType;
import com.ujjwal.account_service.enums.Currency;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class AccountResponse {

    private Long id;

    private String accountNumber;

    private BigDecimal balance;

    private Currency currency;

    private AccountStatus accountStatus;

    private AccountType accountType;

    private boolean jointAccount;

    private List<AccountHolderResponse> accountHolders;

    private Long branchId;

    private String branchName;

    private String branchCode;

    private String ifscCode;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
