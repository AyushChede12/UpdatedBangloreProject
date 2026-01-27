package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.society.application.model.ManageBank;

@Repository
public interface ManageBankRepo extends JpaRepository<ManageBank, Long>{
	
	@Query("Select coalesce(max(id),0) from ManageBank")
	long getMaxId();

}
