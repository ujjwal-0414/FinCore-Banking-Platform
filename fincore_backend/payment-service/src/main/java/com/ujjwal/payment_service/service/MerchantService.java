package com.ujjwal.payment_service.service;

import com.ujjwal.payment_service.dto.request.MerchantCreateRequest;
import com.ujjwal.payment_service.dto.request.MerchantUpdateRequest;
import com.ujjwal.payment_service.dto.response.MerchantResponse;
import com.ujjwal.payment_service.enums.MerchantStatus;

import java.util.List;

public interface MerchantService {

    MerchantResponse createMerchant(MerchantCreateRequest request);

    MerchantResponse updateMerchant(Long id, MerchantUpdateRequest request);

    MerchantResponse getMerchantById(Long id);

    MerchantResponse getMerchantByCode(String merchantCode);

    List<MerchantResponse> getAllMerchants();

    List<MerchantResponse> getMerchantsByStatus(MerchantStatus status);

}
