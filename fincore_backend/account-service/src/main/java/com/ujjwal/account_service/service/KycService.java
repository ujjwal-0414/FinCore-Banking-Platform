package com.ujjwal.account_service.service;

import com.ujjwal.account_service.dto.request.KycCreateRequest;
import com.ujjwal.account_service.dto.request.KycReviewRequest;
import com.ujjwal.account_service.dto.response.KycVerificationResponse;

import java.util.List;

public interface KycService {

    KycVerificationResponse createKyc(Long customerId, KycCreateRequest request);

    List<KycVerificationResponse> getKycRecordsByCustomerId(Long customerId);

    KycVerificationResponse getKycById(Long customerId, Long kycId);

    KycVerificationResponse reviewKyc(Long customerId, Long kycId, KycReviewRequest request);

}
