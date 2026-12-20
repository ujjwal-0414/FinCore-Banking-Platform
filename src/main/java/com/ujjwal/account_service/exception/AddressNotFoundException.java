package com.ujjwal.account_service.exception;

public class AddressNotFoundException extends RuntimeException {
    public AddressNotFoundException(Long addressId, Long customerId) {
        super("Address with id " + addressId
                + " not found for customer with id " + customerId);
    }
}
