package com.society.application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.society.application.dto.ApiResponse;
import com.society.application.dto.SavingAccountDTO;
import com.society.application.dto.SavingSchemeDTO;
import com.society.application.model.AddBranch;
import com.society.application.model.BranchMaster;
import com.society.application.model.ClientMaster;
import com.society.application.model.SavingScheme;
import com.society.application.model.SavingsAccountApplication;
import com.society.application.repository.AddBranchRepo;
import com.society.application.repository.BranchMasterRepo;
import com.society.application.repository.SavingSchemeRepo;
import com.society.application.service.CustomerService;
import com.society.application.service.CustomizationService;
import com.society.application.service.SavingOpeningService;

@RestController
@RequestMapping("/api/saving")
public class SavingOpeningController 
{
	@Autowired
	SavingSchemeRepo savingSchemeRepo;
	
	@Autowired
     AddBranchRepo addBranchRepo;
	
	@Autowired
	CustomizationService customizationService;
	
	@Autowired
	SavingOpeningService savingOpeningService;
	
	@Autowired
	CustomerService customerService;
	//==========================================================SAVING SCHEME CATALOG========================================
	
	//===================---------------------FOR SAVE OR UPDATE SCHEME---------------=====================
	@PostMapping("/saveScheme")
	public ResponseEntity<ApiResponse<SavingScheme>> addScheme(@RequestBody SavingSchemeDTO schemeDTO)
	{
 		try 
 		{
 		 ApiResponse<SavingScheme> response = savingOpeningService.saveOrUpdateScheme(schemeDTO);
    
 			return new ResponseEntity<>(response, response.getStatus());
 		} 
 		catch (Exception e)
 		{
 			e.printStackTrace();
 			return new ResponseEntity<>(
 					ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "Error saving scheme : " + e.getMessage()),
 					HttpStatus.INTERNAL_SERVER_ERROR);
 		}

	}

	//---------===========GET ALL SCHEME DATA======================---------------
	@GetMapping("/getAllSchemes")
	public ResponseEntity<ApiResponse<List<SavingScheme>>> getAllSchemes() 
	{
	    ApiResponse<List<SavingScheme>> response = savingOpeningService.getAllSchemeData();

	    return new ResponseEntity<>(response, response.getStatus());
	}
	
	//-------===========GET SCHEME DATA BY ID===========--------------------
	@GetMapping("/getSchemeById/{id}")
	public ResponseEntity<ApiResponse<SavingScheme>> getSchemeDataByid(@PathVariable Long id)
	{
		ApiResponse<SavingScheme> response = savingOpeningService.getSchemeDataById(id);
		return new ResponseEntity<>(response,response.getStatus());
	}
	
	
	//----------=================DELETE SCHEME DATA BY ID============-------------
	@PostMapping("/deleteSchemeById/{id}")
	public ResponseEntity<ApiResponse<String>> deleteSchemeDataById(@PathVariable Long id)
	{
		ApiResponse<String> response = savingOpeningService.deleteSchemeDataById(id);
		return new ResponseEntity<>(response,response.getStatus());
	}
	
	
	//======================================================CREATE SAVING ACCOUNT==================================================
	//=========================================================
	//------------FETCH CUSTOMER DATA FOR DROPDOWN=============
    //=========================================================
     @GetMapping("/fetchAllCustomer")
     public ResponseEntity<ApiResponse<List<ClientMaster>>> getAllCustomers()
     {
          List<ClientMaster> list = customerService.getAllClients();

	 	    return ResponseEntity.ok(  new ApiResponse<>(HttpStatus.OK, "Customer List", list)
	 	    );
	 	}
	
     
     //------------FETCH CUSTOMER DATA BY CUSTOMER NUMBER----------------
     @GetMapping("/fetchCustomer/{customerNo}")
     public ResponseEntity<ApiResponse<ClientMaster>> getCustomer(@PathVariable String customerNo)
     {
         ApiResponse<ClientMaster> customer = savingOpeningService.fetchCustomerByNumber(customerNo);
         return new ResponseEntity<>(customer, customer.getStatus());
     }
	
     
     //----------------SAVA CREATE SAVING ACCOUNT------------------------------------
	@PostMapping("/saveSavingAccount")
	public ResponseEntity<ApiResponse<SavingsAccountApplication>> addSavingAccount(
	        @RequestBody SavingAccountDTO savingAccountDTO) {

	    try {

	        ApiResponse<SavingsAccountApplication> response =
	                savingOpeningService.saveOrUpdateAccount(savingAccountDTO);

	        return ResponseEntity.status(response.getStatus()).body(response);

	    } catch (Exception e) {

	        e.printStackTrace();

	        ApiResponse<SavingsAccountApplication> errorResponse =
	                ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR,
	                        "Error saving account: " + e.getMessage());

	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
	    }
	}
	
	
	//===========================================SAVING ACCOUNT ACTIVITY=================================================
	//===================================================================================================================
	//==================
	
	
	
	
	
	
	
	
	//============================================SAVING ACCOUNT ENQUIRY==================================================
	//====================================================================================================================
	//==========FOR BRANCH IN DROPDOWN============
	@GetMapping("/getAllBranch")
	public ResponseEntity<ApiResponse<List<AddBranch>>> getAllBranches() 
	{
		List<AddBranch> list = customizationService.getAllBranches();

		ApiResponse<List<AddBranch>> response = new ApiResponse<>(HttpStatus.OK, "Branch list fetched successfully",
				list);

		return ResponseEntity.ok(response);
	}
	
	//==========SEARCH SAVING ACCOUNT==========================
	@GetMapping("/searchSavingAccount")
	public ApiResponse<List<SavingsAccountApplication>> searchSavingAccount(
	        @RequestParam(required=false) Integer branchId,  @RequestParam(required=false) String fDate,
	        @RequestParam(required=false) String toDate,  @RequestParam(required=false) String customerName,
	        @RequestParam(required=false) String accountNo, @RequestParam(required=false) String memberCode,
	        @RequestParam(required=false) String advisorCode, @RequestParam(required=false) Integer schemeId) {

		return savingOpeningService.searchSavingAccount(
		        branchId,
		        fDate,
		        toDate,
		        customerName,
		        accountNo,
		        memberCode,
		        advisorCode,
		        schemeId
		);
	}
	
}
