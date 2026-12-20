package com.ujjwal.account_service.dto.response;

import com.ujjwal.account_service.enums.DocumentType;
import com.ujjwal.account_service.enums.KycStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class KycVerificationResponse {

    private Long id;

    private Long customerId;

    private DocumentType documentType;

    private KycStatus status;

    private LocalDateTime reviewedAt;

    private String rejectionReason;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
