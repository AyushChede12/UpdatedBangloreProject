package com.society.application.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.society.application.dto.ApiResponse;
import com.society.application.dto.ExecutiveFounderDto;
import com.society.application.model.AddBranch;
import com.society.application.model.AddNewTaluka;
import com.society.application.model.AddRelation;
import com.society.application.model.Category;
import com.society.application.model.CompanyAdministration;
import com.society.application.model.ExecutiveFounder;
import com.society.application.model.FinancialYear;
import com.society.application.model.ManageBank;
import com.society.application.service.CustomizationService;

@RestController
@RequestMapping("/api/customization")
public class CustomizationController {

	@Autowired
	CustomizationService customizationService;

//	------------------Company Administration----------------

	@GetMapping("/getConmapnyDetails") // Ayush (without DTO)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<CompanyAdministration>>> fetchAllCompanyDetails() {
		List<CompanyAdministration> list = customizationService.fetchAllCompanyDetails();
		ApiResponse<List<CompanyAdministration>> response = new ApiResponse<>(HttpStatus.FOUND,
				"Company Administration fetched successfully", list);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/updateCompanyDetails", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@ResponseBody
	public ResponseEntity<ApiResponse<String>> updateCompanyDetailsMultipart(
			@ModelAttribute CompanyAdministration companyAdministration,
			@RequestParam(value = "filetag", required = false) MultipartFile logoFile,
			@RequestParam(value = "secondfiletag", required = false) MultipartFile signatureFile) {
		try {
			final long maxBytes = 10L * 1024L * 1024L;
			if (logoFile != null && !logoFile.isEmpty()) {
				if (logoFile.getSize() > maxBytes) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new ApiResponse<>(HttpStatus.BAD_REQUEST, "Logo file size exceeds 10MB limit.", "failure"));
				}
				companyAdministration.setLogo(logoFile.getBytes());
			}
			if (signatureFile != null && !signatureFile.isEmpty()) {
				if (signatureFile.getSize() > maxBytes) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new ApiResponse<>(HttpStatus.BAD_REQUEST, "Signature file size exceeds 10MB limit.", "failure"));
				}
				companyAdministration.setSignature(signatureFile.getBytes());
			}
			return updateCompanyDetails(companyAdministration);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR, "Error updating company details: " + e.getMessage(), "failure"));
		}
	}

	@PostMapping(value = "/updateCompanyDetails", consumes = MediaType.APPLICATION_JSON_VALUE) // Arjun
	@ResponseBody
	public ResponseEntity<ApiResponse<String>> updateCompanyDetails(
			@RequestBody CompanyAdministration companyAdministration) {

		int result = customizationService.updateCompanyAdministration(companyAdministration);

		if (result > 0) {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK,
					"Company Details data updated successfully.", "success");
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.BAD_REQUEST,
					"Failed to update company details data.", "failure");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		}
	}

//	------------------Financial Year------------------

	@PostMapping("/saveAndUpdateAllFinancialYear") // Ayush (without DTO)
	public ResponseEntity<ApiResponse<FinancialYear>> saveFinancialYear(@RequestBody FinancialYear financialYear) {
		try {
			boolean isCreate = (financialYear.getId() == null); // Check BEFORE saving
			FinancialYear savedEntity = customizationService.saveFinancialYear(financialYear);
			ApiResponse<FinancialYear> response;
			if (isCreate) {
				response = new ApiResponse<>(HttpStatus.CREATED, "Financial Year created successfully", savedEntity);
				return new ResponseEntity<>(response, HttpStatus.CREATED);
			} else {
				response = new ApiResponse<>(HttpStatus.OK, "Financial Year updated successfully", savedEntity);
				return new ResponseEntity<>(response, HttpStatus.OK);
			}
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, e.getMessage()));
		}
	}

	@GetMapping("/getAllFinancialYearDetails") // Arjun
	public ResponseEntity<ApiResponse<List<FinancialYear>>> getAllFinancialYearDetails() {
		List<FinancialYear> list = customizationService.getAllFinancialYearDetails();

		ApiResponse<List<FinancialYear>> response = new ApiResponse<>(HttpStatus.OK,
				"FinancialYear Fetched Successfully", list);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/getFinancialYearById") // Ayush
	public ResponseEntity<ApiResponse<FinancialYear>> findFinancialYearById(@RequestParam("id") Long id) {
		Optional<FinancialYear> fyear = customizationService.findFinancialYearById(id);
		if (fyear.isPresent()) {
			ApiResponse<FinancialYear> response = new ApiResponse<>(HttpStatus.FOUND,
					"Financial Year fetched successfully", fyear.get());
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<FinancialYear> response = new ApiResponse<>(HttpStatus.NOT_FOUND,
					"Financial Year not found for ID: " + id, null);
			return ResponseEntity.status(404).body(response);
		}
	}

	@PostMapping("/deleteFinancialYearById") // Ayush
	public ResponseEntity<ApiResponse<String>> deleteFinancialYear(@RequestParam("id") Long id) {
		boolean isDeleted = customizationService.deleteFinancialYear(id);
		if (isDeleted) {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK, "Financial Year deleted successfully",
					"success");
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.NOT_FOUND, "Financial Year deletion failed",
					"failure");
			return ResponseEntity.badRequest().body(response);
		}
	}

