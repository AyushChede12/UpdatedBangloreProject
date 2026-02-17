package com.society.application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.society.application.model.AddFinancialConsultant;
import com.society.application.model.AddInvestment;
import com.society.application.repository.FinancialConsultantRepo;

@Service
public class FinancialConsultantService {

	@Autowired
	private FinancialConsultantRepo repo;

	// Save consultant
	public AddFinancialConsultant saveConsultant(AddFinancialConsultant consultant) {
		return repo.save(consultant);
	}

	// get
	public AddFinancialConsultant getById(Long id) {
		return repo.findById(id).orElse(null);
	}

	// delete
	public void deleteConsultant(Long id) {
		repo.deleteById(id);
	}

	// Get All data
	public List<AddFinancialConsultant> getAllConsultant() {
		return repo.findAll();
	}

	public AddFinancialConsultant getByFinancialCode(AddFinancialConsultant addFinancialConsultant) {
		return repo.findByFinancialCode(addFinancialConsultant.getFinancialCode());
	}

}
