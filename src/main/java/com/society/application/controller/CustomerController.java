package com.society.application.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.society.application.dto.ApiResponse;
import com.society.application.dto.ClientMasterDTO;
import com.society.application.model.AddBranch;
import com.society.application.model.AddNewTaluka;
import com.society.application.model.BranchMaster;
import com.society.application.model.CasteMaster;
import com.society.application.model.ClientMaster;
import com.society.application.model.ShareAllocationMaster;
import com.society.application.model.StateMaster;
import com.society.application.repository.AddBranchRepo;
import com.society.application.repository.BranchMasterRepo;
import com.society.application.repository.CasteMasterRepo;
import com.society.application.repository.ClientMasterRepo;
import com.society.application.repository.ShareAllocationRepo;
import com.society.application.repository.StateMasterRepo;
import com.society.application.service.CustomerService;

@RestController
@RequestMapping("/api/customer")
public class CustomerController
{

	   @Autowired
	   private ClientMasterRepo clientMasterRepo;
	   
	   @Autowired
	   StateMasterRepo stateMasteRepo;
	   
	   @Autowired
	   CasteMasterRepo casteMasterRepo;
	   
	   @Autowired
	   AddBranchRepo addBranchRepo;
	   
	   @Autowired
	   BranchMasterRepo branchMasterRepo;
	   
	   @Autowired
	   ShareAllocationRepo shareAllocationRepo;
	   
	   @Autowired
	   CustomerService customerService;
	   