//	-----------Manage Bank-------------

	@PostMapping("/saveAndUpdateAllBankModule") // Arjun
	@ResponseBody
	public ResponseEntity<ApiResponse<ManageBank>> saveBank(@RequestBody ManageBank manageBank) {
		try {
			boolean isCreate = (manageBank.getId() == null); // Check BEFORE saving

			ManageBank savedEntity = customizationService.saveBankModule(manageBank);

			ApiResponse<ManageBank> response;

			if (isCreate) {
				response = new ApiResponse<>(HttpStatus.CREATED, "Bank created successfully", savedEntity);
				return new ResponseEntity<>(response, HttpStatus.CREATED);
			} else {
				response = new ApiResponse<>(HttpStatus.OK, "Bank updated successfully", savedEntity);
				return new ResponseEntity<>(response, HttpStatus.OK);
			}
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, e.getMessage()));
		}
	}

	@GetMapping("/getAllBankAccount") // Arjun
	@ResponseBody
	public ResponseEntity<ApiResponse<List<ManageBank>>> getAllBankAccount() {
		List<ManageBank> list = customizationService.getAllBankAccount();
		ApiResponse<List<ManageBank>> response = new ApiResponse<>(HttpStatus.FOUND,
				"Bank Account Fetched Successfully", list);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/getBankAccountById") // Arjun
	public ResponseEntity<ApiResponse<ManageBank>> findBankAccountById(@RequestParam Long id) {

		Optional<ManageBank> bankOpt = customizationService.findBankAccountById(id);

		if (bankOpt.isPresent()) {

			ApiResponse<ManageBank> response = new ApiResponse<>(HttpStatus.OK, "Bank fetched successfully",
					bankOpt.get());

			return ResponseEntity.ok(response);
		}

		ApiResponse<ManageBank> response = new ApiResponse<>(HttpStatus.NOT_FOUND, "Bank not found", null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@PostMapping("deleteBankAccountById") // Arjun
	@ResponseBody
	public ResponseEntity<ApiResponse<String>> deleteBankAccount(@RequestParam("id") Long id) {
		boolean isDeleted = customizationService.deleteBankAccountById(id);
		if (isDeleted) {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK, "Bank Account deleted successfully",
					"success");
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.NOT_FOUND,
					"Bank Account Not found for ID: " + id, "failure");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		}
	}

//	--------------------- Add Branch------------------------

	@PostMapping("/saveAllBranchMaster") // Arjun
	public ResponseEntity<ApiResponse<AddBranch>> saveBranchMaster(@RequestBody AddBranch branch) {
		try {
			AddBranch savedBranch = customizationService.saveBranch(branch);

			ApiResponse<AddBranch> response = new ApiResponse<>(HttpStatus.CREATED, "Branch saved successfully",
					savedBranch);

			return ResponseEntity.status(HttpStatus.CREATED).body(response);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, e.getMessage()));
		}
	}

	@GetMapping("/getAllBranchMaster") // Arjun
	public ResponseEntity<ApiResponse<List<AddBranch>>> getAllBranches() {

		List<AddBranch> list = customizationService.getAllBranches();

		ApiResponse<List<AddBranch>> response = new ApiResponse<>(HttpStatus.OK, "Branch list fetched successfully",
				list);

		return ResponseEntity.ok(response);
	}

	@PostMapping("/getBankAccountByBankId") // Arjun
	public ResponseEntity<ApiResponse<ManageBank>> findBankAccountById(@RequestBody ManageBank bank) {

		Optional<ManageBank> bankOpt = customizationService.findBankAccountByBankId(bank.getBankId());

		if (bankOpt.isPresent()) {

			ApiResponse<ManageBank> response = new ApiResponse<>(HttpStatus.OK, "Bank fetched successfully",
					bankOpt.get());

			return ResponseEntity.ok(response);
		}

		ApiResponse<ManageBank> response = new ApiResponse<>(HttpStatus.NOT_FOUND, "Bank not found", null);

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@GetMapping("/getBranchModuleById") // Arjun
	public ResponseEntity<ApiResponse<AddBranch>> findBranchModuleById(@RequestParam("id") Long id) {
		Optional<AddBranch> branch = customizationService.findBranchDataById(id);
		if (branch.isPresent()) {
			ApiResponse<AddBranch> response = new ApiResponse<>(HttpStatus.FOUND, "BranchModule fetched successfully",
					branch.get());
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<AddBranch> response = new ApiResponse<>(HttpStatus.NOT_FOUND,
					"BranchModule not found for ID: " + id, null);
			return ResponseEntity.status(404).body(response);
		}
	}

	@PostMapping("/updateBranchMaster") // Arjun
	public ResponseEntity<ApiResponse<AddBranch>> updateBranchMaster(@RequestBody AddBranch branch) {
		try {
			Optional<AddBranch> existingBranch = customizationService.findBranchDataById(branch.getId());

			if (existingBranch.isPresent()) {

				AddBranch updatedBranch = customizationService.updateBranch(branch);

				ApiResponse<AddBranch> response = new ApiResponse<>(HttpStatus.OK, "Branch updated successfully",
						updatedBranch);

				return ResponseEntity.ok(response);

			} else {

				ApiResponse<AddBranch> response = new ApiResponse<>(HttpStatus.NOT_FOUND,
						"Branch not found for ID: " + branch.getId(), null);

				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
			}
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, e.getMessage()));
		}
	}

	@PostMapping("/deleteBranchModuleById") // Arjun
	public ResponseEntity<ApiResponse<String>> deleteBranchModule(@RequestParam("id") Long id) {
		boolean isDeleted = customizationService.deleteBranchModule(id);
		if (isDeleted) {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK, "Branch module deleted successfully",
					"success");
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.BAD_REQUEST, "Branch module deletion failed",
					"failure");
			return ResponseEntity.badRequest().body(response);
		}
	}

