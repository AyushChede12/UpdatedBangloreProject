package com.society.application.service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.society.application.dto.ApiResponse;
import com.society.application.dto.ClientMasterDTO;
import com.society.application.model.AddNewTaluka;
import com.society.application.model.ClientMaster;
import com.society.application.repository.AddNewTalukaRepo;
import com.society.application.repository.ClientMasterRepo;

@Service
public class CustomerService 
{
	@Autowired
	ClientMasterRepo clientRepo;
	
	@Autowired
	AddNewTalukaRepo talukaRepo;

	@Value("${upload.directory}")
	private String uploadDirectory;

	private boolean isEmptyValue(String value) {
		if (value == null) {
			return true;
		}
		String v = value.trim();
		return v.isEmpty() || v.toUpperCase().startsWith("--SELECT") || v.toUpperCase().startsWith("SELECT ");
	}

	//------------------FOR SAVING AND UPDATING CLIENT DATA--------------------
	public ApiResponse<ClientMaster> saveOrUpdateClient(ClientMasterDTO clientDTO, MultipartFile photo,
			MultipartFile signature, MultipartFile panCardImage, MultipartFile aadharCardImage) {

		if (clientDTO == null) {
			return ApiResponse.error(HttpStatus.BAD_REQUEST, "Please fill customer details before saving.");
		}

		boolean isWithoutAadhar = "WITHOUT AADHAR".equalsIgnoreCase(
				clientDTO.getAuthenticateFor() == null ? "" : clientDTO.getAuthenticateFor().trim());

		if (isEmptyValue(clientDTO.getAuthenticateFor())
				|| isEmptyValue(clientDTO.getCustomerId())
				|| isEmptyValue(clientDTO.getCustomerNamePrefix())
				|| isEmptyValue(clientDTO.getCustomerName())
				|| isEmptyValue(clientDTO.getRegistrationDate())
				|| isEmptyValue(clientDTO.getDob())
				|| isEmptyValue(clientDTO.getAddress())
				|| isEmptyValue(clientDTO.getState())
				|| isEmptyValue(clientDTO.getDistrict())
				|| isEmptyValue(clientDTO.getTaluka())
				|| isEmptyValue(clientDTO.getPinCode())
				|| (!isWithoutAadhar && isEmptyValue(clientDTO.getAadharNo()))
				|| isEmptyValue(clientDTO.getBranchName())
				|| isEmptyValue(clientDTO.getMobileNo())
				|| isEmptyValue(clientDTO.getReligion())
				|| isEmptyValue(clientDTO.getCategory())
				|| isEmptyValue(clientDTO.getNationality())
				|| isEmptyValue(clientDTO.getNomineeName())
				|| isEmptyValue(clientDTO.getShareAllotedfrom())
				|| isEmptyValue(clientDTO.getNoOfShares())
				|| isEmptyValue(clientDTO.getShareAmount())
				|| isEmptyValue(clientDTO.getPaymentMode())) {
			return ApiResponse.error(HttpStatus.BAD_REQUEST, "Please fill all mandatory fields before saving.");
		}

		ClientMaster addClient = new ClientMaster();
		boolean isNew = true;

		// Update path
		if (clientDTO != null && clientDTO.getId() != null && clientDTO.getId() > 0) {
		    addClient = clientRepo.findById(clientDTO.getId())
		            .orElse(new ClientMaster());
		    isNew = false;
		}


		//
		addClient.setAuthenticateFor(clientDTO.getAuthenticateFor());
		addClient.setCustomerId(clientDTO.getCustomerId());
		addClient.setCustomerNo(clientDTO.getCustomerNo());
		addClient.setBranchName(clientDTO.getBranchName());
		addClient.setRegistrationDate(clientDTO.getRegistrationDate());
		addClient.setCustomerNamePrefix(clientDTO.getCustomerNamePrefix());
		addClient.setCustomerName(clientDTO.getCustomerName());
		addClient.setRelativeName(clientDTO.getRelativeName());
		addClient.setRelativeRelation(clientDTO.getRelativeRelation());
		addClient.setGender(clientDTO.getGender());
		addClient.setDob(clientDTO.getDob());
		addClient.setAge(clientDTO.getAge());
		addClient.setMaritalStatus(clientDTO.getMaritalStatus());
		addClient.setAddress(clientDTO.getAddress());
		addClient.setState(clientDTO.getState());
		addClient.setDistrict(clientDTO.getDistrict());
		addClient.setTaluka(clientDTO.getTaluka());
		addClient.setVillage(clientDTO.getVillage());	
		addClient.setPinCode(clientDTO.getPinCode());
		
		addClient.setAadharNo(clientDTO.getAadharNo());
		addClient.setPanNo(clientDTO.getPanNo());
		addClient.setVoterNo(clientDTO.getVoterNo());
		addClient.setMobileNo(clientDTO.getMobileNo());
		addClient.setEmailId(clientDTO.getEmailId());
		addClient.setOccupation(clientDTO.getOccupation());
		addClient.setEducation(clientDTO.getEducation());
		addClient.setCustomerPurpose(clientDTO.getCustomerPurpose());
		addClient.setReligion(clientDTO.getReligion());
		addClient.setCategory(clientDTO.getCategory());
		addClient.setCaste(clientDTO.getCaste());
		addClient.setRiskCategory(clientDTO.getRiskCategory());
		addClient.setNationality(clientDTO.getNationality());
		

		addClient.setNomineeName(clientDTO.getNomineeName());
		addClient.setNomineeRelation(clientDTO.getNomineeRelation());
		addClient.setNomineeAddress(clientDTO.getNomineeAddress());
		addClient.setNomineeKycNumber(clientDTO.getNomineeKycNumber());
		addClient.setNomineeMobileNo(clientDTO.getNomineeMobileNo());
		addClient.setNomineeDOB(clientDTO.getNomineeDOB());
		addClient.setNomineeAge(clientDTO.getNomineeAge());
		addClient.setNomineePanNo(clientDTO.getNomineePanNo());
		addClient.setNomineeKycType(clientDTO.getNomineeKycType());

		addClient.setCustomerFees(clientDTO.getCustomerFees());
		addClient.setShareAllotedfrom(clientDTO.getShareAllotedfrom());
		addClient.setNoOfShares(clientDTO.getNoOfShares());
		addClient.setShareAmount(clientDTO.getShareAmount());
		addClient.setPaymentMode(clientDTO.getPaymentMode());
		addClient.setRemark(clientDTO.getRemark());

		addClient.setClientStatusIsActive(clientDTO.getClientStatusIsActive());
		addClient.setChkmobileBanking(clientDTO.getChkmobileBanking());
		addClient.setChkNetBanking(clientDTO.getChkNetBanking());
		addClient.setChkSmsSend(clientDTO.getChkSmsSend());
		addClient.setChkMinor(clientDTO.getChkMinor());
		// handling file uploads
		try {
			if (photo != null && !photo.isEmpty()) {
				String photoFileName = saveFile(photo);
				addClient.setPhoto(photoFileName);
			}

			if (signature != null && !signature.isEmpty()) {
				String signFileName = saveFile(signature);
				addClient.setSignature(signFileName);
			}

			if (panCardImage != null && !panCardImage.isEmpty()) {
				String panFileName = saveFile(panCardImage);
				addClient.setPanCardImage(panFileName);
			}

			if (aadharCardImage!= null && !aadharCardImage.isEmpty()) {
				String aadharFileName = saveFile(aadharCardImage);
				addClient.setAadharCardImage(aadharFileName);
			}
		} catch (IOException e) {
			return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "File upload failed: " + e.getMessage());
		}

