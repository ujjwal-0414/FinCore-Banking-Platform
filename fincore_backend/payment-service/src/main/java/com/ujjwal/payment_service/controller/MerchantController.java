package com.ujjwal.payment_service.controller;

import com.ujjwal.payment_service.dto.request.MerchantCreateRequest;
import com.ujjwal.payment_service.dto.request.MerchantUpdateRequest;
import com.ujjwal.payment_service.dto.response.MerchantResponse;
import com.ujjwal.payment_service.enums.MerchantStatus;
import com.ujjwal.payment_service.service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/merchants")
@RequiredArgsConstructor
@Validated
public class MerchantController {

    private final MerchantService merchantService;

    @PostMapping
    public ResponseEntity<MerchantResponse> createMerchant(@Valid @RequestBody MerchantCreateRequest request){

        MerchantResponse response = merchantService.createMerchant(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<MerchantResponse> updateMerchant(
            @PathVariable Long id, @Valid @RequestBody MerchantUpdateRequest request){

        MerchantResponse response = merchantService.updateMerchant(id,request);

        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<MerchantResponse> getMerchantById(@PathVariable Long id){

        MerchantResponse response = merchantService.getMerchantById(id);

        return ResponseEntity.ok(response);

    }

    @GetMapping("/code/{merchantCode}")
    public ResponseEntity<MerchantResponse> getMerchantByCode(@PathVariable String merchantCode){

        MerchantResponse response = merchantService.getMerchantByCode(merchantCode);

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<MerchantResponse>> getAllMerchants() {

        List<MerchantResponse> response = merchantService.getAllMerchants();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<MerchantResponse>> getMerchantsByStatus(
            @PathVariable MerchantStatus status) {

        List<MerchantResponse> response = merchantService.getMerchantsByStatus(status);

        return ResponseEntity.ok(response);
    }

}
