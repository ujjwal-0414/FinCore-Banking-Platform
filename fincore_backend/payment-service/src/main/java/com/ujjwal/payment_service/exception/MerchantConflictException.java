package com.ujjwal.payment_service.exception;

public class MerchantConflictException extends RuntimeException{
    public MerchantConflictException(String message){
        super(message);
    }
}
