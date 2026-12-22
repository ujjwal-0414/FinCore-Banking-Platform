package com.ujjwal.account_service.repository;

import com.ujjwal.account_service.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BranchRepository extends JpaRepository<Branch,Long> {

    boolean existsByBranchCodeIgnoreCase(String branchCode);

    boolean existsByIfscCodeIgnoreCase(String ifscCode);

    // Check duplicate branch code during update, excluding current branch
    // IdNot tells Spring to exclude the branch whose ID is supplied
    boolean existsByBranchCodeIgnoreCaseAndIdNot(String branchCode, Long id);

    boolean existsByIfscCodeIgnoreCaseAndIdNot(String ifscCode, Long id);

    List<Branch> findAllByActiveTrue();

}
