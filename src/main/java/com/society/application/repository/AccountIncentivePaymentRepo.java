package com.society.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.society.application.model.AccountIncentivePayment;

@Repository
public interface AccountIncentivePaymentRepo extends JpaRepository<AccountIncentivePayment, Long> {

	List<AccountIncentivePayment> findAllByOrderByIdDesc();
}
