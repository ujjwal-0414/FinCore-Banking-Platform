package com.ujjwal.account_service.service;

import com.ujjwal.account_service.dto.request.AddressCreateRequest;
import com.ujjwal.account_service.dto.request.AddressUpdateRequest;
import com.ujjwal.account_service.dto.response.AddressResponse;

import java.util.List;

public interface AddressService {

    AddressResponse createAddress(Long customerId, AddressCreateRequest request);

    AddressResponse getAddressById(Long customerId, Long addressId);

    List<AddressResponse> getAddressesByCustomerId(Long customerId);

    AddressResponse updateAddress(Long customerId, Long addressId, AddressUpdateRequest request);

    void deleteAddress(Long customerId, Long addressId);

}
