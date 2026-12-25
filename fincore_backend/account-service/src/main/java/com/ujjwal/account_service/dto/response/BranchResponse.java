
package com.ujjwal.account_service.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BranchResponse {

    private Long id;

    private String branchCode;

    private String branchName;

    private String ifscCode;

    private String address;

    private String city;

    private String state;

    private String country;

    private String pincode;

    private String phoneNumber;

    private String email;

    private boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
