package com.society.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.BankTransaction;

@Repository
public interface BankTransactionRepo extends JpaRepository<BankTransaction, Long> {

	List<BankTransaction> findAllByOrderByIdDesc();

	List<BankTransaction> findBySourceModuleAndSourceId(String sourceModule, Long sourceId);

	void deleteBySourceModuleAndSourceId(String sourceModule, Long sourceId);
}
