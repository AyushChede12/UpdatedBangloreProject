package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.society.application.model.MISDeposit;


public interface MISDepositRepo
        extends JpaRepository<MISDeposit, Long> {
}