package com.ujjwal.account_service.dto.response;

import com.ujjwal.account_service.enums.AddressType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AddressResponse {

    private Long id;

    private Long customerId;

    private AddressType addressType;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String state;

    private String country;

    private String pincode;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
