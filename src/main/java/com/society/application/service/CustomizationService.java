package com.society.application.service;

import java.io.File;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.society.application.dto.ApiResponse;
import com.society.application.dto.ExecutiveFounderDto;
import com.society.application.model.AddBranch;
import com.society.application.model.AddNewTaluka;
import com.society.application.model.CompanyAdministration;
import com.society.application.model.ExecutiveFounder;
import com.society.application.model.FinancialYear;
import com.society.application.model.ManageBank;
import com.society.application.model.AddRelation;
import com.society.application.model.Category;
import com.society.application.repository.AddBranchRepo;
import com.society.application.repository.AddNewTalukaRepo;
import com.society.application.repository.AddRelationRepo;
import com.society.application.repository.CategoryRepo;
import com.society.application.repository.CompanyAdministrationRepo;
import com.society.application.repository.ExecutiveFounderRepo;
import com.society.application.repository.FinancialYearRepo;
import com.society.application.repository.ManageBankRepo;

@Service
public class CustomizationService {

	@Autowired
	CompanyAdministrationRepo CompanyAdministrationRepo;

	@Autowired
	FinancialYearRepo financialYearRepo;

	@Autowired
	ManageBankRepo manageBankRepo;

	@Autowired
	AddBranchRepo addBranchRepo;

	@Autowired
	AddNewTalukaRepo addNewTalukaRepo;

	@Autowired
	AddRelationRepo addRelationRepo;

	@Autowired
	CategoryRepo categoryRepo;

	@Autowired
	ExecutiveFounderRepo executiveFounderRepo;

//------------------ CompanyAdministration-----------------

	public List<CompanyAdministration> fetchAllCompanyDetails() {
		return CompanyAdministrationRepo.findAll();
	}

