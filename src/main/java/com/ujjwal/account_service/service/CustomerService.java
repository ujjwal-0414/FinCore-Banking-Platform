package com.ujjwal.account_service.service;

import com.ujjwal.account_service.dto.request.CustomerCreateRequest;
import com.ujjwal.account_service.dto.request.CustomerUpdateRequest;
import com.ujjwal.account_service.dto.response.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerCreateRequest request);

    CustomerResponse getCustomerById(Long id);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(Long id, CustomerUpdateRequest request);

}
