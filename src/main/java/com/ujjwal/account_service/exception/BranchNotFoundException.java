package com.ujjwal.account_service.exception;

public class BranchNotFoundException extends RuntimeException{
    public BranchNotFoundException(Long branchId){
        super("Branch not found with Id: " + branchId);
    }
}
