package com.ujjwal.payment_service.dto.request;

import com.ujjwal.payment_service.enums.MerchantCategory;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MerchantCreateRequest {

    @NotBlank(message = "Merchant code is required")
    @Size(max = 30, message = "Merchant code cannot exceed 30 characters")
    private String merchantCode;

    @NotBlank(message = "Merchant name is required")
    @Size(max = 100, message = "Merchant name cannot exceed 100 characters")
    private String merchantName;

    @NotNull(message = "Merchant category is required")
    private MerchantCategory category;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[0-9]{10,15}$", // Allows phone numbers containing 10 to 15 digits to support international formats
            message = "Phone number must contain 10 to 15 digits"
    )
    private String phoneNumber;

}
