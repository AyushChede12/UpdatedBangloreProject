package com.society.application.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.society.application.model.SavingsAccountApplication;

public interface SavingAccountRepo extends JpaRepository<SavingsAccountApplication, Long> {

   
	Optional<SavingsAccountApplication> findTopByOrderByIdDesc();
	
}