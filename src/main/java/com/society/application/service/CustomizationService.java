package com.society.application.service;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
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
		List<CompanyAdministration> list = CompanyAdministrationRepo.findAll();
		for (CompanyAdministration company : list) {
			if (company.getLogo() != null && company.getLogo().length > 0) {
				company.setFrontEndPhoto(Base64.getEncoder().encodeToString(company.getLogo()));
			}
			if (company.getSignature() != null && company.getSignature().length > 0) {
				company.setFrontEndSignature(Base64.getEncoder().encodeToString(company.getSignature()));
			}
		}
		return list;
	}

	public int updateCompanyAdministration(CompanyAdministration companyAdministration) {
		CompanyAdministration company = null;
		if (companyAdministration.getId() > 0) {
			Optional<CompanyAdministration> optional = CompanyAdministrationRepo.findById(companyAdministration.getId());
			if (optional.isPresent()) {
				company = optional.get();
			}
		}
		if (company == null) {
			List<CompanyAdministration> existingList = CompanyAdministrationRepo.findAll();
			company = existingList.isEmpty() ? new CompanyAdministration() : existingList.get(0);
		}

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
		if (companyAdministration.getCreatedBy() != null) {
			company.setCreatedBy(companyAdministration.getCreatedBy());
		}

		if (companyAdministration.getLogo() != null && companyAdministration.getLogo().length > 0) {
			company.setLogo(companyAdministration.getLogo());
		} else if (companyAdministration.getFrontEndPhoto() != null && !companyAdministration.getFrontEndPhoto().trim().isEmpty()) {
			String rawLogo = companyAdministration.getFrontEndPhoto().trim();
			int commaIdx = rawLogo.indexOf(',');
			if (commaIdx >= 0) {
				rawLogo = rawLogo.substring(commaIdx + 1);
			}
			company.setLogo(Base64.getDecoder().decode(rawLogo));
		}

		if (companyAdministration.getSignature() != null && companyAdministration.getSignature().length > 0) {
			company.setSignature(companyAdministration.getSignature());
		} else if (companyAdministration.getFrontEndSignature() != null && !companyAdministration.getFrontEndSignature().trim().isEmpty()) {
			String rawSig = companyAdministration.getFrontEndSignature().trim();
			int commaIdx = rawSig.indexOf(',');
			if (commaIdx >= 0) {
				rawSig = rawSig.substring(commaIdx + 1);
			}
			company.setSignature(Base64.getDecoder().decode(rawSig));
		}

		CompanyAdministrationRepo.save(company);
		return 1;
	}

