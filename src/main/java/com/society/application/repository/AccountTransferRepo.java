package com.society.application.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AccountTransfer;

@Repository
public interface AccountTransferRepo extends JpaRepository<AccountTransfer, Long> {
	List<AccountTransfer> findAllByOrderByIdDesc();
}
