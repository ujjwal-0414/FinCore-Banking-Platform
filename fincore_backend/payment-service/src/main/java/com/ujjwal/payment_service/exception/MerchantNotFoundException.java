package com.ujjwal.payment_service.exception;

public class MerchantNotFoundException extends RuntimeException{
    public MerchantNotFoundException(String message){
        super(message);
    }
}
