package com.ujjwal.account_service.service;

import com.ujjwal.account_service.dto.request.BranchCreateRequest;
import com.ujjwal.account_service.dto.request.BranchUpdateRequest;
import com.ujjwal.account_service.dto.response.BranchResponse;

import java.util.List;

public interface BranchService {

    BranchResponse createBranch(BranchCreateRequest request);

    List<BranchResponse> getAllBranches();

    List<BranchResponse> getActiveBranches();

    BranchResponse getBranchById(Long branchId);

    BranchResponse updateBranch(Long branchId, BranchUpdateRequest request);

    BranchResponse updateBranchStatus(Long branchId, boolean active);

}