//   --------------------FinancialYear---------------------

	public FinancialYear saveFinancialYear(FinancialYear financialYear) {
		validateFinancialYear(financialYear);
		String fyName = financialYear.getFyName().trim();
		financialYear.setFyName(fyName);

		List<FinancialYear> existingAll = financialYearRepo.findAll();
		for (FinancialYear item : existingAll) {
			if (item.getFyName() != null && item.getFyName().trim().equalsIgnoreCase(fyName)) {
				if (financialYear.getId() == null || !item.getId().equals(financialYear.getId())) {
					throw new IllegalArgumentException("Financial Year " + fyName + " already exists.");
				}
			}
		}

		if (financialYear.getId() != null) {
			FinancialYear existing = financialYearRepo.findById(financialYear.getId()).orElseThrow(
					() -> new RuntimeException("Financial Year not found with ID: " + financialYear.getId()));

			existing.setFyName(fyName);
			existing.setfDate(financialYear.getfDate().trim());
			existing.settDate(financialYear.gettDate().trim());

			return financialYearRepo.save(existing);
		} else {
			financialYear.setfDate(financialYear.getfDate().trim());
			financialYear.settDate(financialYear.gettDate().trim());
			return financialYearRepo.save(financialYear);
		}
	}

	private void validateFinancialYear(FinancialYear financialYear) {
		if (financialYear == null) {
			throw new IllegalArgumentException("Financial year payload is required.");
		}
		String fyName = financialYear.getFyName() != null ? financialYear.getFyName().trim() : "";
		if (!fyName.matches("^\\d{4}-\\d{4}$")) {
			throw new IllegalArgumentException("Financial Year Name must be in YYYY-YYYY format (e.g., 2021-2022).");
		}
		String[] parts = fyName.split("-");
		int startYear = Integer.parseInt(parts[0]);
		int endYear = Integer.parseInt(parts[1]);
		if (endYear - startYear != 1) {
			throw new IllegalArgumentException(
					"Financial year must have a 1-year gap (e.g., 2021-2022, 2022-2023), not " + fyName + ".");
		}

		String fDateStr = financialYear.getfDate() != null ? financialYear.getfDate().trim() : "";
		String tDateStr = financialYear.gettDate() != null ? financialYear.gettDate().trim() : "";
		if (fDateStr.isEmpty() || tDateStr.isEmpty()) {
			throw new IllegalArgumentException("Both From Date and To Date are required.");
		}

		LocalDate fDate;
		LocalDate tDate;
		try {
			fDate = LocalDate.parse(fDateStr);
			tDate = LocalDate.parse(tDateStr);
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid date format. Expected YYYY-MM-DD.");
		}

		if (!tDate.isAfter(fDate)) {
			throw new IllegalArgumentException("To Date must be after From Date.");
		}
		if (tDate.getYear() - fDate.getYear() != 1) {
			throw new IllegalArgumentException(
					"From Date and To Date must have a 1-year gap (e.g., 2021-04-01 to 2022-03-31).");
		}
		if (ChronoUnit.DAYS.between(fDate, tDate) > 366) {
			throw new IllegalArgumentException("Financial year date range cannot exceed 1 year.");
		}
		if (fDate.getYear() != startYear || tDate.getYear() != endYear) {
			throw new IllegalArgumentException(
					"From Date and To Date years must match Financial Year " + startYear + "-" + endYear + ".");
		}
	}

	public List<FinancialYear> getAllFinancialYearDetails() {
		List<FinancialYear> list = financialYearRepo.findAll();
		list.sort((a, b) -> {
			int aStart = extractFyYear(a != null ? a.getFyName() : null, 0);
			int bStart = extractFyYear(b != null ? b.getFyName() : null, 0);
			if (bStart != aStart) {
				return Integer.compare(bStart, aStart);
			}
			int aEnd = extractFyYear(a != null ? a.getFyName() : null, 1);
			int bEnd = extractFyYear(b != null ? b.getFyName() : null, 1);
			if (bEnd != aEnd) {
				return Integer.compare(bEnd, aEnd);
			}
			long aId = (a != null && a.getId() != null) ? a.getId() : 0L;
			long bId = (b != null && b.getId() != null) ? b.getId() : 0L;
			return Long.compare(bId, aId);
		});
		return list;
	}

	private int extractFyYear(String fyName, int partIndex) {
		if (fyName == null) {
			return Integer.MIN_VALUE;
		}
		String[] parts = fyName.trim().split("-");
		if (parts.length <= partIndex) {
			return Integer.MIN_VALUE;
		}
		try {
			return Integer.parseInt(parts[partIndex].trim());
		} catch (NumberFormatException e) {
			return Integer.MIN_VALUE;
		}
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
		if (manageBank == null) {
			throw new IllegalArgumentException("Bank details payload is required.");
		}
		String bankName = manageBank.getBankName() != null ? manageBank.getBankName().trim() : "";
		String accountNo = manageBank.getAccountNo() != null ? manageBank.getAccountNo().trim() : "";
		String mobileNo = manageBank.getMobileNo() != null ? manageBank.getMobileNo().trim() : "";
		String address = manageBank.getAddress() != null ? manageBank.getAddress().trim() : "";
		String openingDate = manageBank.getOpeningDate() != null ? manageBank.getOpeningDate().trim() : "";
		String ifscCode = manageBank.getIfscCode() != null ? manageBank.getIfscCode().trim().toUpperCase() : "";
		String branchName = manageBank.getBranchName() != null ? manageBank.getBranchName().trim() : "";

		if (bankName.isEmpty()) {
			throw new IllegalArgumentException("Bank name is required.");
		}
		if (!accountNo.matches("^[0-9]{9,18}$")) {
			throw new IllegalArgumentException("Account number must be 9 to 18 digits.");
		}
		if (!mobileNo.matches("^[6-9][0-9]{9}$")) {
			throw new IllegalArgumentException("Valid 10-digit mobile number is required.");
		}
		if (address.length() < 3) {
			throw new IllegalArgumentException("Valid address is required.");
		}
		if (openingDate.isEmpty()) {
			throw new IllegalArgumentException("Opening date is required.");
		}

		BigDecimal openBal = parseNonNegativeAmount(manageBank.getOpeningBalance(), "Opening balance");
		BigDecimal curBal = (manageBank.getCurrentBalance() != null && !manageBank.getCurrentBalance().trim().isEmpty())
				? parseNonNegativeAmount(manageBank.getCurrentBalance(), "Current balance")
				: openBal;

		for (ManageBank other : manageBankRepo.findAll()) {
			if (other.getAccountNo() != null && other.getAccountNo().trim().equalsIgnoreCase(accountNo)) {
				if (manageBank.getId() == null || !other.getId().equals(manageBank.getId())) {
					throw new IllegalArgumentException("Bank Account No " + accountNo + " already exists.");
				}
			}
		}

		if (manageBank.getId() != null) {
			ManageBank existing = manageBankRepo.findById(manageBank.getId())
					.orElseThrow(() -> new IllegalArgumentException("Bank not found with ID: " + manageBank.getId()));

			String resolvedBankId = (manageBank.getBankId() != null && !manageBank.getBankId().trim().isEmpty())
					? manageBank.getBankId().trim()
					: existing.getBankId();
			existing.setBankId(resolvedBankId);
			existing.setBankName(bankName);
			existing.setAccountNo(accountNo);
			existing.setIfscCode(ifscCode);
			existing.setBranchName(branchName);
			existing.setMobileNo(mobileNo);
			existing.setAddress(address);
			existing.setOpeningDate(openingDate);
			existing.setOpeningBalance(openBal.toPlainString());
			existing.setCurrentBalance(curBal.toPlainString());

			return manageBankRepo.save(existing);
		} else {
			String resolvedBankId = (manageBank.getBankId() != null && !manageBank.getBankId().trim().isEmpty())
					? manageBank.getBankId().trim()
					: ("BK000" + (manageBankRepo.getMaxId() + 1));
			manageBank.setBankId(resolvedBankId);
			manageBank.setBankName(bankName);
			manageBank.setAccountNo(accountNo);
			manageBank.setIfscCode(ifscCode);
			manageBank.setBranchName(branchName);
			manageBank.setMobileNo(mobileNo);
			manageBank.setAddress(address);
			manageBank.setOpeningDate(openingDate);
			manageBank.setOpeningBalance(openBal.toPlainString());
			manageBank.setCurrentBalance(curBal.toPlainString());
			return manageBankRepo.save(manageBank);
		}
	}

	private BigDecimal parseNonNegativeAmount(String raw, String fieldLabel) {
		if (raw == null || raw.trim().isEmpty()) {
			throw new IllegalArgumentException(fieldLabel + " is required.");
		}
		try {
			BigDecimal val = new BigDecimal(raw.trim()).setScale(2, RoundingMode.HALF_UP);
			if (val.compareTo(BigDecimal.ZERO) < 0) {
				throw new IllegalArgumentException(fieldLabel + " cannot be negative.");
			}
			return val;
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException(fieldLabel + " must be a valid number.");
		}
	}

	private BigDecimal parsePositiveAmount(String raw, String fieldLabel) {
		BigDecimal val = parseNonNegativeAmount(raw, fieldLabel);
		if (val.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException(fieldLabel + " must be greater than zero.");
		}
		return val;
	}

	private ManageBank normalizeBankBalances(ManageBank bank) {
		if (bank != null && (bank.getCurrentBalance() == null || bank.getCurrentBalance().trim().isEmpty())) {
			bank.setCurrentBalance(bank.getOpeningBalance() != null ? bank.getOpeningBalance() : "0.00");
		}
		return bank;
	}

	public List<ManageBank> getAllBankAccount() {
		List<ManageBank> list = manageBankRepo.findAll();
		for (ManageBank bank : list) {
			normalizeBankBalances(bank);
		}
		return list;
	}

	public Optional<ManageBank> findBankAccountById(Long id) {
		Optional<ManageBank> bankOpt = manageBankRepo.findById(id);
		bankOpt.ifPresent(this::normalizeBankBalances);
		return bankOpt;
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
		ManageBank linkedBank = validateAndEnrichBranch(addbranch, false);
		addbranch.setBankId(linkedBank.getBankId());
		addbranch.setBankName(linkedBank.getBankName());
		addbranch.setBankAccoununtNo(linkedBank.getAccountNo());
		if ((addbranch.getIfscCode() == null || addbranch.getIfscCode().trim().isEmpty())
				&& linkedBank.getIfscCode() != null && !linkedBank.getIfscCode().trim().isEmpty()) {
			addbranch.setIfscCode(linkedBank.getIfscCode().trim().toUpperCase());
		}
		AddBranch saved = addBranchRepo.save(addbranch);
		saved.setBankCurrentBalance(resolveBankCurrentBalance(linkedBank));
		return saved;
	}

	public List<AddBranch> getAllBranches() {
		List<AddBranch> branches = addBranchRepo.findAll();
		Map<String, ManageBank> bankByBankId = new HashMap<>();
		for (ManageBank bank : manageBankRepo.findAll()) {
			normalizeBankBalances(bank);
			if (bank.getBankId() != null) {
				bankByBankId.put(bank.getBankId().trim().toUpperCase(), bank);
			}
		}
		for (AddBranch branch : branches) {
			attachLinkedBankInfo(branch, bankByBankId);
		}
		return branches;
	}

	public Optional<AddBranch> findBranchDataById(Long id) {
		Optional<AddBranch> branchOpt = addBranchRepo.findById(id);
		if (branchOpt.isPresent()) {
			AddBranch branch = branchOpt.get();
			if (branch.getBankId() != null && !branch.getBankId().trim().isEmpty()) {
				findBankAccountByBankId(branch.getBankId().trim()).ifPresent(bank -> {
					branch.setBankCurrentBalance(resolveBankCurrentBalance(bank));
					if (branch.getBankName() == null || branch.getBankName().trim().isEmpty()) {
						branch.setBankName(bank.getBankName());
					}
					if (branch.getBankAccoununtNo() == null || branch.getBankAccoununtNo().trim().isEmpty()) {
						branch.setBankAccoununtNo(bank.getAccountNo());
					}
				});
			}
		}
		return branchOpt;
	}

	public AddBranch updateBranch(AddBranch addbranch) {
		AddBranch existing = addBranchRepo.findById(addbranch.getId())
				.orElseThrow(() -> new IllegalArgumentException("Branch not found with ID: " + addbranch.getId()));

		ManageBank linkedBank = validateAndEnrichBranch(addbranch, true);

		existing.setBankId(linkedBank.getBankId());
		existing.setBankName(linkedBank.getBankName());
		existing.setBankAccoununtNo(linkedBank.getAccountNo());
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

		AddBranch saved = addBranchRepo.save(existing);
		saved.setBankCurrentBalance(resolveBankCurrentBalance(linkedBank));
		return saved;
	}

	private ManageBank validateAndEnrichBranch(AddBranch branch, boolean isUpdate) {
		if (branch == null) {
			throw new IllegalArgumentException("Branch payload is required.");
		}
		String bankId = branch.getBankId() != null ? branch.getBankId().trim() : "";
		if (bankId.isEmpty()) {
			throw new IllegalArgumentException("Please select a Bank ID to connect this branch.");
		}
		ManageBank linkedBank = findBankAccountByBankId(bankId)
				.orElseThrow(() -> new IllegalArgumentException("Selected Bank ID not found: " + bankId));

		String branchCode = branch.getBranchCode() != null ? branch.getBranchCode().trim().toUpperCase() : "";
		String branchName = branch.getBranchName() != null ? branch.getBranchName().trim().toUpperCase() : "";
		String address = branch.getAddress() != null ? branch.getAddress().trim().toUpperCase() : "";
		String accountType = branch.getBranchAccountType() != null ? branch.getBranchAccountType().trim() : "";
		String openingDate = branch.getBranchOpeningDate() != null ? branch.getBranchOpeningDate().trim() : "";
		String status = branch.getStatus() != null ? branch.getStatus().trim() : "";
		String pin = branch.getPin() != null ? branch.getPin().trim() : "";
		String state = branch.getState() != null ? branch.getState().trim() : "";
		String contactPerson = branch.getContactPerson() != null ? branch.getContactPerson().trim().toUpperCase() : "";
		String contactNo = branch.getContactNo() != null ? branch.getContactNo().trim() : "";
		String ifscCode = branch.getIfscCode() != null ? branch.getIfscCode().trim().toUpperCase() : "";

		if (!branchCode.matches("^[A-Za-z0-9]{1,10}$")) {
			throw new IllegalArgumentException("Branch code must be 1 to 10 alphanumeric characters.");
		}
		if (branchName.isEmpty()) {
			throw new IllegalArgumentException("Branch name is required.");
		}
		if (address.isEmpty()) {
			throw new IllegalArgumentException("Branch address is required.");
		}
		if (accountType.isEmpty()) {
			throw new IllegalArgumentException("Branch account type is required.");
		}
		if (openingDate.isEmpty()) {
			throw new IllegalArgumentException("Branch opening date is required.");
		}
		if (status.isEmpty()) {
			throw new IllegalArgumentException("Branch status is required.");
		}
		if (!pin.matches("^[0-9]{6}$")) {
			throw new IllegalArgumentException("PIN code must be 6 digits.");
		}
		if (state.isEmpty()) {
			throw new IllegalArgumentException("State is required.");
		}
		if (contactPerson.isEmpty()) {
			throw new IllegalArgumentException("Contact person is required.");
		}
		if (!contactNo.matches("^[6-9][0-9]{9}$")) {
			throw new IllegalArgumentException("Contact number must be a valid 10-digit mobile number.");
		}
		if (!ifscCode.isEmpty() && !ifscCode.matches("^[A-Z]{4}0[A-Z0-9]{6}$")) {
			throw new IllegalArgumentException("Invalid IFSC code format (e.g. HDFC0001234).");
		}
		BigDecimal bal = parseNonNegativeAmount(branch.getBalance(), "Branch balance");

		for (AddBranch other : addBranchRepo.findAll()) {
			if (other.getBranchCode() != null && other.getBranchCode().trim().equalsIgnoreCase(branchCode)) {
				if (!isUpdate || !other.getId().equals(branch.getId())) {
					throw new IllegalArgumentException("Branch Code " + branchCode + " already exists.");
				}
			}
		}

		branch.setBranchCode(branchCode);
		branch.setBranchName(branchName);
		branch.setAddress(address);
		branch.setBranchAccountType(accountType);
		branch.setBranchOpeningDate(openingDate);
		branch.setStatus(status);
		branch.setPin(pin);
		branch.setState(state);
		branch.setContactPerson(contactPerson);
		branch.setContactNo(contactNo);
		branch.setIfscCode(ifscCode);
		branch.setBalance(bal.toPlainString());
		return linkedBank;
	}

	private String resolveBankCurrentBalance(ManageBank bank) {
		if (bank == null) {
			return "0.00";
		}
		normalizeBankBalances(bank);
		return bank.getCurrentBalance() != null ? bank.getCurrentBalance() : "0.00";
	}

	private void attachLinkedBankInfo(AddBranch branch, Map<String, ManageBank> bankByBankId) {
		if (branch == null || branch.getBankId() == null) {
			return;
		}
		ManageBank bank = bankByBankId.get(branch.getBankId().trim().toUpperCase());
		if (bank != null) {
			branch.setBankCurrentBalance(resolveBankCurrentBalance(bank));
			if (branch.getBankName() == null || branch.getBankName().trim().isEmpty()) {
				branch.setBankName(bank.getBankName());
			}
			if (branch.getBankAccoununtNo() == null || branch.getBankAccoununtNo().trim().isEmpty()) {
				branch.setBankAccoununtNo(bank.getAccountNo());
			}
		}
	}

	public boolean deleteBranchModule(Long id) {
		if (addBranchRepo.existsById(id)) {
			addBranchRepo.deleteById(id);
			return true;
		}
		return false;
	}

	public Optional<ManageBank> findBankAccountByBankId(String bankId) {
		Optional<ManageBank> bankOpt = manageBankRepo.findByBankId(bankId);
		bankOpt.ifPresent(this::normalizeBankBalances);
		return bankOpt;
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

	private static final long MAX_EXECUTIVE_IMAGE_BYTES = 2L * 1024L * 1024L;
	private static final List<String> ALLOWED_EXECUTIVE_IMAGE_EXTS = Arrays.asList("jpg", "jpeg", "png", "webp");
	private static final List<String> ALLOWED_EXECUTIVE_IMAGE_MIMES = Arrays.asList("image/jpeg", "image/jpg",
			"image/png", "image/webp");

	private String trimUpper(String value) {
		return value != null ? value.trim().toUpperCase(Locale.ENGLISH) : "";
	}

	private String trimSafe(String value) {
		return value != null ? value.trim() : "";
	}

	private LocalDate parseRequiredIsoDate(String raw, String label) {
		String val = trimSafe(raw);
		if (val.isEmpty()) {
			throw new IllegalArgumentException(label + " is required.");
		}
		try {
			return LocalDate.parse(val);
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Invalid " + label + " format (expected YYYY-MM-DD).");
		}
	}

	private boolean isValidExecutiveImageSignature(byte[] bytes, String ext) {
		if (bytes == null || bytes.length < 12) {
			return false;
		}
		if ("jpg".equals(ext) || "jpeg".equals(ext)) {
			return (bytes[0] & 0xFF) == 0xFF && (bytes[1] & 0xFF) == 0xD8 && (bytes[2] & 0xFF) == 0xFF;
		}
		if ("png".equals(ext)) {
			return (bytes[0] & 0xFF) == 0x89 && (bytes[1] & 0xFF) == 0x50 && (bytes[2] & 0xFF) == 0x4E
					&& (bytes[3] & 0xFF) == 0x47 && (bytes[4] & 0xFF) == 0x0D && (bytes[5] & 0xFF) == 0x0A
					&& (bytes[6] & 0xFF) == 0x1A && (bytes[7] & 0xFF) == 0x0A;
		}
		if ("webp".equals(ext)) {
			return bytes[0] == 'R' && bytes[1] == 'I' && bytes[2] == 'F' && bytes[3] == 'F'
					&& bytes[8] == 'W' && bytes[9] == 'E' && bytes[10] == 'B' && bytes[11] == 'P';
		}
		return false;
	}

	private String validateAndSanitizeImage(MultipartFile file, String label) {
		if (file == null || file.isEmpty() || file.getSize() <= 0) {
			throw new IllegalArgumentException(label + " image is required.");
		}
		if (file.getSize() > MAX_EXECUTIVE_IMAGE_BYTES) {
			throw new IllegalArgumentException(label + " image size must not exceed 2 MB.");
		}

		String originalName = file.getOriginalFilename() != null
				? Paths.get(file.getOriginalFilename()).getFileName().toString().trim()
				: "";
		int dotIdx = originalName.lastIndexOf('.');
		String ext = (dotIdx >= 0 && dotIdx < originalName.length() - 1)
				? originalName.substring(dotIdx + 1).toLowerCase(Locale.ENGLISH)
				: "";
		if (!ALLOWED_EXECUTIVE_IMAGE_EXTS.contains(ext)) {
			throw new IllegalArgumentException(label + " must be a JPG, JPEG, PNG, or WEBP image.");
		}

		String contentType = file.getContentType() != null ? file.getContentType().toLowerCase(Locale.ENGLISH) : "";
		if (!contentType.isEmpty() && !ALLOWED_EXECUTIVE_IMAGE_MIMES.contains(contentType)) {
			throw new IllegalArgumentException(label + " has invalid image MIME type.");
		}

		try {
			byte[] bytes = file.getBytes();
			if (!isValidExecutiveImageSignature(bytes, ext)) {
				throw new IllegalArgumentException(label + " file content is not a valid JPG, PNG, or WEBP image.");
			}
		} catch (IllegalArgumentException e) {
			throw e;
		} catch (Exception e) {
			throw new IllegalArgumentException("Failed to read " + label + " image file.");
		}

		String safeBase = originalName.replaceAll("[^A-Za-z0-9._-]", "_");
		return System.currentTimeMillis() + "_" + safeBase;
	}

//	Save And Update Executive Founder
	public ApiResponse<ExecutiveFounder> saveOrUpdateExecutiveFounder(ExecutiveFounderDto executiveFounderDto,
			MultipartFile photo, MultipartFile signature) {

		try {
			if (executiveFounderDto == null) {
				return ApiResponse.error(HttpStatus.BAD_REQUEST, "Executive Founder details are required.");
			}

			ExecutiveFounder executiveFounder;
			boolean isUpdate = false;

			if (executiveFounderDto.getId() != null) {
				executiveFounder = executiveFounderRepo.findById(executiveFounderDto.getId())
						.orElseThrow(() -> new IllegalArgumentException(
								"Executive Founder not found with ID: " + executiveFounderDto.getId()));
				isUpdate = true;
			} else {
				executiveFounder = new ExecutiveFounder();
			}

			String type = trimSafe(executiveFounderDto.getType());
			if (!"Founder".equalsIgnoreCase(type) && !"CoFounder".equalsIgnoreCase(type)) {
				throw new IllegalArgumentException("Type must be Founder or CoFounder.");
			}
			type = "Founder".equalsIgnoreCase(type) ? "Founder" : "CoFounder";

			String branchName = trimSafe(executiveFounderDto.getBranchName());
			if (branchName.isEmpty()) {
				throw new IllegalArgumentException("Branch Name is required.");
			}

			String prefix = trimSafe(executiveFounderDto.getPrefix());
			if (prefix.isEmpty()) {
				throw new IllegalArgumentException("Prefix is required.");
			}

			String fullName = trimUpper(executiveFounderDto.getFullName());
			if (!fullName.matches("^[A-Za-z][A-Za-z.\\s]{1,99}$")) {
				throw new IllegalArgumentException("Valid Full Name is required (letters and spaces only).");
			}

			LocalDate today = LocalDate.now();
			LocalDate dobDate = parseRequiredIsoDate(executiveFounderDto.getDob(), "Date of Birth");
			if (!dobDate.isBefore(today)) {
				throw new IllegalArgumentException("Date of Birth must be in the past.");
			}
			int ageYears = Period.between(dobDate, today).getYears();
			if (ageYears < 18 || ageYears > 120) {
				throw new IllegalArgumentException("Executive/Founder age must be between 18 and 120 years.");
			}

			String founderNo = trimUpper(executiveFounderDto.getFounderNo());
			if (!founderNo.matches("^[A-Za-z0-9\\/-]{3,20}$")) {
				throw new IllegalArgumentException("Valid Founder / DIN / Promoter No (3-20 chars) is required.");
			}

			LocalDate appointmentDate = parseRequiredIsoDate(executiveFounderDto.getAppointmentDate(),
					"Appointment Date");
			if (appointmentDate.isAfter(today)) {
				throw new IllegalArgumentException("Appointment Date cannot be in the future.");
			}
			if (!appointmentDate.isAfter(dobDate)) {
				throw new IllegalArgumentException("Appointment Date must be after Date of Birth.");
			}
			if (Period.between(dobDate, appointmentDate).getYears() < 18) {
				throw new IllegalArgumentException("Age at Appointment Date must be at least 18 years.");
			}

			String relativeName = trimUpper(executiveFounderDto.getRelativeName());
			if (!relativeName.matches("^[A-Za-z][A-Za-z.\\s]{1,99}$")) {
				throw new IllegalArgumentException("Valid Relative Name is required (letters and spaces only).");
			}

			String address = trimUpper(executiveFounderDto.getAddress());
			if (address.length() < 5) {
				throw new IllegalArgumentException("Address is required (minimum 5 characters).");
			}

			String state = trimUpper(executiveFounderDto.getState());
			if (!state.matches("^[A-Za-z\\s]{2,50}$")) {
				throw new IllegalArgumentException("Valid State is required (letters only).");
			}

			String district = trimUpper(executiveFounderDto.getDistrict());
			if (!district.matches("^[A-Za-z\\s]{2,50}$")) {
				throw new IllegalArgumentException("Valid District is required (letters only).");
			}

			String pin = trimSafe(executiveFounderDto.getPin());
			if (!pin.matches("^[1-9][0-9]{5}$")) {
				throw new IllegalArgumentException("Valid 6-digit PIN Code is required.");
			}

			String aadharNo = trimSafe(executiveFounderDto.getAadharNo());
			if (!aadharNo.matches("^[2-9][0-9]{11}$") || aadharNo.matches("(\\d)\\1{11}")) {
				throw new IllegalArgumentException("Valid 12-digit Aadhar No is required (must start with 2-9).");
			}

			String panNo = trimUpper(executiveFounderDto.getPanNo());
			if (!panNo.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}$")) {
				throw new IllegalArgumentException("Valid PAN No is required (e.g. ABCDE1234F).");
			}

			String mobileNo = trimSafe(executiveFounderDto.getMobileNo());
			if (!mobileNo.matches("^[6-9][0-9]{9}$")) {
				throw new IllegalArgumentException("Valid 10-digit Mobile No is required.");
			}

			String emailId = trimSafe(executiveFounderDto.getEmailId()).toLowerCase(Locale.ENGLISH);
			if (!emailId.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
				throw new IllegalArgumentException("Valid Email ID is required.");
			}

			BigDecimal faceValue = parsePositiveAmount(executiveFounderDto.getFaceValue(), "Face Value");
			BigDecimal shareAmount = parsePositiveAmount(executiveFounderDto.getShareAmount(), "Share Amount");
			if (shareAmount.compareTo(faceValue) < 0) {
				throw new IllegalArgumentException("Share Amount cannot be less than Face Value.");
			}
			BigDecimal computedShares = shareAmount.divide(faceValue, 2, RoundingMode.HALF_UP).stripTrailingZeros();
			if (computedShares.compareTo(BigDecimal.ONE) < 0) {
				throw new IllegalArgumentException("No. of Share must be at least 1.");
			}

			String paymentMode = trimSafe(executiveFounderDto.getPaymentMode());
			String normalizedPayMode;
			if ("Cash".equalsIgnoreCase(paymentMode)) {
				normalizedPayMode = "Cash";
			} else if ("Cheque".equalsIgnoreCase(paymentMode)) {
				normalizedPayMode = "Cheque";
			} else if ("Online".equalsIgnoreCase(paymentMode)) {
				normalizedPayMode = "Online";
			} else if ("NEFT".equalsIgnoreCase(paymentMode)) {
				normalizedPayMode = "NEFT";
			} else {
				throw new IllegalArgumentException("Payment Mode must be Cash, Cheque, Online, or NEFT.");
			}

			String chequeNo = trimSafe(executiveFounderDto.getChequeNo());
			String chequeDate = trimSafe(executiveFounderDto.getChequeDate());
			String deposite = trimSafe(executiveFounderDto.getDeposite());
			String referenceNo = trimSafe(executiveFounderDto.getReferenceNo());

			if ("Cheque".equals(normalizedPayMode)) {
				if (!chequeNo.matches("^[0-9]{6,10}$")) {
					throw new IllegalArgumentException("Cheque No must be 6 to 10 digits.");
				}
				parseRequiredIsoDate(chequeDate, "Cheque Date");
				if (deposite.length() < 3) {
					throw new IllegalArgumentException("Deposit A/C is required for Cheque payment.");
				}
				referenceNo = "";
			} else if ("Online".equals(normalizedPayMode) || "NEFT".equals(normalizedPayMode)) {
				if (deposite.length() < 3) {
					throw new IllegalArgumentException("Deposit A/C is required for " + normalizedPayMode + " payment.");
				}
				if (!referenceNo.matches("^[A-Za-z0-9\\/-]{4,35}$")) {
					throw new IllegalArgumentException("Valid Reference No (4-35 alphanumeric chars) is required.");
				}
				chequeNo = "";
				chequeDate = "";
			} else {
				chequeNo = "";
				chequeDate = "";
				deposite = "";
				referenceNo = "";
			}

			// Uniqueness checks across existing Executive/Founder records
			for (ExecutiveFounder other : executiveFounderRepo.findAll()) {
				if (isUpdate && other.getId() != null && other.getId().equals(executiveFounder.getId())) {
					continue;
				}
				if (founderNo.equalsIgnoreCase(trimSafe(other.getFounderNo()))) {
					throw new IllegalArgumentException("Founder / DIN No " + founderNo + " already exists.");
				}
				if (aadharNo.equals(trimSafe(other.getAadharNo()))) {
					throw new IllegalArgumentException("Aadhar No " + aadharNo + " is already registered.");
				}
				if (panNo.equalsIgnoreCase(trimSafe(other.getPanNo()))) {
					throw new IllegalArgumentException("PAN No " + panNo + " is already registered.");
				}
			}

			// Image validations (required on create, and required on update if none saved previously)
			String newPhotoName = null;
			if (photo != null && !photo.isEmpty()) {
				newPhotoName = validateAndSanitizeImage(photo, "Photo");
			} else if (!isUpdate || trimSafe(executiveFounder.getPhoto()).isEmpty()) {
				throw new IllegalArgumentException("Photo image is required.");
			}

			String newSignName = null;
			if (signature != null && !signature.isEmpty()) {
				newSignName = validateAndSanitizeImage(signature, "Signature");
			} else if (!isUpdate || trimSafe(executiveFounder.getSignature()).isEmpty()) {
				throw new IllegalArgumentException("Signature image is required.");
			}

//			-----------Data Entity------------
			executiveFounder.setType(type);
			executiveFounder.setBranchName(branchName);
			executiveFounder.setPrefix(prefix);
			executiveFounder.setFullName(fullName);
			executiveFounder.setDob(dobDate.toString());
			executiveFounder.setFounderNo(founderNo);
			executiveFounder.setAppointmentDate(appointmentDate.toString());
			executiveFounder.setRelativeName(relativeName);
			executiveFounder.setAddress(address);
			executiveFounder.setState(state);
			executiveFounder.setDistrict(district);
			executiveFounder.setPin(pin);
			executiveFounder.setAadharNo(aadharNo);
			executiveFounder.setPanNo(panNo);
			executiveFounder.setMobileNo(mobileNo);
			executiveFounder.setEmailId(emailId);
			executiveFounder.setFaceValue(faceValue.toPlainString());
			executiveFounder.setShareAmount(shareAmount.toPlainString());
			executiveFounder.setNoOfShare(computedShares.toPlainString());
			executiveFounder.setPaymentMode(normalizedPayMode);
			executiveFounder.setChequeDate(chequeDate);
			executiveFounder.setChequeNo(chequeNo);
			executiveFounder.setDeposite(deposite);
			executiveFounder.setReferenceNo(referenceNo);

//			----------Photo Uploaded------------
			if (newPhotoName != null) {
				Path photoPath = Paths.get("uploads/photos/" + newPhotoName);
				Files.createDirectories(photoPath.getParent());
				Files.write(photoPath, photo.getBytes());
				executiveFounder.setPhoto(newPhotoName);
			}
//			------------Signature Uploaded------------
			if (newSignName != null) {
				Path signPath = Paths.get("uploads/signature/" + newSignName);
				Files.createDirectories(signPath.getParent());
				Files.write(signPath, signature.getBytes());
				executiveFounder.setSignature(newSignName);
			}

//			------------Save Data------------
			ExecutiveFounder saved = executiveFounderRepo.save(executiveFounder);

			String message = isUpdate ? "Executive Founder Updated Successfully"
					: "Executive Founder Saved Successfully";

			HttpStatus status = isUpdate ? HttpStatus.OK : HttpStatus.CREATED;

			return ApiResponse.success(status, message, saved);

		} catch (IllegalArgumentException e) {
			return ApiResponse.error(HttpStatus.BAD_REQUEST, e.getMessage());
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

	public boolean deleteExecutiveFounderById(Long id) {
		if (id != null && executiveFounderRepo.existsById(id)) {
			executiveFounderRepo.deleteById(id);
			return true;
		}
		return false;
	}

	public byte[] loadExecutiveFounderImageBytes(String type, String fileName) {
		String safeName = fileName != null ? Paths.get(fileName).getFileName().toString().trim() : "";
		if (safeName.isEmpty()) {
			return null;
		}
		String folder;
		if ("photo".equalsIgnoreCase(type)) {
			folder = "uploads/photos";
		} else if ("signature".equalsIgnoreCase(type)) {
			folder = "uploads/signature";
		} else {
			return null;
		}
		try {
			Path baseDir = Paths.get(folder).toAbsolutePath().normalize();
			Path target = baseDir.resolve(safeName).normalize();
			if (!target.startsWith(baseDir) || !Files.exists(target) || !Files.isRegularFile(target)) {
				return null;
			}
			return Files.readAllBytes(target);
		} catch (Exception e) {
			return null;
		}
	}
}