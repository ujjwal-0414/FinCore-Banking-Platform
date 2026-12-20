package com.ujjwal.account_service.mapper;

import com.ujjwal.account_service.dto.response.KycVerificationResponse;
import com.ujjwal.account_service.entity.KycVerification;
import org.springframework.stereotype.Component;

@Component
public class KycVerificationMapper {

    public KycVerificationResponse toResponse(KycVerification kycVerification) {

        KycVerificationResponse response = new KycVerificationResponse();

        response.setId(kycVerification.getId());
        response.setCustomerId(kycVerification.getCustomer().getId());
        response.setDocumentType(kycVerification.getDocumentType());
        response.setStatus(kycVerification.getStatus());
        response.setReviewedAt(kycVerification.getReviewedAt());
        response.setRejectionReason(kycVerification.getRejectionReason());
        response.setCreatedAt(kycVerification.getCreatedAt());
        response.setUpdatedAt(kycVerification.getUpdatedAt());

        return response;
    }

}