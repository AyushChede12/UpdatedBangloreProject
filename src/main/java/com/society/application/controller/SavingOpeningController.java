package com.society.application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.society.application.dto.ApiResponse;
import com.society.application.dto.SavingSchemeDTO;
import com.society.application.model.ClientMaster;
import com.society.application.model.SavingScheme;
import com.society.application.repository.SavingSchemeRepo;
import com.society.application.service.SavingOpeningService;

@RestController
@RequestMapping("/api/saving")
public class SavingOpeningController 
{
	@Autowired
	SavingSchemeRepo savingSchemeRepo;
	
	@Autowired
	SavingOpeningService savingOpeningService;
	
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
}