//	     --------------------AddTaluka------------------------

	@PostMapping("/saveAllNewTaluka") // Arjun
	public ResponseEntity<ApiResponse<AddNewTaluka>> savedNewTaluka(@RequestBody AddNewTaluka addNewTaluka) {
		AddNewTaluka saveNewTaluka = customizationService.saveNewTaluka(addNewTaluka);

		ApiResponse<AddNewTaluka> response = new ApiResponse<>(HttpStatus.CREATED, "NewTaluka Saved Successfully ",
				saveNewTaluka);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("getAllTaluka") // Arjun
	public ResponseEntity<ApiResponse<List<AddNewTaluka>>> getAllTaluka() {
		List<AddNewTaluka> list = customizationService.getAllTaluka();

		ApiResponse<List<AddNewTaluka>> response = new ApiResponse<>(HttpStatus.OK, "All Taluka Fetched Successfully",
				list);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/getNewTalukaById") // Arjun
	public ResponseEntity<ApiResponse<AddNewTaluka>> findNewTalukaById(@RequestParam Long id) {
		Optional<AddNewTaluka> addTaluka = customizationService.findTalukaById(id);
		if (addTaluka.isPresent()) {
			ApiResponse<AddNewTaluka> response = new ApiResponse<>(HttpStatus.OK, "New Taluka fetched successfully",
					addTaluka.get());
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<AddNewTaluka> response = new ApiResponse<>(HttpStatus.NOT_FOUND,
					"NewTaluka not found for ID: " + id, null);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		}
	}

	@PostMapping("/updateNewTaluka") // Arjun
	public ResponseEntity<ApiResponse<AddNewTaluka>> updateNewTaluka(@RequestBody AddNewTaluka addNewTaluka) {

		AddNewTaluka updatedTaluka = customizationService.updateNewTaluka(addNewTaluka);

		ApiResponse<AddNewTaluka> response = new ApiResponse<>(HttpStatus.OK, "NewTaluka Updated Successfully",
				updatedTaluka);

		return ResponseEntity.ok(response);
	}

	@PostMapping("/deleteTaluka") // Arjun
	public ResponseEntity<ApiResponse<String>> deleteTaluka(@RequestParam Long id) {
		boolean isDeleted = customizationService.deleteTaluka(id);
		if (isDeleted) {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK, "Taluka deleted successfully", "success");
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.BAD_REQUEST, "Taluka deletion failed",
					"failure");
			return ResponseEntity.badRequest().body(response);
		}
	}

