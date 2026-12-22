
package com.society.application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.society.application.model.AddFinancialConsultant;
import com.society.application.repository.FinancialConsultantRepo;

@Service
public class FinancialConsultantService {

    @Autowired
    private FinancialConsultantRepo repo;

    public AddFinancialConsultant saveConsultant(
            AddFinancialConsultant consultant) {
        return repo.save(consultant);
    }

    public AddFinancialConsultant getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteConsultant(Long id) {
        repo.deleteById(id);
    }

    public List<AddFinancialConsultant> getAllConsultant() {
        return repo.findAll();
    }

    public AddFinancialConsultant getByFinancialCode(
            AddFinancialConsultant consultant) {
        return repo.findByFinancialCode(
                consultant.getFinancialCode());
    }

    // Update Financial Consultant Promotion
    @Transactional
    public AddFinancialConsultant updatePromotion(
            String financialCode,
            String branchName,
            String newPosition,
            java.time.LocalDate promotionDate,
            String seniorCode,
            String seniorName,
            String seniorPosition) {

        AddFinancialConsultant consultant =
                repo.findByFinancialCode(financialCode);

        if (consultant == null) {
            throw new RuntimeException(
                    "Financial Consultant not found: " + financialCode);
        }

        consultant.setBranchName(branchName);
        consultant.setPosition(newPosition);
        consultant.setPromotionDate(promotionDate);
        consultant.setSeniorCode(seniorCode);
        consultant.setSeniorName(seniorName);
        consultant.setSeniorPosition(seniorPosition);

        return repo.save(consultant);
    }
}
