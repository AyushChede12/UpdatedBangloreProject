package com.society.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.society.application.model.SavingsAccountApplication;

public interface SavingAccountRepo extends JpaRepository<SavingsAccountApplication, Long> {

    @Query("SELECT s FROM SavingsAccountApplication s " +
           "WHERE (:branchName IS NULL OR s.branchName = :branchName) " +
           "AND (:customerName IS NULL OR s.customerName LIKE %:customerName%) " +
           "AND (:accountNo IS NULL OR s.accountNo = :accountNo) " +
           "AND (:memberCode IS NULL OR s.searchMemberCode = :memberCode) " +
           "AND (:advisorCode IS NULL OR s.advisorCode = :advisorCode) " +
           "AND (:schemeName IS NULL OR s.sbPlan = :schemeName) " +
           "AND (:fDate IS NULL OR s.openingDate >= :fDate) " +
           "AND (:toDate IS NULL OR s.openingDate <= :toDate)")

    List<SavingsAccountApplication> searchSavingAccount(
            String branchName,
            String customerName,
            String accountNo,
            String memberCode,
            String advisorCode,
            String schemeName,
            String fDate,
            String toDate
    );
}