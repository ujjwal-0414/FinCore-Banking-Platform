package com.ujjwal.account_service.exception;

public class KycVerificationNotFoundException extends RuntimeException{
    public KycVerificationNotFoundException(Long kycId, Long customerId) {
        super("KYC verification with id " + kycId
                + " not found for customer with id " + customerId);
    }
}
