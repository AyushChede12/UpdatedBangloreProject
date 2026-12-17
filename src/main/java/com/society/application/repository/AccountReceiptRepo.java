package com.society.application.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AccountReceipt;

@Repository
public interface AccountReceiptRepo extends JpaRepository<AccountReceipt, Long> {
	List<AccountReceipt> findAllByOrderByIdDesc();
}
