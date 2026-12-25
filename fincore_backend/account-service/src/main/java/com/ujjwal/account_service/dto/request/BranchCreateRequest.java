package com.ujjwal.account_service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BranchCreateRequest {

    @NotBlank(message = "Branch code is required")
    @Size(max = 20,message = "Branch code cannot exceed 20 characters")
    private String branchCode;

    @NotBlank(message = "Branch name is required")
    @Size(max = 100,message = "Branch name cannot exceed 100 characters")
    private String branchName;

    @NotBlank(message = "IFSC code is required")
    //for validating the IFSC code
    @Pattern(
            regexp = "(?i)^[A-Z]{4}0[A-Z0-9]{6}$",
            message = "Please provide a valid IFSC code"
    )
    private String ifscCode;

    @NotBlank(message = "Address is required")
    @Size(max = 255, message = "Address cannot exceed 255 characters")
    private String address;

    @NotBlank(message = "City is required")
    @Size(max = 50,message = "City cannot exceed 50 characters")
    private String city;

    @NotBlank(message = "State is required")
    @Size(max = 50, message = "State cannot exceed 50 characters")
    private String state;

    @NotBlank(message = "Country is required")
    @Size(max = 50, message = "Country cannot exceed 50 characters")
    private String country;

    @NotBlank(message = "Pincode is required")
    @Pattern(
            regexp = "^[0-9]{6}$",
            message = "Pincode must contain exactly 6 digits"
    )
    private String pincode;

    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Please provide a valid Indian mobile number"
    )
    private String phoneNumber;

    @Email(message = "Please provide a valid email address")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    private String email;

}
