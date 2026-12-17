package com.society.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AccountTransaction;

@Repository
public interface AccountTransactionRepo extends JpaRepository<AccountTransaction, Long> {

	List<AccountTransaction> findAllByOrderByIdDesc();

	List<AccountTransaction> findBySourceModuleAndSourceId(String sourceModule, Long sourceId);

	void deleteBySourceModuleAndSourceId(String sourceModule, Long sourceId);
}
