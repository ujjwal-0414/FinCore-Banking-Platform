package com.ujjwal.account_service.exception;

public class InvalidKycReviewException extends RuntimeException{
    public InvalidKycReviewException(String message) {
        super(message);
    }
}
