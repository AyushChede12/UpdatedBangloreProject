package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.society.application.model.ShareAllocationMaster;

public interface ShareAllocationRepo extends JpaRepository<ShareAllocationMaster, Long>
{

}
