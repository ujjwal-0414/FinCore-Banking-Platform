
package com.ujjwal.account_service.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BranchStatusUpdateRequest {

    @NotNull(message = "Branch active status is required")
    private Boolean active;

}
