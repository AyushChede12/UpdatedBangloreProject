package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.society.application.model.FixedDeposit;

public interface FixedDepositRepo
extends JpaRepository<FixedDeposit, Long> {
}