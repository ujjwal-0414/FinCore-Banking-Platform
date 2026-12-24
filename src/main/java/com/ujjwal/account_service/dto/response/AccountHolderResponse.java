
package com.ujjwal.account_service.dto.response;

import com.ujjwal.account_service.enums.AccountHolderRole;
import lombok.Data;

@Data
public class AccountHolderResponse {

    private Long customerId;

    private String customerName;

    private AccountHolderRole holderRole;
}