		ClientMaster saved = clientRepo.save(addClient);

		if (isNew) {
			return ApiResponse.success(HttpStatus.CREATED,
					"Customer saved successfully. Client ID: " + saved.getCustomerId(), saved);
		} else {
			return ApiResponse.success(HttpStatus.OK,
					"Customer updated successfully. Client ID: " + saved.getCustomerId(), saved);
		}
	}
	
	//------------------------------SAVEFILE METHOD------------------------------
	private String saveFile(MultipartFile file) throws IOException
	{
		if (file != null && !file.isEmpty()) {
			ensureUploadDirectoryExists();
			String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
			File destination = new File(uploadDirectory + File.separator + fileName);
			file.transferTo(destination);
			return fileName;
		}
		return null;
	}

	//----------------------------ENSUREUPLOADDIRECTORYEXISTS METHOD--------------------------------
	private void ensureUploadDirectoryExists() {
		File uploadDir = new File(uploadDirectory);
		if (!uploadDir.exists()) {
			boolean created = uploadDir.mkdirs();
			if (created) {
				System.out.println("Upload directory created at: " + uploadDirectory);
			} else {
				System.err.println("Failed to create upload directory: " + uploadDirectory);
			}
		}
	}
	
	//-----------------------FOR FETCHING CUSTOMERS DATA Authenticate with aadhar----------------
	public List<ClientMaster> fetchCustomerWithAadhar()
	{
	    return clientRepo.findByAuthenticateFor("AADHAR");
	}

	//----------------------FOR FETCHING CUSTOMER DATA BY ID----------------------------------
	public List<ClientMaster> fetchCustomerDataById(String customerId)
	{
	    return clientRepo.findDataByCustomerId(customerId);
	}

	//---------------------FOR FETCHING STATES-----------------------------------
	public List<String> getAllStates()
	{
	    return talukaRepo.findDistinctStates();
	}
	
	//-------------------FOR FETCHING DISTRICTS BY STATE--------------------
	public List<String> getDistrictByState(String state) 
	{
	    return talukaRepo.findDistrictByState(state);
	}
	
	//--------------------FOR FETCHING TALUKA BY DISTRICT---------------------------
	public List<String> getTalukaByDistrict(String district) 
	{
	    return talukaRepo.findTalukaByDistrict(district);
	}
	
	//--------------------------FOR FETCHING ALL CLIENTS DATA----------------------
	public List<ClientMaster> getAllClients()
	{
		return clientRepo.findAll();
	}
	
	//--------------------------FOR FETCHING CUSTOMER DETAILS BY ID--------------------------------
	public ClientMaster getClientByID(Long id)
	{
		Optional<ClientMaster> optional = clientRepo.findById(id);
		return optional.orElse(null);
	}
	
    //--------------------------FOR DELETING CUSTOMER DATA BY ID----------------------------------
	public boolean deleteCustomerById(Long id)
	{
		if(clientRepo.existsById(id))
		{
			clientRepo.deleteById(id);
			return true;
		}
		return false;
	}
	
	//--------------------------FOR FETCHING VERIFIED DATA-----------------------------------
	public Map<String, Object> verifyCustomer(String customerId) 
	{
        Map<String, Object> response = new HashMap<>();

        if (customerId == null || customerId.trim().isEmpty()) {
            response.put("isVerified", false);
            response.put("message", "Customer ID is required!");
            return response;
        }

        Optional<ClientMaster> optionalCustomer = clientRepo.findByCustomerId(customerId);

        if (!optionalCustomer.isPresent())
        {
            response.put("isVerified", false);
            response.put("message", "Customer not found!");
            return response;
        }

        ClientMaster customer = optionalCustomer.get();

        if (customer.isVerified())
        {
            response.put("isVerified", true);
            response.put("message", "Customer already verified!");
            return response;
        }

        // Update status
        customer.setVerified(true);
        clientRepo.save(customer);

        response.put("isVerified", true);
        response.put("message", "Verification successful!");

        return response;
    }
  
	//------------FETCHING CUSSTOMER DATA BY BRANCH AND DATE------------------
	public List<ClientMaster> getCustomersByBranchAndDate( String branchName,String fromDate,String toDate) 
	{
	    return clientRepo.findByBranchNameAndRegistrationDateBetween(branchName, fromDate, toDate);
	}
	
	//------------FETCHING CUSSTOMER DATA BY BRANCH CUSTOMER NAME, CUSTOMER ID------------------
	public List<ClientMaster> getCustomers(String customerId, String customerName,
	        String branchName, String fromDate, String toDate) {

	    if (customerId != null && customerId.isEmpty()) customerId = null;
	    if (customerName != null && customerName.isEmpty()) customerName = null;
	    if (branchName != null && branchName.isEmpty()) branchName = null;
	    if (fromDate != null && fromDate.isEmpty()) fromDate = null;
	    if (toDate != null && toDate.isEmpty()) toDate = null;

	    return clientRepo.searchCustomers(customerId, customerName, branchName, fromDate, toDate);
	}
	

	//--------------------------APPROVE SELECTED CUSTOMERS (Add Member Approval)----------------------
	public int approveCustomers(List<Long> ids) {
		int approvedCount = 0;
		if (ids == null) {
			return 0;
		}

		for (Long id : ids) {
			if (id == null) continue;
			Optional<ClientMaster> optional = clientRepo.findById(id);
			if (!optional.isPresent()) continue;

			ClientMaster customer = optional.get();
			if (customer.isApproved()) continue;

			customer.setApproved(true);
			clientRepo.save(customer);
			approvedCount++;
		}

		return approvedCount;
	}
}
