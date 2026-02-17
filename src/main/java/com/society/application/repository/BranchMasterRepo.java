package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.society.application.model.BranchMaster;

public interface BranchMasterRepo extends JpaRepository<BranchMaster, Long>
{
	

}
