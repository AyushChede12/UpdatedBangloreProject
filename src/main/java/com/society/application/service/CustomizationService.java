package com.society.application.service;

import java.math.BigDecimal;




import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.society.application.model.CasteMaster;
import com.society.application.model.CategoryMaster;
import com.society.application.model.CompanyAdministration;
import com.society.application.model.FinancialYear;
import com.society.application.model.ManageBank;
import com.society.application.model.RelativeRelationMaster;
import com.society.application.model.UserMaster;
import com.society.application.repository.CasteMasterRepo;
import com.society.application.repository.CategoryMasterRepo;
import com.society.application.repository.CompanyAdministrationRepo;
import com.society.application.repository.FinancialYearRepo;
import com.society.application.repository.ManageBankRepo;
import com.society.application.repository.UserMasterRepo;

@Service
public class CustomizationService {
	

@Autowired
CompanyAdministrationRepo CompanyAdministrationRepo;

@Autowired
FinancialYearRepo financialYearRepo;

@Autowired
ManageBankRepo manageBankRepo;



//------------------ CompanyAdministration-----------------

public List<CompanyAdministration> fetchAllCompanyDetails() {
	return CompanyAdministrationRepo.findAll();
}

public int updateCompanyAdministration(CompanyAdministration companyAdministration) {
	Optional<CompanyAdministration> optional = CompanyAdministrationRepo.findById(companyAdministration.getId());

	if (optional.isPresent()) {
		CompanyAdministration company = optional.get();
//		UserMaster um = userMasterRepo.findByid(companyMaster.getId());

		company.setCompanyName(companyAdministration.getCompanyName());
		company.setShortName(companyAdministration.getShortName());
		company.setDoj(companyAdministration.getDoj());
		company.setCin(companyAdministration.getCin());
		company.setPan(companyAdministration.getPan());
		company.setTan(companyAdministration.getTan());
		company.setGst(companyAdministration.getGst());
		company.setShareValue(companyAdministration.getShareValue());
		company.setAddress(companyAdministration.getAddress());
		company.setState(companyAdministration.getState());
		company.setPinCode(companyAdministration.getPinCode());
		company.setEmail(companyAdministration.getEmail());
		company.setAuthorizedcapital(companyAdministration.getAuthorizedcapital());
		company.setPaidup(companyAdministration.getPaidup());
		company.setLandLine(companyAdministration.getLandLine());
		company.setMobile(companyAdministration.getMobile());
		company.settDSWithPAN(companyAdministration.gettDSWithPAN());
		company.settDSWithoutPAN(companyAdministration.gettDSWithoutPAN());
		company.setTax(companyAdministration.getTax());
		company.setTaxSr(companyAdministration.getTaxSr());
		company.setCreatedBy(companyAdministration.getCreatedBy());
		CompanyAdministrationRepo.save(company);
		return 1;
	} else {
		return 0;
	}
}



//   --------------------FinancialYear---------------------

	public FinancialYear saveFinancialYear(FinancialYear financialYear) {
		// TODO Auto-generated method stub
		if (financialYear.getId() != null) {
			FinancialYear existing = financialYearRepo.findById(financialYear.getId()).orElseThrow(
					() -> new RuntimeException("Financial Year not found with ID: " + financialYear.getId()));

			existing.setFyName(financialYear.getFyName());
			existing.setfDate(financialYear.getfDate());
			existing.settDate(financialYear.gettDate());

			return financialYearRepo.save(existing);
		} else {
			return financialYearRepo.save(financialYear);
		}
	}
	

	public List<FinancialYear> getAllFinancialYearDetails() {
		return financialYearRepo.findAll();
	}


	public Optional<FinancialYear> findFinancialYearById(Long id) {
		return financialYearRepo.findById(id);
	}


	public boolean deleteFinancialYear(Long id) {
		if (financialYearRepo.existsById(id)) {
			financialYearRepo.deleteById(id);
			return true;
		}
		return false;
	}

	
	
//	Manage Bank Account
	
	public ManageBank saveBankModule(ManageBank manageBank) {
		if (manageBank.getId() != null) {
			ManageBank existing = manageBankRepo.findById(manageBank.getId())
					.orElseThrow(() -> new RuntimeException("Branch not found with ID: " + manageBank.getId()));

			existing.setBankId(manageBank.getBankId());
			existing.setBankName(manageBank.getBankName());
			existing.setAccountNo(manageBank.getAccountNo());
			existing.setMobileNo(manageBank.getMobileNo());
			existing.setAddress(manageBank.getAddress());
			existing.setOpeningDate(manageBank.getOpeningDate());
			existing.setOpeningBalance(manageBank.getOpeningBalance());

			return manageBankRepo.save(existing);
		} else {
			return manageBankRepo.save(manageBank);
		}
	}

	public List<ManageBank> getAllBankAccount() {
		return manageBankRepo.findAll();
	}

	public Optional<ManageBank> findBankAccountById(Long id) {
		return manageBankRepo.findById(id);
	}


	public boolean deleteBankAccountById(Long id) {
	    if (manageBankRepo.existsById(id)) {
	    	manageBankRepo.deleteById(id);
	        return true;
	    }
	    return false;
	}







}

