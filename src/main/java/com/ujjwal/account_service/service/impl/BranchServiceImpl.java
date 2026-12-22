package com.ujjwal.account_service.service.impl;

import com.ujjwal.account_service.dto.request.BranchCreateRequest;
import com.ujjwal.account_service.dto.request.BranchUpdateRequest;
import com.ujjwal.account_service.dto.response.BranchResponse;
import com.ujjwal.account_service.entity.Branch;
import com.ujjwal.account_service.exception.BranchConflictException;
import com.ujjwal.account_service.exception.BranchNotFoundException;
import com.ujjwal.account_service.mapper.BranchMapper;
import com.ujjwal.account_service.repository.BranchRepository;
import com.ujjwal.account_service.service.BranchService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final BranchMapper branchMapper;

    @Override
    @Transactional
    public BranchResponse createBranch(BranchCreateRequest request){

        String branchCode = normalizeUpper(request.getBranchCode());
        String ifscCode = normalizeUpper(request.getIfscCode());

        if(branchRepository.existsByBranchCodeIgnoreCase(branchCode)){
            throw new BranchConflictException(
                    "Branch already exists with code: " + branchCode
            );
        }
        if(branchRepository.existsByIfscCodeIgnoreCase(ifscCode)){
            throw new BranchConflictException(
                    "Branch already exists with IFSC code: " + ifscCode
            );
        }

        Branch branch = branchMapper.toEntity(request);
        normalizeBranchFields(branch);
        // Newly created branches are active by default.
        branch.setActive(true);
        Branch savedbranch = branchRepository.save(branch);

        return branchMapper.toResponse(savedbranch);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BranchResponse> getAllBranches(){
        return branchRepository.findAll()
                .stream()
                .map(branchMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BranchResponse> getActiveBranches(){
        return branchRepository.findAllByActiveTrue()
                .stream()
                .map(branchMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BranchResponse getBranchById(Long branchId){
        Branch branch = getBranchOrThrow(branchId);
        return branchMapper.toResponse(branch);
    }

    @Override
    @Transactional
    public BranchResponse updateBranch(Long branchId, BranchUpdateRequest request){

        Branch branch = getBranchOrThrow(branchId);
        String branchCode = normalizeUpper(request.getBranchCode());
        String ifscCode = normalizeUpper(request.getIfscCode());

        if(branchRepository.existsByBranchCodeIgnoreCaseAndIdNot(branchCode,branchId)){
            throw new BranchConflictException(
                    "Another Branch already exists with code: " + branchCode
            );
        }
        if(branchRepository.existsByIfscCodeIgnoreCaseAndIdNot(ifscCode,branchId)){
            throw new BranchConflictException(
                    "Another Branch already exists with IFSC code: " + ifscCode
            );
        }

        branchMapper.updateEntity(request,branch);
        normalizeBranchFields(branch);

        // Active status is intentionally preserved during this update.
        Branch updatedBranch = branchRepository.save(branch);
        return branchMapper.toResponse(updatedBranch);

    }

    @Override
    @Transactional
    public BranchResponse updateBranchStatus(Long branchId, boolean active){
        Branch branch = getBranchOrThrow(branchId);
        branch.setActive(active);
        Branch updatedBranch = branchRepository.save(branch);
        return branchMapper.toResponse(updatedBranch);
    }

    // Helper: find a branch or throw a 404-style exception
    private Branch getBranchOrThrow(Long branchId){
        return branchRepository.findById(branchId)
                .orElseThrow(() -> new BranchNotFoundException(branchId));
    }

    // Helper: normalize branch fields before saving
    private void normalizeBranchFields(Branch branch) {

        branch.setBranchCode(normalizeUpper(branch.getBranchCode()));
        branch.setIfscCode(normalizeUpper(branch.getIfscCode()));

        branch.setBranchName(normalizeRequired(branch.getBranchName()));
        branch.setAddress(normalizeRequired(branch.getAddress()));
        branch.setCity(normalizeRequired(branch.getCity()));
        branch.setState(normalizeRequired(branch.getState()));
        branch.setCountry(normalizeRequired(branch.getCountry()));
        branch.setPincode(normalizeRequired(branch.getPincode()));

        branch.setPhoneNumber(normalizeOptional(branch.getPhoneNumber()));
        branch.setEmail(normalizeOptional(branch.getEmail()));
    }

    // Converts the value to uppercase using Locale.ROOT for locale-independent casing.
    private String normalizeUpper(String value) {
        return value.trim().toUpperCase(Locale.ROOT);
    }

    // Removes leading and trailing whitespace from a required value.
    private String normalizeRequired(String value) {
        return value.trim();
    }

    // Returns null for empty optional values; otherwise, removes leading and trailing whitespace.
    private String normalizeOptional(String value) {

        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }

}