//------------------ Add Relation---------------------

	@PostMapping("/addRelation") // Arjun
	public ResponseEntity<ApiResponse<AddRelation>> saveRelation(@RequestBody AddRelation addRelation) {
		AddRelation saveNewRelation = customizationService.saveNewRelation(addRelation);

		ApiResponse<AddRelation> response = new ApiResponse<>(HttpStatus.CREATED, "Relation Saved Successfully ",
				saveNewRelation);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/getAllRelation") // Arjun
	public ResponseEntity<ApiResponse<List<AddRelation>>> getAllRelation() {
		List<AddRelation> allRelation = customizationService.getAllRelation();

		ApiResponse<List<AddRelation>> response = new ApiResponse<>(HttpStatus.OK, "Relation Fetched Successfully",
				allRelation);
		return ResponseEntity.ok(response);
	}

	@PostMapping("getByIdRelation") // Arjun
	public ResponseEntity<ApiResponse<AddRelation>> getByIdRelation(@RequestParam Long id) {
		Optional<AddRelation> addRelation = customizationService.getRelation(id);
		if (addRelation.isPresent()) {
			ApiResponse<AddRelation> response = new ApiResponse<>(HttpStatus.OK, "Relation fetched successfully",
					addRelation.get());
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<AddRelation> response = new ApiResponse<>(HttpStatus.NOT_FOUND,
					"Relation not found for ID: " + id, null);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		}
	}

	@PostMapping("updateRelation") // Arjun
	public ResponseEntity<ApiResponse<AddRelation>> updateRelation(@RequestBody AddRelation addRelation) {

		AddRelation updateRelation = customizationService.updateRelation(addRelation);

		ApiResponse<AddRelation> response = new ApiResponse<>(HttpStatus.OK, "Relation Updated Successfully",
				updateRelation);

		return ResponseEntity.ok(response);
	}

	@PostMapping("deleteRelation") // Arjun
	public ResponseEntity<ApiResponse<String>> deleteRelation(@RequestParam Long id) {
		boolean isDeleted = customizationService.deleteRelation(id);
		if (isDeleted) {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK, "Relation deleted successfully", "success");
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.BAD_REQUEST, "Relation deletion failed",
					"failure");
			return ResponseEntity.badRequest().body(response);
		}
	}

//	---------------------Category Page-------------------------

	@PostMapping("addCategory") // Arjun
	public ResponseEntity<ApiResponse<Category>> saveCategory(@RequestBody Category category) {
		Category saveNewCategory = customizationService.saveNewCategory(category);

		ApiResponse<Category> response = new ApiResponse<>(HttpStatus.CREATED, "Category Saved Successfully",
				saveNewCategory);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("getAllCategory") // Arjun
	public ResponseEntity<ApiResponse<List<Category>>> getAllCategory() {
		List<Category> allCategories = customizationService.findAllCategory();

		ApiResponse<List<Category>> response = new ApiResponse<>(HttpStatus.OK, "Category Fetched Successfully",
				allCategories);

		return ResponseEntity.ok(response);
	}

	@PostMapping("getByIdCategory") // Arjun
	public ResponseEntity<ApiResponse<Category>> getByIdCategory(@RequestParam Long id) {
		Optional<Category> getCategory = customizationService.getCategory(id);
		if (getCategory.isPresent()) {
			ApiResponse<Category> response = new ApiResponse<>(HttpStatus.OK, "Category fetched successfully",
					getCategory.get());
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<Category> response = new ApiResponse<>(HttpStatus.NOT_FOUND, "Category not found for ID: " + id,
					null);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		}
	}

	@PostMapping("updateCategory") // Arjun
	public ResponseEntity<ApiResponse<Category>> updateCategory(@RequestBody Category category) {
		Category updateCategory = customizationService.updateCategory(category);

		ApiResponse<Category> response = new ApiResponse<>(HttpStatus.OK, "Category Updated Successfully",
				updateCategory);

		return ResponseEntity.ok(response);

	}

	@PostMapping("deleteCategory") // Arjun
	public ResponseEntity<ApiResponse<String>> deleteCategory(@RequestParam Long id) {
		boolean isDeleted = customizationService.deleteCategory(id);
		if (isDeleted) {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK, "Category deleted successfully", "success");
			return ResponseEntity.ok(response);
		} else {
			ApiResponse<String> response = new ApiResponse<>(HttpStatus.BAD_REQUEST, "Category deletion failed",
					"failure");
			return ResponseEntity.badRequest().body(response);
		}
	}

