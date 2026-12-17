package com.society.application.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AccountLedgerEntry;

@Repository
public interface AccountLedgerEntryRepo extends JpaRepository<AccountLedgerEntry, Long> {
	List<AccountLedgerEntry> findAllByOrderByIdDesc();
}