	public int updateCompanyAdministration(CompanyAdministration companyAdministration) {
		Optional<CompanyAdministration> optional = CompanyAdministrationRepo.findById(companyAdministration.getId());

		if (optional.isPresent()) {
			CompanyAdministration company = optional.get();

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

//	-------------------Manage Bank Account-------------------- 
//	Arjun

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

//	---------------------Add Branch----------------- Arjun

	public AddBranch saveBranch(AddBranch addbranch) {
		if (addBranchRepo.existsByBranchCode(addbranch.getBranchCode())) {
			throw new RuntimeException("Branch Code already exists");
		}

		return addBranchRepo.save(addbranch);
	}

	public List<AddBranch> getAllBranches() {
		return addBranchRepo.findAll();
	}

	public Optional<AddBranch> findBranchDataById(Long id) {
		return addBranchRepo.findById(id);
	}

	public AddBranch updateBranch(AddBranch addbranch) {

		AddBranch existing = addBranchRepo.findById(addbranch.getId())
				.orElseThrow(() -> new RuntimeException("Branch not found"));

		existing.setBranchCode(addbranch.getBranchCode());
		existing.setBranchName(addbranch.getBranchName());
		existing.setAddress(addbranch.getAddress());
		existing.setBranchAccountType(addbranch.getBranchAccountType());
		existing.setBranchOpeningDate(addbranch.getBranchOpeningDate());
		existing.setStatus(addbranch.getStatus());
		existing.setPin(addbranch.getPin());
		existing.setState(addbranch.getState());
		existing.setContactPerson(addbranch.getContactPerson());
		existing.setContactNo(addbranch.getContactNo());
		existing.setIfscCode(addbranch.getIfscCode());
		existing.setBalance(addbranch.getBalance());

		return addBranchRepo.save(existing);
	}

	public boolean deleteBranchModule(Long id) {
		if (addBranchRepo.existsById(id)) {
			addBranchRepo.deleteById(id);
			return true;
		}
		return false;
	}

	public Optional<ManageBank> findBankAccountByBankId(String bankId) {
		return manageBankRepo.findByBankId(bankId);
	}

//	------------------Add New Taluka---------------------------

	public AddNewTaluka saveNewTaluka(AddNewTaluka addNewTaluka) {
		return addNewTalukaRepo.save(addNewTaluka);
	}

	public List<AddNewTaluka> getAllTaluka() {
		return addNewTalukaRepo.findAll();
	}

	public boolean deleteTaluka(Long id) {
		if (addNewTalukaRepo.existsById(id)) {
			addNewTalukaRepo.deleteById(id);
			return true;
		}
		return false;
	}

	public Optional<AddNewTaluka> findTalukaById(Long id) {
		// TODO Auto-generated method stub
		return addNewTalukaRepo.findById(id);
	}

	public AddNewTaluka updateNewTaluka(AddNewTaluka addNewTaluka) {
		AddNewTaluka existingTaluka = addNewTalukaRepo.findById(addNewTaluka.getId())
				.orElseThrow(() -> new RuntimeException("Taluka Not Found"));

		existingTaluka.setState(addNewTaluka.getState());
		existingTaluka.setDistrict(addNewTaluka.getDistrict());
		existingTaluka.setTaluka(addNewTaluka.getTaluka());

		return addNewTalukaRepo.save(existingTaluka);
	}

//	------------------ Add Ralation--------------------------

//	save Relation Arjun
	public AddRelation saveNewRelation(AddRelation addRelation) {
		return addRelationRepo.save(addRelation);
	}

//	Get All Relation Arjun
	public List<AddRelation> getAllRelation() {
		return addRelationRepo.findAll();
	}

//	GetById Relation Arjun
	public Optional<AddRelation> getRelation(Long id) {
		return addRelationRepo.findById(id);
	}

//	Update Relation Arjun
	public AddRelation updateRelation(AddRelation addRelation) {
		AddRelation existingRelation = addRelationRepo.findById(addRelation.getId())
				.orElseThrow(() -> new RuntimeException("Relation Not Found"));

		existingRelation.setRelationName(addRelation.getRelationName());

		return addRelationRepo.save(existingRelation);
	}

//	Delete Realtion Arjun
	public boolean deleteRelation(Long id) {
		// TODO Auto-generated method stub
		if (addRelationRepo.existsById(id)) {
			addRelationRepo.deleteById(id);
			return true;
		}
		return false;
	}

//	--------------------Add Category-----------------------

//	Save Category Arjun
	public Category saveNewCategory(Category category) {
		return categoryRepo.save(category);
	}

//	Get All Category Arjun
	public List<Category> findAllCategory() {
		return categoryRepo.findAll();
	}

//	Get By Id Category
	public Optional<Category> getCategory(Long id) {
		return categoryRepo.findById(id);
	}

//	Update Category
	public Category updateCategory(Category category) {
		Category existingCategory = categoryRepo.findById(category.getId())
				.orElseThrow(() -> new RuntimeException("Category Not Found"));

		existingCategory.setCategoryName(category.getCategoryName());
		existingCategory.setCastName(category.getCastName());

		return categoryRepo.save(existingCategory);
	}

	public boolean deleteCategory(Long id) {
		if (categoryRepo.existsById(id)) {
			categoryRepo.deleteById(id);
			return true;
		}
		return false;
	}

//	-----------------Exicutive/Founder------------------

//	Save And Update Executive Founder
	public ApiResponse<ExecutiveFounder> saveOrUpdateExecutiveFounder(ExecutiveFounderDto executiveFounderDto,
			MultipartFile photo, MultipartFile signature) {

		try {
			ExecutiveFounder executiveFounder;
			boolean isUpdate = false;

			if (executiveFounderDto.getId() != null) {
				executiveFounder = executiveFounderRepo.findById(executiveFounderDto.getId())
						.orElse(new ExecutiveFounder());

				if (executiveFounder.getId() != null) {
					isUpdate = true;
				}
			} else {
				executiveFounder = new ExecutiveFounder();
			}

//			-----------Data Enetity------------
			executiveFounder.setType(executiveFounderDto.getType());
			executiveFounder.setBranchName(executiveFounderDto.getBranchName());
			executiveFounder.setPrefix(executiveFounderDto.getPrefix());
			executiveFounder.setFullName(executiveFounderDto.getFullName());
			executiveFounder.setDob(executiveFounderDto.getDob());
			executiveFounder.setFounderNo(executiveFounderDto.getFounderNo());
			executiveFounder.setAppointmentDate(executiveFounderDto.getAppointmentDate());
			executiveFounder.setRelativeName(executiveFounderDto.getRelativeName());
			executiveFounder.setAddress(executiveFounderDto.getAddress());
			executiveFounder.setState(executiveFounderDto.getState());
			executiveFounder.setDistrict(executiveFounderDto.getDistrict());
			executiveFounder.setPin(executiveFounderDto.getPin());
			executiveFounder.setAadharNo(executiveFounderDto.getAadharNo());
			executiveFounder.setPanNo(executiveFounderDto.getPanNo());
			executiveFounder.setMobileNo(executiveFounderDto.getMobileNo());
			executiveFounder.setEmailId(executiveFounderDto.getEmailId());
			executiveFounder.setFaceValue(executiveFounderDto.getFaceValue());
			executiveFounder.setShareAmount(executiveFounderDto.getShareAmount());
			executiveFounder.setNoOfShare(executiveFounderDto.getNoOfShare());
			executiveFounder.setPaymentMode(executiveFounderDto.getPaymentMode());
			executiveFounder.setChequeDate(executiveFounderDto.getChequeDate());
			executiveFounder.setChequeNo(executiveFounderDto.getChequeNo());
			executiveFounder.setDeposite(executiveFounderDto.getDeposite());
			executiveFounder.setReferenceNo(executiveFounderDto.getReferenceNo());

//			----------Photo Uploaded------------
			if (photo != null && !photo.isEmpty()) {

				String photoName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();
				Path photoPath = Paths.get("uploads/photos/" + photoName);

				Files.createDirectories(photoPath.getParent());
				Files.write(photoPath, photo.getBytes());

				executiveFounder.setPhoto(photoName);
			}
//			------------Signature Uploaded------------
			if (signature != null && !signature.isEmpty()) {
				String signName = System.currentTimeMillis() + "_" + signature.getOriginalFilename();
				Path signPath = Paths.get("uploads/signature/" + signName);

				Files.createDirectories(signPath.getParent());
				Files.write(signPath, signature.getBytes());

				executiveFounder.setSignature(signName);
			}

//			------------Save Data------------
			ExecutiveFounder saved = executiveFounderRepo.save(executiveFounder);

			String message = isUpdate ? "Executive Founder Updated Successfully"
					: "Executive Founder Saved Successfully";

			HttpStatus status = isUpdate ? HttpStatus.OK : HttpStatus.CREATED;

			return ApiResponse.success(status, message, saved);

		} catch (Exception e) {
			e.printStackTrace();
			return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR,
					"Failed to Save/Update Executive Founder: " + e.getMessage());
		}
	}

	
	
	public List<ExecutiveFounder> findAllExecutiveFounder() {
		return executiveFounderRepo.findAll();
	}

	public Optional<ExecutiveFounder> getExecutiveFounder(Long id) {
		return executiveFounderRepo.findById(id);
	}
}
