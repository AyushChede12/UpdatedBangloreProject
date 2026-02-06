package com.society.application.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.society.application.model.AddFinancialConsultant;
import com.society.application.repository.AddFinancialConsultantRepo;

@Service
public class FinancialConsultantService {

    @Autowired
    private AddFinancialConsultantRepo repo;

    public AddFinancialConsultant saveConsultant(AddFinancialConsultant consultant) {
    	
        return repo.save(consultant);
    }
}
