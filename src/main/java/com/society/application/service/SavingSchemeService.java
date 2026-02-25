package com.society.application.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.society.application.repository.SavingSchemeRepo;

@Service
public class SavingSchemeService 
{
	@Autowired
	SavingSchemeRepo savingSchemeRepo;
	
	
}
