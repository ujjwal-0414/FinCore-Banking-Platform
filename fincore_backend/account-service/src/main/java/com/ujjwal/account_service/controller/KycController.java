package com.ujjwal.account_service.controller;

import com.ujjwal.account_service.dto.request.KycCreateRequest;
import com.ujjwal.account_service.dto.request.KycReviewRequest;
import com.ujjwal.account_service.dto.response.KycVerificationResponse;
import com.ujjwal.account_service.service.KycService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customers/{customerId}/kyc-verifications")
@RequiredArgsConstructor
@Validated
public class KycController {

    private final KycService kycService;

    @PostMapping
    public ResponseEntity<KycVerificationResponse> createKyc(@PathVariable Long customerId, @Valid @RequestBody KycCreateRequest request){
        KycVerificationResponse response = kycService.createKyc(customerId, request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{kycId}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<KycVerificationResponse>> getKycRecordsByCustomerId(@PathVariable Long customerId){
        List<KycVerificationResponse> response = kycService.getKycRecordsByCustomerId(customerId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{kycId}")
    public ResponseEntity<KycVerificationResponse> getKycById(@PathVariable Long customerId, @PathVariable Long kycId){
        KycVerificationResponse response = kycService.getKycById(customerId, kycId);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{kycId}/review")
    public ResponseEntity<KycVerificationResponse> reviewKyc(@PathVariable Long customerId, @PathVariable Long kycId, @Valid @RequestBody KycReviewRequest request){
        KycVerificationResponse response = kycService.reviewKyc(customerId, kycId, request);

        return ResponseEntity.ok(response);
    }

}
