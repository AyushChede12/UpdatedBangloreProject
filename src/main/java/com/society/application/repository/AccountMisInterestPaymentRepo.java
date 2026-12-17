package com.society.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AccountMisInterestPayment;

@Repository
public interface AccountMisInterestPaymentRepo extends JpaRepository<AccountMisInterestPayment, Long> {

	List<AccountMisInterestPayment> findAllByOrderByIdDesc();
}