//	-------------------Exicutive/Founder Page --------------------
	// -------------Save And Update Executive Founder---------------
	@PostMapping("/addExecutiveFounderData")
	public ResponseEntity<ApiResponse<ExecutiveFounder>> addExecutiveFounder(
			@ModelAttribute ExecutiveFounderDto exicutiveFounderDto,
			@RequestParam(value = "photo", required = false) MultipartFile photo,
			@RequestParam(value = "signature", required = false) MultipartFile signature) {

		try {
			ApiResponse<ExecutiveFounder> response = customizationService
					.saveOrUpdateExecutiveFounder(exicutiveFounderDto, photo, signature);

			return ResponseEntity.status(response.getStatus()).body(response);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse
					.error(HttpStatus.INTERNAL_SERVER_ERROR, "Error saving Executive Founder: " + e.getMessage()));
		}
	}

	@GetMapping("getAllExecutiveFounder")
	public ResponseEntity<ApiResponse<List<ExecutiveFounder>>> findAllExecutiveFounder() {
		List<ExecutiveFounder> allExecutiveFounderData = customizationService.findAllExecutiveFounder();

		ApiResponse<List<ExecutiveFounder>> response = new ApiResponse<>(HttpStatus.OK,
				"Fetch All Executive Founder Data Successfully", allExecutiveFounderData);

		return ResponseEntity.ok(response);
	}

	@PostMapping("getByIdExecutiveFounder")
	public ResponseEntity<ApiResponse<ExecutiveFounder>> getByIdExecutiveFounder(@RequestParam Long id) {
		System.out.println("Received ID = " + id);
		Optional<ExecutiveFounder> getExecutiveFounder = customizationService.getExecutiveFounder(id);

		if (getExecutiveFounder.isPresent()) {
			ApiResponse<ExecutiveFounder> response = new ApiResponse<>(HttpStatus.OK,
					"Executive Founder Fetched Successfully", getExecutiveFounder.get());

			return ResponseEntity.ok(response);
		} else {
			ApiResponse<ExecutiveFounder> response = new ApiResponse<>(HttpStatus.NOT_FOUND,
					"Executive Founder Not Found By Id: " + id, null);

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		}
	}

	@PostMapping("deleteExecutiveFounderById")
	public ResponseEntity<ApiResponse<String>> deleteExecutiveFounderById(@RequestParam Long id) {
		boolean deleted = customizationService.deleteExecutiveFounderById(id);
		if (deleted) {
			return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK,
					"Executive Founder deleted successfully", "success"));
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new ApiResponse<>(HttpStatus.NOT_FOUND,
						"Executive Founder Not Found By Id: " + id, "failure"));
	}

	@GetMapping("/executiveFounderImage")
	public ResponseEntity<byte[]> getExecutiveFounderImage(
			@RequestParam("type") String type,
			@RequestParam("fileName") String fileName) {
		byte[] bytes = customizationService.loadExecutiveFounderImageBytes(type, fileName);
		if (bytes == null) {
			return ResponseEntity.notFound().build();
		}
		String lower = fileName.toLowerCase();
		MediaType mediaType = MediaType.IMAGE_JPEG;
		if (lower.endsWith(".png")) {
			mediaType = MediaType.IMAGE_PNG;
		} else if (lower.endsWith(".webp")) {
			mediaType = MediaType.parseMediaType("image/webp");
		}
		return ResponseEntity.ok().contentType(mediaType).body(bytes);
	}

}