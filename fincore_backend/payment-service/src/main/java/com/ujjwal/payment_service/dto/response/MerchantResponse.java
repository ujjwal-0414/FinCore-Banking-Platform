package com.ujjwal.payment_service.dto.response;

import com.ujjwal.payment_service.enums.MerchantCategory;
import com.ujjwal.payment_service.enums.MerchantStatus;
import lombok.Data;

@Data
public class MerchantResponse {

    private Long id;

    private String merchantCode;

    private String merchantName;

    private MerchantCategory category;

    private String email;

    private String phoneNumber;

    private MerchantStatus status;

}
