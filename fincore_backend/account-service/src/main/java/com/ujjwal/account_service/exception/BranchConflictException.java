package com.ujjwal.account_service.exception;

public class BranchConflictException extends RuntimeException{
    public BranchConflictException(String message){
        super(message);
    }
}
