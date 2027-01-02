
package com.society.application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.society.application.model.*;
import com.society.application.repository.*;
import com.society.application.repository.AddInvestmentRepo;

@Service

public class PolicyService {

	@Autowired
	private AddInvestmentRepo addInvestmentRepo;

	@Autowired
	private DailyDepositeRepo dailyRepository;

	@Autowired
	private RecurringDepositRepo recurringRepository;

	@Autowired
	private FixedDepositRepo fixedRepository;

	@Autowired
	private MISDepositRepo misRepository;

	@Autowired
	private ClientMasterRepo clientMasterRepo;

	// =====================================
	// DAILY DEPOSIT chetan
	// =====================================

	public DailyDeposite saveDD(DailyDeposite dd) {
		return dailyRepository.save(dd);
	}

	public List<DailyDeposite> getAllDD() {
		return dailyRepository.findAll();
	}

	public DailyDeposite updateDD(Long id, DailyDeposite dd) {
		dd.setId(id);
		return dailyRepository.save(dd);
	}

	public void deleteDD(Long id) {
		dailyRepository.deleteById(id);
	}

	// =====================================
	// RECURRING DEPOSIT chetan
	// =====================================

	public RecurringDeposit saveRD(RecurringDeposit rd) {
		return recurringRepository.save(rd);
	}

	public List<RecurringDeposit> getAllRD() {
		return recurringRepository.findAll();
	}

	public RecurringDeposit updateRD(Long id, RecurringDeposit rd) {
		rd.setId(id);
		return recurringRepository.save(rd);
	}

	public void deleteRD(Long id) {
		recurringRepository.deleteById(id);
	}

	// =====================================
	// FIXED DEPOSIT chetan
	// =====================================

	public FixedDeposit saveFD(FixedDeposit fd) {
		return fixedRepository.save(fd);
	}

	public List<FixedDeposit> getAllFD() {
		return fixedRepository.findAll();
	}

	public FixedDeposit updateFD(Long id, FixedDeposit fd) {
		fd.setId(id);
		return fixedRepository.save(fd);
	}

	public void deleteFD(Long id) {
		fixedRepository.deleteById(id);
	}

	// =====================================
	// MONTHLY INCOME SCHEME chetan
	// =====================================

	public MISDeposit saveMISD(MISDeposit misd) {
		return misRepository.save(misd);
	}

	public List<MISDeposit> getAllMISD() {
		return misRepository.findAll();
	}

	public MISDeposit updateMISD(Long id, MISDeposit misd) {
		misd.setId(id);
		return misRepository.save(misd);
	}

	public void deleteMISD(Long id) {
		misRepository.deleteById(id);
	}

	// =====================================
	// ADD INVESTMENT / MANAGE POLICY chetan
	// =====================================

	// Save Policy
	public AddInvestment saveInvestment(AddInvestment data) {
		return addInvestmentRepo.save(data);
	}

	// Show All Policies
	public List<AddInvestment> getAllInvestments() {
		return addInvestmentRepo.findAll();
	}

	// Find Policy By ID
	public AddInvestment getInvestmentById(int id) {
		return addInvestmentRepo.findById(id).orElse(null);
	}

	// Edit Policy
	public AddInvestment updateInvestment(int id, AddInvestment data) {
		data.setId(id);
		return addInvestmentRepo.save(data);
	}

	// Delete Policy
	public void deleteInvestment(int id) {
		addInvestmentRepo.deleteById(id);
	}

//FETCH CLIENT MASTER CUSTOMERS --CHETAN--

	public List<ClientMaster> getAllClients() {
		return clientMasterRepo.findAll();
	}

	public List<RecurringDeposit> getAllRDPlans() {
		return recurringRepository.findAll();
	}

	public List<MISDeposit> getAllMISDPlans() {
		return misRepository.findAll();
	}

	public List<FixedDeposit> getAllFDPlans() {
		return fixedRepository.findAll();
	}

	public List<DailyDeposite> getAllDDPlans() {
		return dailyRepository.findAll();
	}
	
	// =====================================
	// FETCH CLIENT DETAILS BY CUSTOMER ID
	// =====================================

	public ClientMaster getClientByCustomerId(String customerId) {

	    return clientMasterRepo.findByCustomerId(customerId)
	            .orElse(null);
	}
}
