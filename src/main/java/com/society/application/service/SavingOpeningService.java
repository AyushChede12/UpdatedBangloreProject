package com.society.application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.society.application.dto.ApiResponse;
import com.society.application.dto.SavingSchemeDTO;
import com.society.application.model.SavingScheme;
import com.society.application.repository.SavingSchemeRepo;

@Service
public class SavingOpeningService 
{
	@Autowired
	SavingSchemeRepo savingSchemeRepo;
	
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
	    scheme.setLockInbalance(schemeDTO.getLockInbalance());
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

	    } catch (Exception e) {

	        return ApiResponse.error(
	                HttpStatus.INTERNAL_SERVER_ERROR,
	                "Error fetching Saving Schemes: " + e.getMessage()
	        );
	    }
	}
}
