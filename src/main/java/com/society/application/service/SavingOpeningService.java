package com.society.application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.society.application.dto.ApiResponse;
import com.society.application.dto.SavingAccountDTO;
import com.society.application.dto.SavingSchemeDTO;
import com.society.application.model.ClientMaster;
import com.society.application.model.SavingScheme;
import com.society.application.model.SavingsAccountApplication;
import com.society.application.repository.ClientMasterRepo;
import com.society.application.repository.SavingAccountRepo;
import com.society.application.repository.SavingSchemeRepo;

@Service
public class SavingOpeningService 
{
	@Autowired
	SavingSchemeRepo savingSchemeRepo;
	
	@Autowired
	ClientMasterRepo clientMasterRepo;
	
	@Autowired
	SavingAccountRepo savingAccountRepo;
	//==============================================================SAVING SCHEME CATALOG======================================================================
	//---==============---SAVE OR UPDATE SCHEME---========================---
	public ApiResponse<SavingScheme> saveOrUpdateScheme(SavingSchemeDTO schemeDTO) 
	{
	    SavingScheme scheme = new SavingScheme();
	    boolean isNew = true;
	    // 🔹 UPDATE PATH
	    if (schemeDTO != null && schemeDTO.getId() != null && schemeDTO.getId() > 0) 
	    {
	        scheme = savingSchemeRepo.findById(schemeDTO.getId())
	                .orElse(new SavingScheme());

	        isNew = false;
	    }

	    // 🔹 SET ALL FIELDS 
	    scheme.setSchemeName(schemeDTO.getSchemeName());
	    scheme.setAnnualROI(schemeDTO.getAnnualROI());
	    scheme.setMinOpeningAmount(schemeDTO.getMinOpeningAmount());
	    scheme.setMonthlyAvgBal(schemeDTO.getMonthlyAvgBal());
	    scheme.setLockInBalance(schemeDTO.getLockInBalance());
	    scheme.setSmsCharges(schemeDTO.getSmsCharges());
	    scheme.setSmsInterval(schemeDTO.getSmsInterval());
	    scheme.setFreeIfscCollectionpm(schemeDTO.getFreeIfscCollectionpm());
	    scheme.setFreeTransferspm(schemeDTO.getFreeTransferspm());
	    scheme.setSingleTxnLimit(schemeDTO.getSingleTxnLimit());
	    scheme.setDailyMaxLimit(schemeDTO.getDailyMaxLimit());
	    scheme.setWeeklyMaxLimit(schemeDTO.getWeeklyMaxLimit());
	    scheme.setMonthlyMaxLimit(schemeDTO.getMonthlyMaxLimit());
	    scheme.setServiceCharges(schemeDTO.getServiceCharges());
	    scheme.setServiceInterval(schemeDTO.getServiceInterval());
	    scheme.setCardCharge(schemeDTO.getCardCharge());
	    scheme.setCardLimitMonthly(schemeDTO.getCardLimitMonthly());
	    scheme.setCardTotalLimitYearly(schemeDTO.getCardTotalLimitYearly());
	    scheme.setCreatedBy(schemeDTO.getCreatedBy());
	    scheme.setCreatedDt(schemeDTO.getCreatedDt());

	    SavingScheme saved = savingSchemeRepo.save(scheme);

	    if (isNew) 
	    {
	      return ApiResponse.success(HttpStatus.CREATED,
	                "Saving Scheme created successfully. Scheme ID: " + saved.getId(),saved );
	    } 
	    else 
	    {
	      return ApiResponse.success(HttpStatus.OK,
	                "Saving Scheme updated successfully. Scheme ID: " + saved.getId(),saved);
	    }
	}
	
	//----============ FOR FETCHING ALL SCHEMES DATA==========
	public ApiResponse<List<SavingScheme>> getAllSchemeData() {

	    try {

	        List<SavingScheme> schemes = savingSchemeRepo.findAll();

	        if (schemes.isEmpty()) {
	            return ApiResponse.success(
	                    HttpStatus.OK,
	                    "No Saving Schemes found",
	                    schemes
	            );
	        }

	        return ApiResponse.success(
	                HttpStatus.OK,
	                "Saving Schemes fetched successfully",
	                schemes
	        );
	    }
	    catch (Exception e) {

	        return ApiResponse.error(
	                HttpStatus.INTERNAL_SERVER_ERROR,
	                "Error fetching Saving Schemes: " + e.getMessage()
	        );
	    }
	}
	
