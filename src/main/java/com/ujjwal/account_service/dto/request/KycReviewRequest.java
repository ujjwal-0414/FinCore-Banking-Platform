package com.ujjwal.account_service.dto.request;

import com.ujjwal.account_service.enums.KycStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class KycReviewRequest {

    @NotNull(message = "Review status is required")
    private KycStatus status;

    @Size(max = 255, message = "Rejection reason cannot exceed 255 characters")
    private String rejectionReason;

}
