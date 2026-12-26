
package com.ujjwal.account_service.controller;

import com.ujjwal.account_service.dto.request.BranchCreateRequest;
import com.ujjwal.account_service.dto.request.BranchUpdateRequest;
import com.ujjwal.account_service.dto.request.BranchStatusUpdateRequest;
import com.ujjwal.account_service.dto.response.BranchResponse;
import com.ujjwal.account_service.service.BranchService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/branches")
@RequiredArgsConstructor
@Validated
public class BranchController {

    private final BranchService branchService;

    @PostMapping
    public ResponseEntity<BranchResponse> createBranch(@Valid @RequestBody BranchCreateRequest request) {

        BranchResponse response = branchService.createBranch(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<BranchResponse>> getAllBranches() {

        return ResponseEntity.ok(branchService.getAllBranches());
    }

    @GetMapping("/active")
    public ResponseEntity<List<BranchResponse>> getActiveBranches() {

        return ResponseEntity.ok(branchService.getActiveBranches());
    }

    @GetMapping("/{branchId}")
    public ResponseEntity<BranchResponse> getBranchById(
            @PathVariable Long branchId) {

        return ResponseEntity.ok(branchService.getBranchById(branchId));
    }

    @PutMapping("/{branchId}")
    public ResponseEntity<BranchResponse> updateBranch(@PathVariable Long branchId, @Valid @RequestBody BranchUpdateRequest request) {

        BranchResponse response = branchService.updateBranch(branchId, request);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{branchId}/status")
    public ResponseEntity<BranchResponse> updateBranchStatus(@PathVariable Long branchId, @Valid @RequestBody BranchStatusUpdateRequest request) {

        BranchResponse response = branchService.updateBranchStatus(branchId, request.getActive());

        return ResponseEntity.ok(response);
    }
}
