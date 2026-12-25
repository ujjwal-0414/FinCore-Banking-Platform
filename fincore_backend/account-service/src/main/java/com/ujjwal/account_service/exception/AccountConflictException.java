package com.ujjwal.account_service.exception;

public class AccountConflictException extends RuntimeException{
    public AccountConflictException(String message){
        super(message);
    }
}
