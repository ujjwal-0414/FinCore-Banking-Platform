package com.ujjwal.account_service.mapper;

import com.ujjwal.account_service.dto.request.CustomerCreateRequest;
import com.ujjwal.account_service.dto.request.CustomerUpdateRequest;
import com.ujjwal.account_service.dto.response.CustomerResponse;
import com.ujjwal.account_service.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    // request dto to entity
    public Customer toEntity(CustomerCreateRequest request){
        Customer response = new Customer();

        response.setFirstName(request.getFirstName());
        response.setLastName(request.getLastName());
        response.setEmail(request.getEmail());
        response.setPhoneNumber(request.getPhoneNumber());

        return response;
    }

    public void updateEntity(CustomerUpdateRequest request,Customer customer){
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNumber(request.getPhoneNumber());
    }

    // entity to response dto
    public CustomerResponse toResponse(Customer customer) {

        CustomerResponse response = new CustomerResponse();

        response.setId(customer.getId());
        response.setFirstName(customer.getFirstName());
        response.setLastName(customer.getLastName());
        response.setEmail(customer.getEmail());
        response.setPhoneNumber(customer.getPhoneNumber());
        response.setCreatedAt(customer.getCreatedAt());
        response.setUpdatedAt(customer.getUpdatedAt());

        return response;
    }

}
