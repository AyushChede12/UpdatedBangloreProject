package com.society.application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.society.application.model.AddFinancialConsultant;
import com.society.application.repository.AddFinancialConsultantRepo;

@Service
public class FinancialConsultantService {

	@Autowired
	private AddFinancialConsultantRepo repo;

	// Save consultant
	public AddFinancialConsultant saveConsultant(AddFinancialConsultant consultant) {
		return repo.save(consultant);
	}
	
	public AddFinancialConsultant getById(Long id){ 
		return repo.findById(id).orElse(null); 
		} 
	//delete 
	public void deleteConsultant(Long id){ 
		repo.deleteById(id);
		}

	
	//Get All data
	public List<AddFinancialConsultant>getAllConsultant(){
		return repo.findAll();
	}
	
	
	
	}

