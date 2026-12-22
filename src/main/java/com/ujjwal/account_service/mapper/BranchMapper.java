package com.ujjwal.account_service.mapper;

import com.ujjwal.account_service.dto.request.BranchCreateRequest;
import com.ujjwal.account_service.dto.request.BranchUpdateRequest;
import com.ujjwal.account_service.dto.response.BranchResponse;
import com.ujjwal.account_service.entity.Branch;
import org.springframework.stereotype.Component;

@Component
public class BranchMapper {

    public Branch toEntity(BranchCreateRequest request){
        Branch branch = new Branch();

        branch.setBranchCode(request.getBranchCode());
        branch.setBranchName(request.getBranchName());
        branch.setIfscCode(request.getIfscCode());
        branch.setAddress(request.getAddress());
        branch.setCity(request.getCity());
        branch.setState(request.getState());
        branch.setCountry(request.getCountry());
        branch.setPincode(request.getPincode());
        branch.setPhoneNumber(request.getPhoneNumber());
        branch.setEmail(request.getEmail());

        return branch;
    }

    public void updateEntity(BranchUpdateRequest request, Branch branch){

        branch.setBranchCode(request.getBranchCode());
        branch.setBranchName(request.getBranchName());
        branch.setIfscCode(request.getIfscCode());
        branch.setAddress(request.getAddress());
        branch.setCity(request.getCity());
        branch.setState(request.getState());
        branch.setCountry(request.getCountry());
        branch.setPincode(request.getPincode());
        branch.setPhoneNumber(request.getPhoneNumber());
        branch.setEmail(request.getEmail());

    }

    public BranchResponse toResponse(Branch branch){
        BranchResponse response = new BranchResponse();

        response.setId(branch.getId());
        response.setBranchCode(branch.getBranchCode());
        response.setBranchName(branch.getBranchName());
        response.setIfscCode(branch.getIfscCode());
        response.setAddress(branch.getAddress());
        response.setCity(branch.getCity());
        response.setState(branch.getState());
        response.setCountry(branch.getCountry());
        response.setPincode(branch.getPincode());
        response.setPhoneNumber(branch.getPhoneNumber());
        response.setEmail(branch.getEmail());
        response.setActive(branch.isActive());
        response.setCreatedAt(branch.getCreatedAt());
        response.setUpdatedAt(branch.getUpdatedAt());

        return response;

    }

}