	//---------=============FETCH SCHEME DATA BY ID===========------------------
	public ApiResponse<SavingScheme> getSchemeDataById(Long id)
	{
		try
		{
			SavingScheme scheme = savingSchemeRepo.findById(id).orElse(null);
			
			if(scheme == null)
			{
				return ApiResponse.error(HttpStatus.NOT_FOUND,"Scheme not found with ID: "+id);
			}
			else
			{
				return ApiResponse.success(HttpStatus.OK, "Scheme fetched successfuly", scheme);
			}
		}
		catch(Exception e)
		{
			return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "Error fetching scheme data : "+e.getMessage());
		}
		
	}
	
	//----------================DELETE SCHEME DATA BY ID===============-------------
	public ApiResponse<String> deleteSchemeDataById(Long id)
	{
		try
		{
			SavingScheme scheme = savingSchemeRepo.findById(id).orElse(null);
			
			if(scheme == null)
			{
			  return ApiResponse.error(HttpStatus.NOT_FOUND,"Scheme not found with id "+id);	
			}
			
			else
			{
				savingSchemeRepo.delete(scheme);
				return ApiResponse.success(HttpStatus.OK, "Scheme data deleted successfully", null);
				
			}
		}
		catch(Exception e)
		{
			return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, "Error deleting scheme "+e.getMessage());
		}
	}
	
	
	
	//=========================================================CREATE SAVING ACCOUNT===========================================================
	
	//------------GET CUSTOMER DATA BY CUSTOMER NUMBER---------------------
	public ApiResponse<ClientMaster> fetchCustomerByNumber(String customerNo)
	{
	    try
	    {
	        ClientMaster customer = clientMasterRepo.findByCustomerNo(customerNo).orElse(null);

	        if(customer == null)
	        {
	            return ApiResponse.error(HttpStatus.NOT_FOUND,
	                    "Customer not found with number " + customerNo);
	        }

	        return ApiResponse.success(HttpStatus.OK,
	                "Customer found", customer);
	    }
	    catch(Exception e)
	    {
	        return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR,
	                "Error fetching customer : " + e.getMessage());
	    }
	}
	
	public ApiResponse<SavingsAccountApplication> saveOrUpdateAccount(SavingAccountDTO savingAccountDTO) 
	{
	    SavingsAccountApplication account = new SavingsAccountApplication();
	    
	    boolean isNew = true;
	    // 🔹 UPDATE PATH
	    if (savingAccountDTO != null && savingAccountDTO.getId() != null && savingAccountDTO.getId() > 0) 
	    {
	        account = savingAccountRepo.findById(savingAccountDTO.getId())
	                .orElse(new SavingsAccountApplication());

	        isNew = false;
	    }

	    // 🔹 SET ALL FIELDS 
	 account.setCustomerName(savingAccountDTO.getCustomerName());
	 account.setSearchMemberCode(savingAccountDTO.getSearchMemberCode());
	 account.setOpeningDate(savingAccountDTO.getOpeningDate());
	 account.setDob(savingAccountDTO.getDob());
	 account.setAge(savingAccountDTO.getAge());
	 account.setRelativeName(savingAccountDTO.getRelativeName());
	 account.setMobileNo(savingAccountDTO.getMobileNo());
	 account.setNomineeName(savingAccountDTO.getNomineeName());
	 account.setNomineeAge(savingAccountDTO.getNomineeAge());
     account.setNomineeRelation(savingAccountDTO.getNomineeRelation());
     account.setAddress(savingAccountDTO.getAddress());
     account.setState(savingAccountDTO.getState());
     account.setDistrict(savingAccountDTO.getDistrict());
     account.setBranchName(savingAccountDTO.getBranchName());
     account.setPinCode(savingAccountDTO.getPinCode());
     account.setModeOfOperation(savingAccountDTO.getModeOfOperation());
     account.setJointCode(savingAccountDTO.getJointCode());
     account.setJointName(savingAccountDTO.getJointName());
     account.setJointRelation(savingAccountDTO.getJointRelation());
     account.setSbPlan(savingAccountDTO.getSbPlan());
     account.setOpeningAmount(savingAccountDTO.getOpeningAmount());
     account.setAdvisorCode(savingAccountDTO.getAdvisorCode());
     account.setAdvisorName(savingAccountDTO.getAdvisorName());
     account.setOpeningFees(savingAccountDTO.getOpeningFees());
     account.setPaymentMode(savingAccountDTO.getPaymentMode());
     account.setRemarks(savingAccountDTO.getRemarks());
     
     account.setChkdebitcard(savingAccountDTO.getChkdebitcard());
     account.setChkisactive(savingAccountDTO.getChkisactive());
     account.setChkisSms(savingAccountDTO.getChkisSms());
    
	    SavingsAccountApplication saved = savingAccountRepo.save(account);

	    if (isNew) 
	    {
	      return ApiResponse.success(HttpStatus.CREATED,
	                "Saving Account created successfully. Saving Account ID: " + saved.getId(),saved );
	    } 
	    else 
	    {
	      return ApiResponse.success(HttpStatus.OK,
	                "Saving Account updated successfully. Saving Account ID: " + saved.getId(),saved);
	    }
	}

	
	//=====================================================SEARCH SAVING ACCOUNT=====================================================
	public ApiResponse<List<SavingsAccountApplication>> searchSavingAccount(
	        String branchName, String customerName,
	        String accountNo,  String memberCode,
	        String advisorCode, String schemeName)
	{
	    try
	    {
	        List<SavingsAccountApplication> list = savingAccountRepo.searchSavingAccount(branchName, customerName, accountNo, 
	        		memberCode, advisorCode, schemeName, advisorCode, schemeName);

	        if (list.isEmpty()) {
	            return ApiResponse.success(
	                    HttpStatus.OK,
	                    "No Saving Account found",
	                    list
	            );
	        }

	        return ApiResponse.success(
	                HttpStatus.OK,
	                "Saving Account fetched successfully",
	                list
	        );

	    } catch (Exception e) {

	        return ApiResponse.error(
	                HttpStatus.INTERNAL_SERVER_ERROR,
	                "Error searching saving account: " + e.getMessage()
	        );
	    }
	}
	
}
