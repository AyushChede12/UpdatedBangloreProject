package com.society.application.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AccountChequeClearing;

@Repository
public interface AccountChequeClearingRepo extends JpaRepository<AccountChequeClearing, Long> {
	List<AccountChequeClearing> findAllByOrderByIdDesc();
}
