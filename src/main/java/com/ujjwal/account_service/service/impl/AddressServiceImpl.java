package com.ujjwal.account_service.service.impl;

import com.ujjwal.account_service.dto.request.AddressCreateRequest;
import com.ujjwal.account_service.dto.request.AddressUpdateRequest;
import com.ujjwal.account_service.dto.response.AddressResponse;
import com.ujjwal.account_service.entity.Address;
import com.ujjwal.account_service.entity.Customer;
import com.ujjwal.account_service.exception.AddressNotFoundException;
import com.ujjwal.account_service.exception.CustomerNotFoundException;
import com.ujjwal.account_service.mapper.AddressMapper;
import com.ujjwal.account_service.repository.AddressRepository;
import com.ujjwal.account_service.repository.CustomerRepository;
import com.ujjwal.account_service.service.AddressService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    @Override
    @Transactional
    public AddressResponse createAddress(Long customerId, AddressCreateRequest request){
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(customerId));

        Address address = addressMapper.toEntity(request,customer);
        Address newAddress = addressRepository.save(address);
        return addressMapper.toResponse(newAddress);

    }

    @Override
    @Transactional(readOnly = true)
    public AddressResponse getAddressById(Long customerId, Long addressId){
        Address address = findAddress(customerId, addressId);

        return addressMapper.toResponse(address);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AddressResponse> getAddressesByCustomerId(Long customerId){

        if (!customerRepository.existsById(customerId)) {
            throw new CustomerNotFoundException(customerId);
        }

        return addressRepository.findAllByCustomer_Id(customerId)
                .stream()
                .map(addressMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public AddressResponse updateAddress(Long customerId, Long addressId, AddressUpdateRequest  request){
        Address address = findAddress(customerId, addressId);

        addressMapper.updateEntity(request, address);

        Address updatedAddress = addressRepository.save(address);

        return addressMapper.toResponse(updatedAddress);
    }

    @Override
    @Transactional
    public void deleteAddress(Long customerId, Long addressId){
        Address address = findAddress(customerId, addressId);

        addressRepository.delete(address);
    }

    // using this helper method bcz the service must not return one customer's address to another (example customer 20's address to customer 15)
    private Address findAddress(Long customerId, Long addressId) {

        if (!customerRepository.existsById(customerId)) {
            throw new CustomerNotFoundException(customerId);
        }

        return addressRepository
                .findByIdAndCustomer_Id(addressId, customerId)
                .orElseThrow(() ->
                        new AddressNotFoundException(addressId, customerId));
    }

}
