package com.ujjwal.account_service.mapper;

import com.ujjwal.account_service.dto.request.AddressCreateRequest;
import com.ujjwal.account_service.dto.request.AddressUpdateRequest;
import com.ujjwal.account_service.dto.response.AddressResponse;
import com.ujjwal.account_service.entity.Address;
import com.ujjwal.account_service.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public Address toEntity(AddressCreateRequest request, Customer customer) {

        Address address = new Address();
        address.setAddressType(request.getAddressType());
        address.setAddressLine1(request.getAddressLine1());
        address.setAddressLine2(request.getAddressLine2());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());
        address.setPincode(request.getPincode());

        address.setCustomer(customer);
        return address;
    }

    public void updateEntity(AddressUpdateRequest request, Address address) {
        address.setAddressType(request.getAddressType());
        address.setAddressLine1(request.getAddressLine1());
        address.setAddressLine2(request.getAddressLine2());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());
        address.setPincode(request.getPincode());
    }

    public AddressResponse toResponse(Address address) {

        AddressResponse response = new AddressResponse();

        response.setId(address.getId());
        response.setCustomerId(address.getCustomer().getId());
        response.setAddressType(address.getAddressType());
        response.setAddressLine1(address.getAddressLine1());
        response.setAddressLine2(address.getAddressLine2());
        response.setCity(address.getCity());
        response.setState(address.getState());
        response.setCountry(address.getCountry());
        response.setPincode(address.getPincode());
        response.setCreatedAt(address.getCreatedAt());
        response.setUpdatedAt(address.getUpdatedAt());

        return response;
    }

}