	 //--------------------------FOR SAVE-----------------------------
	   @PostMapping( value = "/addCustomer",     consumes = MediaType.MULTIPART_FORM_DATA_VALUE	)
	 	public ResponseEntity<ApiResponse<ClientMaster>> addClient(@ModelAttribute ClientMasterDTO clientMasterDto,
	 			@RequestParam(value = "photo", required = false) MultipartFile photo,
	 			@RequestParam(value = "signature", required = false) MultipartFile signature,
	 			@RequestParam(value = "panCardImage", required = false) MultipartFile panCardImage,
	 			@RequestParam(value = "aadharCardImage", required = false) MultipartFile aadharCardImage) {

	 		try {
	 			ApiResponse<ClientMaster> response = customerService.saveOrUpdateClient(clientMasterDto, photo, signature,
	 					panCardImage, aadharCardImage);
	              
	 		
	 			
	 			return new ResponseEntity<>(response, response.getStatus());
	 		} catch (Exception e) {
	 			e.printStackTrace();
	 			return new ResponseEntity<>(
	 					ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "Error saving customer: " + e.getMessage()),
	 					HttpStatus.INTERNAL_SERVER_ERROR);
	 		}

	 	}
	 	
	 	//-------------------------FOR FETCH ALL CUSTOMERS INFO --------------------------------
	 	@GetMapping("/getAllCustomers")
	 	public List<ClientMaster> getAllClient()
	 	{
	 		List<ClientMaster> list = customerService.getAllClients();
	 		return list;
	 	}
	 	
	 	//-----------------------FOR FETCHING AUTHENTICATE FOR  AADHAR CUSUTOMERS-----------------
	 	@GetMapping("/getAadharCustomers")
	 	public List<ClientMaster> getAadharCustomers() 
	 	{
	 	    return customerService.fetchCustomerWithAadhar();
	 	}
	 	
	 	
	 	//----------------------FOR FETCH CUSTOMERS DATA BY CUSTOMER ID------------------
	 	@PostMapping("/fetchByCustomerId")
	 	public List<ClientMaster> fetchByCustomerId(
	 	        @RequestBody ClientMasterDTO dto) {

	 	    return customerService.fetchCustomerDataById(
	 	            dto.getCustomerId()
	 	    );
	 	}



	 	
	 	
	 	//-----------------------FOR FETCH CUSTOMER BY ID---------------------------------------
	 	@GetMapping("getClientById/{id}")
	 	public ResponseEntity<ClientMaster> getClientsById(@PathVariable Long id )
	 	{
	 		ClientMaster client = customerService.getClientByID(id);
	 		return ResponseEntity.ok(client);
	 	}
	 	
	 	
	 	//----------------------FOR FETCHING STATES FOR DROPDOWN----------------------------------------
	 	@GetMapping("/getAllState")
	 	public ResponseEntity<ApiResponse<List<String>>> getAllState() {

	 	    List<String> list = customerService.getAllStates();

	 	    return ResponseEntity.ok(
	 	        new ApiResponse<>(HttpStatus.OK, "State List", list)
	 	    );
	 	}
	 	
	 	//-----------------------FETCHING DISTRICTS FOR DROPDOWN-----------------------------------------
	 	@GetMapping("/getDistrictByState/{state}")
	 	public ResponseEntity<ApiResponse<List<String>>> getDistrictByState(@PathVariable String state)
	 	{

	 	    List<String> list = customerService.getDistrictByState(state);

	 	    return ResponseEntity.ok(
	 	        new ApiResponse<>(HttpStatus.OK, "District List", list)
	 	    );
	 	}
	 	
	 	//-----------------------FETCHING TALUKA BY DISTRICT FOR DROPDOWN-------------------------------
	 	@GetMapping("/getTalukaByDistrict/{district}")
	 	public ResponseEntity<ApiResponse<List<String>>> getTalukaByDistrict(@PathVariable String district) {

	 	    List<String> list = customerService.getTalukaByDistrict(district);

	 	    return ResponseEntity.ok(
	 	            new ApiResponse<>(HttpStatus.OK, "Taluka List", list)
	 	    );
	 	}
	 	
	 	//----------------------FOR DELETING CUSTOMER DETAILS -------------------------------
	 	@PostMapping("/deleteClientById")
	 	public ResponseEntity<ApiResponse<ClientMaster>> deleteCustomer(@RequestParam Long id)
	 	{
	 		boolean deleted = customerService.deleteCustomerById(id);
	 		
	 		if(deleted)
	 		{
	 			ApiResponse<ClientMaster> response = new ApiResponse<ClientMaster>(HttpStatus.OK,"Customer details deleted Successfully....", null);
	 			
	 			return ResponseEntity.ok(response);
	 		}
	 		else
	 		{
	 			ApiResponse<ClientMaster> response = new ApiResponse<ClientMaster>(HttpStatus.NOT_FOUND,"Customer details not found", null);
	 			
	 			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	 		}
	 		
	 	}
	 	
	 	
	 	//-----------------------------------FETCH VERIY DATA-------------------
	 	  @PostMapping("/verifyCustomer")
	 	    public ResponseEntity<Map<String, Object>> verifyCustomer(
	 	            @RequestBody Map<String, String> request) {

	 	        String customerId = request.get("customerId");

	 	        Map<String, Object> response =
	 	                customerService.verifyCustomer(customerId);

	 	        return ResponseEntity.ok(response);
	 	    }
	 	 
	 	
	 	//----------------------------GET CASTE DETAILS FOR DROPDOWN-------------------------------------------
	 	@GetMapping("/getCasteForDropDown")
	 	public List<CasteMaster> getAllCastesForDropDown()
	 	{
	 		return casteMasterRepo.findAll();
	 	}
	 	
	 	//-----------------------------GET SHARE ALLOTED DETAILS FOR DROPDOWN-----------------------------------
	 	@GetMapping("/getShareAllottedForDropDown")
	    public List<ShareAllocationMaster> getShareAllottedDetails()
	    {
	 		 return shareAllocationRepo.findAll();
	    }
	 	
	 	//---------------------------FETCH CUSTOMER DETAILS BASED ON BRANCH-----------------------------------
		@GetMapping("/getCustomerByBranchAndDate")
		public ResponseEntity<List<ClientMaster>> getCustomerByBranch(@RequestParam String branchName,
				                                     @RequestParam String fromDate,@RequestParam String toDate) 
		{ 
		    List<ClientMaster> customer = customerService.getCustomersByBranchAndDate(branchName, fromDate, toDate);
		    return ResponseEntity.ok(customer);
		}
		
		//------------------------FETCH CUSTOMER DETAILS BY CUSTOMER NAME, CUSTOMER ID, BRANCH-----------------------
		@GetMapping("/searchCustomer")
		public ResponseEntity<List<ClientMaster>> getCustomer(
		        @RequestParam(required = false) String customerName,
		        @RequestParam(required = false) String customerId,
		        @RequestParam(required = false) String branchName,  // correct
		        @RequestParam(required = false) String fromDate,
		        @RequestParam(required = false) String toDate) {

		    List<ClientMaster> customers =
		            customerService.getCustomers(customerId, customerName, branchName, fromDate, toDate);

		    return ResponseEntity.ok(customers);
		}




		//------------------------APPROVE SELECTED CUSTOMERS (Add Member Approval)-----------------------
		//------------------------APPROVE SELECTED CUSTOMERS (Add Member Approval)-----------------------
		@PostMapping("/approveMembers")
		public ResponseEntity<ApiResponse<Integer>> approveMembers(@RequestBody Map<String, List<Long>> request) {
			try {
				List<Long> ids = request != null ? request.get("ids") : null;
				if (ids == null || ids.isEmpty()) {
					return ResponseEntity.badRequest().body(
						ApiResponse.error(HttpStatus.BAD_REQUEST, "Please select at least one customer to approve."));
				}

				int approvedCount = customerService.approveCustomers(ids);
				if (approvedCount == 0) {
					return ResponseEntity.ok(
						new ApiResponse<>(HttpStatus.OK, "No pending customer found for approval.", 0));
				}

				return ResponseEntity.ok(
					new ApiResponse<>(HttpStatus.OK, approvedCount + " customer(s) approved successfully.", approvedCount));
			} catch (Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to approve customer: " + e.getMessage()));
			}
		}
		
}
