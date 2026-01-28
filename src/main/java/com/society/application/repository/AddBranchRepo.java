package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AddBranch;

@Repository
public interface AddBranchRepo extends JpaRepository<AddBranch, Long> {
	
	

	boolean existsByBranchCode(String branchCode);
	

}
