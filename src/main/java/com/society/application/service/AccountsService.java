package com.society.application.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.society.application.model.AccountChequeClearing;
import com.society.application.model.AccountLedgerEntry;
import com.society.application.model.AccountLegMaster;
import com.society.application.model.AccountReceipt;
import com.society.application.model.AccountTransfer;
import com.society.application.model.AddBranch;
import com.society.application.model.ClientMaster;
import com.society.application.model.ContraEntry;
import com.society.application.model.JournalEntry;
import com.society.application.model.ManageBank;
import com.society.application.model.PaymentEntry2Modal;
import com.society.application.model.SavingsAccountApplication;
import com.society.application.repository.AccountChequeClearingRepo;
import com.society.application.repository.AccountLedgerEntryRepo;
import com.society.application.repository.AccountLegMasterRepo;
import com.society.application.repository.AccountReceiptRepo;
import com.society.application.repository.AccountTransferRepo;
import com.society.application.repository.AddBranchRepo;
import com.society.application.repository.ClientMasterRepo;
import com.society.application.repository.ContraEntryRepo;
import com.society.application.repository.JournalEntryRepo;
import com.society.application.repository.ManageBankRepo;
import com.society.application.repository.OutgoingPaymentRepo;
import com.society.application.repository.SavingAccountRepo;

@Service
public class AccountsService {

	@Autowired
	private AccountLegMasterRepo accountLegMasterRepo;

	@Autowired
	private AccountLedgerEntryRepo ledgerEntryRepo;

	@Autowired
	private OutgoingPaymentRepo outgoingPaymentRepo;

	@Autowired
	private AccountReceiptRepo accountReceiptRepo;

	@Autowired
	private AccountTransferRepo accountTransferRepo;

	@Autowired
	private JournalEntryRepo journalEntryRepo;

	@Autowired
	private AccountChequeClearingRepo chequeClearingRepo;

	@Autowired
	private ContraEntryRepo contraEntryRepo;

	@Autowired
	private AddBranchRepo addBranchRepo;

	@Autowired
	private ManageBankRepo manageBankRepo;

	@Autowired
	private SavingAccountRepo savingAccountRepo;

	@Autowired
	private ClientMasterRepo clientMasterRepo;

	// ==================== MASTER LOOKUPS ====================

	public List<AddBranch> getAllBranches() {
		return addBranchRepo.findAll();
	}

	public List<ManageBank> getAllBanks() {
		return manageBankRepo.findAll();
	}

	public List<Map<String, Object>> getAllSavingsAccounts() {
		List<SavingsAccountApplication> list = savingAccountRepo.findAll();
		List<Map<String, Object>> result = new ArrayList<>();
		for (SavingsAccountApplication sa : list) {
			result.add(buildAccountLookupMap(sa));
		}
		return result;
	}

	public Map<String, Object> lookupAccount(String accountNo, String query) {
		List<SavingsAccountApplication> all = savingAccountRepo.findAll();
		Optional<SavingsAccountApplication> match = Optional.empty();
		if (accountNo != null && !accountNo.trim().isEmpty()) {
			String needle = accountNo.trim().toLowerCase();
			match = all.stream()
					.filter(sa -> sa.getAccountNo() != null && sa.getAccountNo().trim().toLowerCase().equals(needle))
					.findFirst();
			if (!match.isPresent()) {
				match = all.stream()
						.filter(sa -> sa.getAccountNo() != null && sa.getAccountNo().toLowerCase().contains(needle))
						.findFirst();
			}
		} else if (query != null && !query.trim().isEmpty()) {
			String q = query.trim().toLowerCase();
			match = all.stream()
					.filter(sa -> (sa.getAccountNo() != null && sa.getAccountNo().toLowerCase().contains(q))
							|| (sa.getCustomerName() != null && sa.getCustomerName().toLowerCase().contains(q))
							|| (sa.getSearchMemberCode() != null && sa.getSearchMemberCode().toLowerCase().contains(q)))
					.findFirst();
		}
		return match.map(this::buildAccountLookupMap).orElse(null);
	}

	private Map<String, Object> buildAccountLookupMap(SavingsAccountApplication sa) {
		Map<String, Object> map = new LinkedHashMap<>();
		map.put("id", sa.getId());
		map.put("accountNo", safeStr(sa.getAccountNo()));
		map.put("customerName", safeStr(sa.getCustomerName()));
		map.put("memberCode", safeStr(sa.getSearchMemberCode()));
		map.put("branchName", safeStr(sa.getBranchName()));
		map.put("sbPlan", safeStr(sa.getSbPlan()));
		map.put("balance", parseDoubleSafe(sa.getOpeningAmount()));
		map.put("unclearBalance", getUnclearBalance(sa.getAccountNo()));

		String panAadhar = "";
		if (sa.getSearchMemberCode() != null && !sa.getSearchMemberCode().trim().isEmpty()) {
			Optional<ClientMaster> cmOpt = clientMasterRepo.findByCustomerNo(sa.getSearchMemberCode().trim());
			if (!cmOpt.isPresent()) {
				cmOpt = clientMasterRepo.findByCustomerId(sa.getSearchMemberCode().trim());
			}
			if (cmOpt.isPresent()) {
				ClientMaster cm = cmOpt.get();
				String pan = safeStr(cm.getPanNo());
				String aadhar = safeStr(cm.getAadharNo());
				if (!pan.isEmpty() && !aadhar.isEmpty()) {
					panAadhar = pan + " / " + aadhar;
				} else {
					panAadhar = !pan.isEmpty() ? pan : aadhar;
				}
			}
		}
		map.put("panAadhar", panAadhar);

		if (sa.getBranchName() != null) {
			addBranchRepo.findAll().stream()
					.filter(b -> b.getBranchName() != null
							&& b.getBranchName().trim().equalsIgnoreCase(sa.getBranchName().trim()))
					.findFirst()
					.ifPresent(b -> map.put("branchCode", safeStr(b.getBranchCode())));
		}
		if (!map.containsKey("branchCode")) {
			map.put("branchCode", "");
		}
		return map;
	}

	private double getUnclearBalance(String accountNo) {
		if (accountNo == null || accountNo.trim().isEmpty()) {
			return 0.0;
		}
		String acc = accountNo.trim().toLowerCase();
		double pendingReceipts = accountReceiptRepo.findAll().stream()
				.filter(r -> r.getAccountNo() != null && r.getAccountNo().trim().toLowerCase().equals(acc))
				.filter(r -> "PENDING".equalsIgnoreCase(r.getStatus()) || "UNCLEAR".equalsIgnoreCase(r.getStatus()))
				.mapToDouble(r -> r.getAmount() != null ? r.getAmount() : 0.0)
				.sum();
		return pendingReceipts;
	}

	public Map<String, Object> getNextVoucherNumbers() {
		String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		String ym = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
		Map<String, Object> nums = new LinkedHashMap<>();
		nums.put("today", today);
		nums.put("ledgerVoucherNo", String.format("CSH-%s-%04d", ym, ledgerEntryRepo.count() + 1));
		nums.put("paymentVoucherNo", String.format("PAY-%s-%04d", ym, outgoingPaymentRepo.count() + 1));
		nums.put("receiptVoucherNo", String.format("RCP-%s-%04d", ym, accountReceiptRepo.count() + 1));
		nums.put("transferVoucherNo", String.format("TRF-%s-%04d", ym, accountTransferRepo.count() + 1));
		nums.put("journalVoucherNo", String.format("JRN-%s-%04d", ym, journalEntryRepo.count() + 1));
		nums.put("chequeVoucherNo", String.format("CLG-%s-%04d", ym, chequeClearingRepo.count() + 1));
		nums.put("contraVoucherNo", String.format("CNT-%s-%04d", ym, contraEntryRepo.count() + 1));
		long totalScroll = ledgerEntryRepo.count() + accountReceiptRepo.count() + chequeClearingRepo.count() + 1;
		nums.put("scrollNo", String.format("SCR-%05d", totalScroll));
		return nums;
	}

	// ==================== LEDGER MASTER ====================

	@Transactional
	public synchronized List<Map<String, Object>> getAllLedgers() {
		if (accountLegMasterRepo.count() == 0) {
			seedDefaultLedgers();
		}
		List<AccountLegMaster> list = accountLegMasterRepo.findAll();
		List<Map<String, Object>> enriched = new ArrayList<>();
		for (AccountLegMaster l : list) {
			Map<String, Object> m = new LinkedHashMap<>();
			m.put("id", l.getId());
			m.put("glHeadNo", String.format("%04d", 1000 + l.getId()));
			m.put("ledgername", safeStr(l.getLedgername()));
			m.put("selectgroup", safeStr(l.getSelectgroup()));
			m.put("createdBy", safeStr(l.getCreatedBy()));
			m.put("createdDt", safeStr(l.getCreatedDt()));
			enriched.add(m);
		}
		return enriched;
	}

	private void seedDefaultLedgers() {
		String today = LocalDate.now().toString();
		String[][] defaults = {
				{ "Cash in Hand", "Assets" },
				{ "Cash at Bank", "Assets" },
				{ "Savings Deposit Control", "Liabilities" },
				{ "Fixed & Recurring Deposit", "Liabilities" },
				{ "Loan Receivable Control", "Assets" },
				{ "Interest Income", "Income" },
				{ "Service & Penalty Charges", "Income" },
				{ "Interest Paid on Deposits", "Expenses" },
				{ "Office & Operating Expenses", "Expenses" },
				{ "Share Capital Account", "Liabilities" }
		};
		for (String[] row : defaults) {
			AccountLegMaster leg = new AccountLegMaster();
			leg.setLedgername(row[0]);
			leg.setSelectgroup(row[1]);
			leg.setCreatedBy("SYSTEM");
			leg.setCreatedDt(today);
			accountLegMasterRepo.save(leg);
		}
	}

	@Transactional
	public AccountLegMaster saveLedger(AccountLegMaster req) {
		if (req.getLedgername() == null || req.getLedgername().trim().isEmpty()) {
			throw new IllegalArgumentException("Ledger Name is required.");
		}
		if (req.getSelectgroup() == null || req.getSelectgroup().trim().isEmpty()) {
			throw new IllegalArgumentException("Account Group is required.");
		}
		String name = req.getLedgername().trim();
		boolean duplicate = accountLegMasterRepo.findAll().stream()
				.anyMatch(existing -> existing.getId() != req.getId()
						&& existing.getLedgername() != null
						&& existing.getLedgername().trim().equalsIgnoreCase(name));
		if (duplicate) {
			throw new IllegalArgumentException("Ledger '" + name + "' already exists.");
		}
		AccountLegMaster entity = req.getId() > 0
				? accountLegMasterRepo.findById(req.getId()).orElse(new AccountLegMaster())
				: new AccountLegMaster();
		entity.setLedgername(name);
		entity.setSelectgroup(req.getSelectgroup().trim());
		entity.setCreatedBy(req.getCreatedBy() != null && !req.getCreatedBy().isEmpty() ? req.getCreatedBy() : "Admin");
		entity.setCreatedDt(LocalDate.now().toString());
		return accountLegMasterRepo.save(entity);
	}

	@Transactional
	public void deleteLedger(int id) {
		if (!accountLegMasterRepo.existsById(id)) {
			throw new IllegalArgumentException("Ledger not found with ID: " + id);
		}
		accountLegMasterRepo.deleteById(id);
	}

	// ==================== CASHIER / NEW LEDGER ENTRY ====================

	public List<AccountLedgerEntry> getAllLedgerEntries(String branchName, String fromDate, String toDate) {
		return ledgerEntryRepo.findAllByOrderByIdDesc().stream()
				.filter(e -> matchesBranch(e.getBranchName(), branchName))
				.filter(e -> matchesDateRange(e.getEntryDate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	@Transactional
	public AccountLedgerEntry saveLedgerEntry(AccountLedgerEntry entry) {
		if (entry.getAmount() == null || entry.getAmount() <= 0) {
			throw new IllegalArgumentException("Transaction amount must be greater than zero.");
		}
		if (entry.getEntryDate() == null || entry.getEntryDate().trim().isEmpty()) {
			entry.setEntryDate(LocalDate.now().toString());
		}
		if (entry.getVoucherNo() == null || entry.getVoucherNo().trim().isEmpty()) {
			entry.setVoucherNo(String.valueOf(getNextVoucherNumbers().get("ledgerVoucherNo")));
		}
		if (entry.getScrollNo() == null || entry.getScrollNo().trim().isEmpty()) {
			entry.setScrollNo(String.valueOf(getNextVoucherNumbers().get("scrollNo")));
		}
		if (entry.getPenaltyAmount() == null) {
			entry.setPenaltyAmount(0.0);
		}

		String type = normalizeCrDr(entry.getPaymentType());
		entry.setPaymentType(type);

		double delta = "DEBIT".equals(type) ? -(entry.getAmount() + entry.getPenaltyAmount()) : entry.getAmount();
		Double updatedBalance = applySavingsAccountDelta(entry.getAccountNo(), delta);
		if (updatedBalance != null) {
			entry.setBalance(updatedBalance);
		} else if (entry.getBalance() == null) {
			entry.setBalance(0.0);
		}

		if (entry.getCreatedBy() == null || entry.getCreatedBy().trim().isEmpty()) {
			entry.setCreatedBy("Admin");
		}
		return ledgerEntryRepo.save(entry);
	}

	@Transactional
	public void deleteLedgerEntry(Long id) {
		AccountLedgerEntry entry = ledgerEntryRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Cashier entry not found with ID: " + id));
		double penalty = entry.getPenaltyAmount() != null ? entry.getPenaltyAmount() : 0.0;
		double amt = entry.getAmount() != null ? entry.getAmount() : 0.0;
		double reverseDelta = "DEBIT".equalsIgnoreCase(entry.getPaymentType()) ? (amt + penalty) : -amt;
		applySavingsAccountDelta(entry.getAccountNo(), reverseDelta);
		ledgerEntryRepo.deleteById(id);
	}

	// ==================== OUTGOING PAYMENT ====================

	public List<PaymentEntry2Modal> getAllPayments(String branchName, String fromDate, String toDate) {
		return outgoingPaymentRepo.findAllByOrderByIdDesc().stream()
				.filter(p -> matchesBranch(p.getSelectbranch(), branchName))
				.filter(p -> matchesDateRange(p.getTxndate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	@Transactional
	public PaymentEntry2Modal savePayment(PaymentEntry2Modal req) {
		double amt = parseDoubleSafe(req.getAmount());
		if (amt <= 0) {
			throw new IllegalArgumentException("Payment amount must be greater than zero.");
		}
		if (req.getSelectbranch() == null || req.getSelectbranch().trim().isEmpty()) {
			throw new IllegalArgumentException("Branch is required.");
		}
		if (req.getSelectledger() == null || req.getSelectledger().trim().isEmpty()
				|| req.getSelectype() == null || req.getSelectype().trim().isEmpty()) {
			throw new IllegalArgumentException("Both Credit and Debit Ledgers are required.");
		}
		if (req.getSelectledger().trim().equalsIgnoreCase(req.getSelectype().trim())) {
			throw new IllegalArgumentException("Credit Ledger and Debit Ledger cannot be the same.");
		}
		if (req.getTxndate() == null || req.getTxndate().trim().isEmpty()) {
			req.setTxndate(LocalDate.now().toString());
		}
		if (req.getReciept() == null || req.getReciept().trim().isEmpty()) {
			req.setReciept(String.valueOf(getNextVoucherNumbers().get("paymentVoucherNo")));
		}
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		req.setCreatedDt(LocalDate.now().toString());
		return outgoingPaymentRepo.save(req);
	}

	@Transactional
	public void deletePayment(int id) {
		if (!outgoingPaymentRepo.existsById(id)) {
			throw new IllegalArgumentException("Payment entry not found with ID: " + id);
		}
		outgoingPaymentRepo.deleteById(id);
	}

	// ==================== INCOMING RECEIPT ====================

	public List<AccountReceipt> getAllReceipts(String branchName, String fromDate, String toDate) {
		return accountReceiptRepo.findAllByOrderByIdDesc().stream()
				.filter(r -> matchesBranch(r.getBranchName(), branchName))
				.filter(r -> matchesDateRange(r.getEntryDate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	@Transactional
	public AccountReceipt saveReceipt(AccountReceipt req) {
		if (req.getAmount() == null || req.getAmount() <= 0) {
			throw new IllegalArgumentException("Receipt amount must be greater than zero.");
		}
		if (req.getEntryDate() == null || req.getEntryDate().trim().isEmpty()) {
			req.setEntryDate(LocalDate.now().toString());
		}
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(String.valueOf(getNextVoucherNumbers().get("receiptVoucherNo")));
		}
		if (req.getScrollNo() == null || req.getScrollNo().trim().isEmpty()) {
			req.setScrollNo(String.valueOf(getNextVoucherNumbers().get("scrollNo")));
		}

		String instType = safeStr(req.getInstrumentType());
		boolean isChequeOrDd = instType.equalsIgnoreCase("Cheque") || instType.equalsIgnoreCase("DD");
		String status = isChequeOrDd ? "PENDING" : "CLEARED";
		req.setStatus(status);

		String txType = normalizeCrDr(req.getTransactionType());
		req.setTransactionType(txType);

		if ("CLEARED".equals(status)) {
			double delta = "DEBIT".equals(txType) ? -req.getAmount() : req.getAmount();
			Double newBal = applySavingsAccountDelta(req.getAccountNo(), delta);
			if (newBal != null) {
				req.setAccountBalance(newBal);
			}
			applyBankDelta(req.getBankOrCash(), delta);
		} else {
			double existingUnclear = getUnclearBalance(req.getAccountNo());
			req.setUnclearBalance(existingUnclear + req.getAmount());
		}

		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		return accountReceiptRepo.save(req);
	}

	@Transactional
	public void deleteReceipt(Long id) {
		AccountReceipt receipt = accountReceiptRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Receipt not found with ID: " + id));
		if ("CLEARED".equalsIgnoreCase(receipt.getStatus())) {
			double amt = receipt.getAmount() != null ? receipt.getAmount() : 0.0;
			double reverseDelta = "DEBIT".equalsIgnoreCase(receipt.getTransactionType()) ? amt : -amt;
			applySavingsAccountDelta(receipt.getAccountNo(), reverseDelta);
			applyBankDelta(receipt.getBankOrCash(), reverseDelta);
		}
		accountReceiptRepo.deleteById(id);
	}

	// ==================== CASH / ACCOUNT TRANSFER ====================

	public List<AccountTransfer> getAllTransfers() {
		return accountTransferRepo.findAllByOrderByIdDesc();
	}

	@Transactional
	public AccountTransfer saveTransfer(AccountTransfer req) {
		if (req.getTransAmount() == null || req.getTransAmount() <= 0) {
			throw new IllegalArgumentException("Transfer amount must be greater than zero.");
		}
		if (req.getEntryDate() == null || req.getEntryDate().trim().isEmpty()) {
			req.setEntryDate(LocalDate.now().toString());
		}
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(String.valueOf(getNextVoucherNumbers().get("transferVoucherNo")));
		}

		if (req.getToAccountNo() != null && !req.getToAccountNo().trim().isEmpty()
				&& req.getAccountNo() != null
				&& req.getAccountNo().trim().equalsIgnoreCase(req.getToAccountNo().trim())) {
			throw new IllegalArgumentException("Source and Destination Account Number cannot be the same.");
		}

		Double updatedSource = applySavingsAccountDelta(req.getAccountNo(), -req.getTransAmount());
		if (updatedSource != null) {
			req.setBalance(updatedSource);
		}
		if (req.getToAccountNo() != null && !req.getToAccountNo().trim().isEmpty()) {
			applySavingsAccountDelta(req.getToAccountNo(), req.getTransAmount());
		}

		req.setStatus("COMPLETED");
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		return accountTransferRepo.save(req);
	}

	@Transactional
	public void deleteTransfer(Long id) {
		AccountTransfer transfer = accountTransferRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Transfer not found with ID: " + id));
		double amt = transfer.getTransAmount() != null ? transfer.getTransAmount() : 0.0;
		applySavingsAccountDelta(transfer.getAccountNo(), amt);
		if (transfer.getToAccountNo() != null && !transfer.getToAccountNo().trim().isEmpty()) {
			applySavingsAccountDelta(transfer.getToAccountNo(), -amt);
		}
		accountTransferRepo.deleteById(id);
	}

	// ==================== MANUAL JOURNAL ====================

	public List<JournalEntry> getAllJournals(String branchName, String fromDate, String toDate) {
		return journalEntryRepo.findAllByOrderByIdDesc().stream()
				.filter(j -> matchesBranch(j.getSelectbranch(), branchName))
				.filter(j -> matchesDateRange(j.getTxndate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	@Transactional
	public JournalEntry saveJournal(JournalEntry req) {
		double amt = parseDoubleSafe(req.getAmount());
		if (amt <= 0) {
			throw new IllegalArgumentException("Journal amount must be greater than zero.");
		}
		if (req.getSelectcrledger() == null || req.getSelectcrledger().trim().isEmpty()
				|| req.getSelectdrledger() == null || req.getSelectdrledger().trim().isEmpty()) {
			throw new IllegalArgumentException("Both Credit Ledger and Debit Ledger are required.");
		}
		if (req.getSelectcrledger().trim().equalsIgnoreCase(req.getSelectdrledger().trim())) {
			throw new IllegalArgumentException("Credit Ledger and Debit Ledger must be different.");
		}
		if (req.getTxndate() == null || req.getTxndate().trim().isEmpty()) {
			req.setTxndate(LocalDate.now().toString());
		}
		if (req.getReceiptno() == null || req.getReceiptno().trim().isEmpty()) {
			req.setReceiptno(String.valueOf(getNextVoucherNumbers().get("journalVoucherNo")));
		}
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		req.setCreatedDt(LocalDate.now().toString());
		return journalEntryRepo.save(req);
	}

	@Transactional
	public void deleteJournal(int id) {
		if (!journalEntryRepo.existsById(id)) {
			throw new IllegalArgumentException("Journal entry not found with ID: " + id);
		}
		journalEntryRepo.deleteById(id);
	}

	// ==================== CHEQUE CLEARING ====================

	public List<AccountChequeClearing> getAllCheques() {
		return chequeClearingRepo.findAllByOrderByIdDesc();
	}

	public List<AccountReceipt> getPendingChequeReceipts() {
		return accountReceiptRepo.findAllByOrderByIdDesc().stream()
				.filter(r -> "PENDING".equalsIgnoreCase(r.getStatus()))
				.collect(Collectors.toList());
	}

	@Transactional
	public AccountChequeClearing saveChequeClearing(AccountChequeClearing req) {
		if (req.getTransactionAmount() == null || req.getTransactionAmount() <= 0) {
			throw new IllegalArgumentException("Cheque clearing amount must be greater than zero.");
		}
		if (req.getEntryDate() == null || req.getEntryDate().trim().isEmpty()) {
			req.setEntryDate(LocalDate.now().toString());
		}
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(String.valueOf(getNextVoucherNumbers().get("chequeVoucherNo")));
		}
		if (req.getScrollNo() == null || req.getScrollNo().trim().isEmpty()) {
			req.setScrollNo(String.valueOf(getNextVoucherNumbers().get("scrollNo")));
		}

		String status = req.getStatus() != null && !req.getStatus().trim().isEmpty()
				? req.getStatus().trim().toUpperCase()
				: "CLEARED";
		req.setStatus(status);

		String txType = normalizeCrDr(req.getTransactionType());
		req.setTransactionType(txType);

		// Sync matching PENDING receipt if voucher/cheque number matches
		boolean matchedPendingReceipt = syncPendingReceiptOnClearing(req.getChequeNo(), req.getVoucherNo(), status);

		if ("CLEARED".equals(status)) {
			double delta = "DEBIT".equals(txType) ? -req.getTransactionAmount() : req.getTransactionAmount();
			Double newBal = applySavingsAccountDelta(req.getAccountNo(), delta);
			if (newBal != null) {
				req.setBalance(newBal);
			}
			applyBankDelta(req.getBankOrCash(), delta);
		} else if (!matchedPendingReceipt && "PENDING".equals(status)) {
			// leave balance unchanged until cleared
		}

		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		return chequeClearingRepo.save(req);
	}

	@Transactional
	public AccountChequeClearing updateChequeStatus(Long id, String status) {
		AccountChequeClearing cheque = chequeClearingRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Cheque entry not found with ID: " + id));
		String prevStatus = safeStr(cheque.getStatus()).toUpperCase();
		String newStatus = safeStr(status).toUpperCase();
		if (newStatus.isEmpty()) {
			throw new IllegalArgumentException("New status is required.");
		}

		double amt = cheque.getTransactionAmount() != null ? cheque.getTransactionAmount() : 0.0;
		boolean isDebit = "DEBIT".equalsIgnoreCase(cheque.getTransactionType());

		if (!"CLEARED".equals(prevStatus) && "CLEARED".equals(newStatus)) {
			double delta = isDebit ? -amt : amt;
			Double bal = applySavingsAccountDelta(cheque.getAccountNo(), delta);
			if (bal != null) {
				cheque.setBalance(bal);
			}
			applyBankDelta(cheque.getBankOrCash(), delta);
		} else if ("CLEARED".equals(prevStatus) && !"CLEARED".equals(newStatus)) {
			double reverseDelta = isDebit ? amt : -amt;
			Double bal = applySavingsAccountDelta(cheque.getAccountNo(), reverseDelta);
			if (bal != null) {
				cheque.setBalance(bal);
			}
			applyBankDelta(cheque.getBankOrCash(), reverseDelta);
		}

		cheque.setStatus(newStatus);
		syncPendingReceiptOnClearing(cheque.getChequeNo(), cheque.getVoucherNo(), newStatus);
		return chequeClearingRepo.save(cheque);
	}

	private boolean syncPendingReceiptOnClearing(String chequeNo, String voucherNo, String newStatus) {
		boolean updated = false;
		for (AccountReceipt r : accountReceiptRepo.findAll()) {
			boolean matchCheque = chequeNo != null && !chequeNo.trim().isEmpty()
					&& r.getInstrumentNo() != null
					&& r.getInstrumentNo().trim().equalsIgnoreCase(chequeNo.trim());
			boolean matchVoucher = voucherNo != null && !voucherNo.trim().isEmpty()
					&& r.getVoucherNo() != null
					&& r.getVoucherNo().trim().equalsIgnoreCase(voucherNo.trim());
			if ((matchCheque || matchVoucher) && !"CLEARED".equalsIgnoreCase(r.getStatus())) {
				r.setStatus(newStatus);
				accountReceiptRepo.save(r);
				updated = true;
			}
		}
		return updated;
	}

	@Transactional
	public void deleteCheque(Long id) {
		AccountChequeClearing cheque = chequeClearingRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Cheque entry not found with ID: " + id));
		if ("CLEARED".equalsIgnoreCase(cheque.getStatus())) {
			double amt = cheque.getTransactionAmount() != null ? cheque.getTransactionAmount() : 0.0;
			double reverseDelta = "DEBIT".equalsIgnoreCase(cheque.getTransactionType()) ? amt : -amt;
			applySavingsAccountDelta(cheque.getAccountNo(), reverseDelta);
			applyBankDelta(cheque.getBankOrCash(), reverseDelta);
		}
		chequeClearingRepo.deleteById(id);
	}

	// ==================== CONTRA ENTRY ====================

	public List<ContraEntry> getAllContras(String branchName, String fromDate, String toDate) {
		return contraEntryRepo.findAllByOrderByIdDesc().stream()
				.filter(c -> matchesBranch(c.getSelectbranch(), branchName))
				.filter(c -> matchesDateRange(c.getTxndate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	@Transactional
	public ContraEntry saveContra(ContraEntry req) {
		double amt = parseDoubleSafe(req.getAmount());
		if (amt <= 0) {
			throw new IllegalArgumentException("Contra amount must be greater than zero.");
		}
		if (req.getSelectcrledger() == null || req.getSelectcrledger().trim().isEmpty()
				|| req.getSelectdrledger() == null || req.getSelectdrledger().trim().isEmpty()) {
			throw new IllegalArgumentException("Both Credit and Debit Ledgers are required.");
		}
		if (req.getSelectcrledger().trim().equalsIgnoreCase(req.getSelectdrledger().trim())) {
			throw new IllegalArgumentException("Credit Ledger and Debit Ledger cannot be the same.");
		}
		if (req.getTxndate() == null || req.getTxndate().trim().isEmpty()) {
			req.setTxndate(LocalDate.now().toString());
		}
		if (req.getReceiptno() == null || req.getReceiptno().trim().isEmpty()) {
			req.setReceiptno(String.valueOf(getNextVoucherNumbers().get("contraVoucherNo")));
		}
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		req.setCreatedDt(LocalDate.now().toString());
		return contraEntryRepo.save(req);
	}

	@Transactional
	public void deleteContra(int id) {
		if (!contraEntryRepo.existsById(id)) {
			throw new IllegalArgumentException("Contra entry not found with ID: " + id);
		}
		contraEntryRepo.deleteById(id);
	}

	// ==================== UNIFIED TRANSACTION REGISTER ====================

	public List<Map<String, Object>> getUnifiedTransactions(String voucherNo, String moduleFilter,
			String branchName, String fromDate, String toDate) {
		List<Map<String, Object>> all = new ArrayList<>();

		for (AccountLedgerEntry e : ledgerEntryRepo.findAll()) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceModule", "LEDGER_ENTRY");
			row.put("sourceId", e.getId());
			row.put("voucherNo", safeStr(e.getVoucherNo()));
			row.put("entryDate", safeStr(e.getEntryDate()));
			row.put("type", "Cashier / Ledger");
			row.put("branchName", safeStr(e.getBranchName()));
			row.put("glHead", safeStr(e.getGlHeadName()));
			row.put("accountNo", safeStr(e.getAccountNo()));
			row.put("accountHolder", safeStr(e.getAccountHolder()));
			row.put("drCr", normalizeCrDr(e.getPaymentType()));
			row.put("amount", e.getAmount() != null ? e.getAmount() : 0.0);
			row.put("mode", "CASH");
			row.put("status", "POSTED");
			row.put("narration", safeStr(e.getNarration()));
			all.add(row);
		}

		for (PaymentEntry2Modal p : outgoingPaymentRepo.findAll()) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceModule", "PAYMENT");
			row.put("sourceId", p.getId());
			row.put("voucherNo", safeStr(p.getReciept()));
			row.put("entryDate", safeStr(p.getTxndate()));
			row.put("type", "Outgoing Payment");
			row.put("branchName", safeStr(p.getSelectbranch()));
			row.put("glHead", safeStr(p.getSelectype()) + " (Cr: " + safeStr(p.getSelectledger()) + ")");
			row.put("accountNo", "-");
			row.put("accountHolder", safeStr(p.getSelectype()));
			row.put("drCr", "DEBIT");
			row.put("amount", parseDoubleSafe(p.getAmount()));
			row.put("mode", safeStr(p.getDtransfer()));
			row.put("status", "PAID");
			row.put("narration", safeStr(p.getNarration()));
			all.add(row);
		}

		for (AccountReceipt r : accountReceiptRepo.findAll()) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceModule", "RECEIPT");
			row.put("sourceId", r.getId());
			row.put("voucherNo", safeStr(r.getVoucherNo()));
			row.put("entryDate", safeStr(r.getEntryDate()));
			row.put("type", "Incoming Receipt");
			row.put("branchName", safeStr(r.getBranchName()));
			row.put("glHead", safeStr(r.getGlHeadName()));
			row.put("accountNo", safeStr(r.getAccountNo()));
			row.put("accountHolder", safeStr(r.getAccountHolder()));
			row.put("drCr", normalizeCrDr(r.getTransactionType()));
			row.put("amount", r.getAmount() != null ? r.getAmount() : 0.0);
			row.put("mode", safeStr(r.getInstrumentType()).isEmpty() ? safeStr(r.getModeCashBank()) : safeStr(r.getInstrumentType()));
			row.put("status", safeStr(r.getStatus()));
			row.put("narration", safeStr(r.getDetails()));
			all.add(row);
		}

		for (AccountTransfer t : accountTransferRepo.findAll()) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceModule", "TRANSFER");
			row.put("sourceId", t.getId());
			row.put("voucherNo", safeStr(t.getVoucherNo()));
			row.put("entryDate", safeStr(t.getEntryDate()));
			row.put("type", "Cash / Account Transfer");
			row.put("branchName", safeStr(t.getBranchName()));
			row.put("glHead", safeStr(t.getGlHeadName()));
			row.put("accountNo", safeStr(t.getAccountNo()));
			row.put("accountHolder", safeStr(t.getAccountHolder()));
			row.put("drCr", "DEBIT");
			row.put("amount", t.getTransAmount() != null ? t.getTransAmount() : 0.0);
			row.put("mode", "TRANSFER");
			row.put("status", safeStr(t.getStatus()));
			row.put("narration", safeStr(t.getRemarks()));
			all.add(row);
		}

		for (JournalEntry j : journalEntryRepo.findAll()) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceModule", "JOURNAL");
			row.put("sourceId", j.getId());
			row.put("voucherNo", safeStr(j.getReceiptno()));
			row.put("entryDate", safeStr(j.getTxndate()));
			row.put("type", "Manual Journal");
			row.put("branchName", safeStr(j.getSelectbranch()));
			row.put("glHead", "Dr: " + safeStr(j.getSelectdrledger()) + " / Cr: " + safeStr(j.getSelectcrledger()));
			row.put("accountNo", "-");
			row.put("accountHolder", safeStr(j.getSelectdrledger()));
			row.put("drCr", "JOURNAL");
			row.put("amount", parseDoubleSafe(j.getAmount()));
			row.put("mode", "JOURNAL");
			row.put("status", "POSTED");
			row.put("narration", safeStr(j.getRemarks()));
			all.add(row);
		}

		for (AccountChequeClearing c : chequeClearingRepo.findAll()) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceModule", "CHEQUE");
			row.put("sourceId", c.getId());
			row.put("voucherNo", safeStr(c.getVoucherNo()));
			row.put("entryDate", safeStr(c.getEntryDate()));
			row.put("type", "Cheque Clearing");
			row.put("branchName", safeStr(c.getBranchName()));
			row.put("glHead", safeStr(c.getGlHeadName()));
			row.put("accountNo", safeStr(c.getAccountNo()));
			row.put("accountHolder", safeStr(c.getAccountHolder()));
			row.put("drCr", normalizeCrDr(c.getTransactionType()));
			row.put("amount", c.getTransactionAmount() != null ? c.getTransactionAmount() : 0.0);
			row.put("mode", "CHEQUE " + safeStr(c.getChequeNo()));
			row.put("status", safeStr(c.getStatus()));
			row.put("narration", safeStr(c.getNarration()));
			all.add(row);
		}

		for (ContraEntry c : contraEntryRepo.findAll()) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceModule", "CONTRA");
			row.put("sourceId", c.getId());
			row.put("voucherNo", safeStr(c.getReceiptno()));
			row.put("entryDate", safeStr(c.getTxndate()));
			row.put("type", "Contra Entry");
			row.put("branchName", safeStr(c.getSelectbranch()));
			row.put("glHead", "Dr: " + safeStr(c.getSelectdrledger()) + " / Cr: " + safeStr(c.getSelectcrledger()));
			row.put("accountNo", "-");
			row.put("accountHolder", safeStr(c.getSelectdrledger()));
			row.put("drCr", "CONTRA");
			row.put("amount", parseDoubleSafe(c.getAmount()));
			row.put("mode", "CONTRA");
			row.put("status", "POSTED");
			row.put("narration", safeStr(c.getRemarks()));
			all.add(row);
		}

		return all.stream()
				.filter(r -> voucherNo == null || voucherNo.trim().isEmpty()
						|| String.valueOf(r.get("voucherNo")).toLowerCase().contains(voucherNo.trim().toLowerCase()))
				.filter(r -> moduleFilter == null || moduleFilter.trim().isEmpty()
						|| "ALL".equalsIgnoreCase(moduleFilter.trim())
						|| String.valueOf(r.get("sourceModule")).equalsIgnoreCase(moduleFilter.trim()))
				.filter(r -> matchesBranch(String.valueOf(r.get("branchName")), branchName))
				.filter(r -> matchesDateRange(String.valueOf(r.get("entryDate")), fromDate, toDate))
				.sorted(Comparator.comparing((Map<String, Object> m) -> String.valueOf(m.get("entryDate"))).reversed()
						.thenComparing(m -> String.valueOf(m.get("voucherNo")), Comparator.reverseOrder()))
				.collect(Collectors.toList());
	}

	@Transactional
	public void deleteUnifiedTransaction(String sourceModule, Long sourceId) {
		if (sourceModule == null || sourceId == null) {
			throw new IllegalArgumentException("sourceModule and sourceId are required.");
		}
		switch (sourceModule.toUpperCase()) {
			case "LEDGER_ENTRY":
				deleteLedgerEntry(sourceId);
				break;
			case "PAYMENT":
				deletePayment(sourceId.intValue());
				break;
			case "RECEIPT":
				deleteReceipt(sourceId);
				break;
			case "TRANSFER":
				deleteTransfer(sourceId);
				break;
			case "JOURNAL":
				deleteJournal(sourceId.intValue());
				break;
			case "CHEQUE":
				deleteCheque(sourceId);
				break;
			case "CONTRA":
				deleteContra(sourceId.intValue());
				break;
			default:
				throw new IllegalArgumentException("Unsupported sourceModule: " + sourceModule);
		}
	}

	// ==================== BANK STATEMENT & LEDGER REPORT ====================

	public Map<String, Object> getBankStatement(String accountNo, String branchName, String fromDate, String toDate) {
		double openingBalance = 0.0;
		String resolvedAccountName = "";

		if (accountNo != null && !accountNo.trim().isEmpty()) {
			String needle = accountNo.trim().toLowerCase();
			Optional<ManageBank> bankOpt = manageBankRepo.findAll().stream()
					.filter(b -> (b.getAccountNo() != null && b.getAccountNo().toLowerCase().contains(needle))
							|| (b.getBankName() != null && b.getBankName().toLowerCase().contains(needle)))
					.findFirst();
			if (bankOpt.isPresent()) {
				openingBalance = parseDoubleSafe(bankOpt.get().getOpeningBalance());
				resolvedAccountName = safeStr(bankOpt.get().getBankName());
			} else {
				Optional<SavingsAccountApplication> saOpt = savingAccountRepo.findAll().stream()
						.filter(s -> s.getAccountNo() != null && s.getAccountNo().toLowerCase().contains(needle))
						.findFirst();
				if (saOpt.isPresent()) {
					openingBalance = parseDoubleSafe(saOpt.get().getOpeningAmount());
					resolvedAccountName = safeStr(saOpt.get().getCustomerName());
				}
			}
		}

		List<Map<String, Object>> txns = getUnifiedTransactions(null, null, branchName, fromDate, toDate);
		if (accountNo != null && !accountNo.trim().isEmpty()) {
			String needle = accountNo.trim().toLowerCase();
			txns = txns.stream()
					.filter(t -> String.valueOf(t.get("accountNo")).toLowerCase().contains(needle)
							|| String.valueOf(t.get("glHead")).toLowerCase().contains(needle)
							|| String.valueOf(t.get("narration")).toLowerCase().contains(needle))
					.collect(Collectors.toList());
		}

		// Sort ascending by date for running balance
		txns.sort(Comparator.comparing(m -> String.valueOf(m.get("entryDate"))));
		double running = 0.0;
		double totalCredit = 0.0;
		double totalDebit = 0.0;
		for (Map<String, Object> row : txns) {
			double amt = ((Number) row.get("amount")).doubleValue();
			String drCr = String.valueOf(row.get("drCr"));
			double cr = "CREDIT".equalsIgnoreCase(drCr) ? amt : 0.0;
			double dr = "DEBIT".equalsIgnoreCase(drCr) ? amt : 0.0;
			running += (cr - dr);
			totalCredit += cr;
			totalDebit += dr;
			row.put("credit", cr);
			row.put("debit", dr);
			row.put("runningBalance", running);
		}

		Map<String, Object> res = new LinkedHashMap<>();
		res.put("accountNo", safeStr(accountNo));
		res.put("accountName", resolvedAccountName);
		res.put("currentBalance", openingBalance);
		res.put("totalCredit", totalCredit);
		res.put("totalDebit", totalDebit);
		res.put("rows", txns);
		return res;
	}

	public Map<String, Object> getLedgerReport(String ledgerName, String branchName, String fromDate, String toDate) {
		List<Map<String, Object>> txns = getUnifiedTransactions(null, null, branchName, fromDate, toDate);
		if (ledgerName != null && !ledgerName.trim().isEmpty() && !"ALL".equalsIgnoreCase(ledgerName.trim())) {
			String needle = ledgerName.trim().toLowerCase();
			txns = txns.stream()
					.filter(t -> String.valueOf(t.get("glHead")).toLowerCase().contains(needle)
							|| String.valueOf(t.get("accountHolder")).toLowerCase().contains(needle))
					.collect(Collectors.toList());
		}

		double totalCredit = 0.0;
		double totalDebit = 0.0;
		for (Map<String, Object> row : txns) {
			double amt = ((Number) row.get("amount")).doubleValue();
			String drCr = String.valueOf(row.get("drCr"));
			if ("CREDIT".equalsIgnoreCase(drCr)) {
				totalCredit += amt;
			} else if ("DEBIT".equalsIgnoreCase(drCr)) {
				totalDebit += amt;
			} else {
				totalDebit += amt;
				totalCredit += amt;
			}
		}

		Map<String, Object> res = new LinkedHashMap<>();
		res.put("ledgerName", safeStr(ledgerName));
		res.put("totalCredit", totalCredit);
		res.put("totalDebit", totalDebit);
		res.put("netBalance", totalCredit - totalDebit);
		res.put("rows", txns);
		return res;
	}

	// ==================== INTERNAL HELPERS ====================

	private Double applySavingsAccountDelta(String accountNo, double delta) {
		if (accountNo == null || accountNo.trim().isEmpty()) {
			return null;
		}
		String needle = accountNo.trim().toLowerCase();
		Optional<SavingsAccountApplication> saOpt = savingAccountRepo.findAll().stream()
				.filter(sa -> sa.getAccountNo() != null && sa.getAccountNo().trim().toLowerCase().equals(needle))
				.findFirst();
		if (!saOpt.isPresent()) {
			return null;
		}
		SavingsAccountApplication sa = saOpt.get();
		double current = parseDoubleSafe(sa.getOpeningAmount());
		double next = current + delta;
		if (delta < 0 && next < 0) {
			throw new IllegalArgumentException(
					"Insufficient balance in account " + sa.getAccountNo() + ". Available balance: " + current);
		}
		sa.setOpeningAmount(String.format("%.2f", next));
		savingAccountRepo.save(sa);
		return next;
	}

	private void applyBankDelta(String bankOrCash, double delta) {
		if (bankOrCash == null || bankOrCash.trim().isEmpty() || "Cash".equalsIgnoreCase(bankOrCash.trim())) {
			return;
		}
		String needle = bankOrCash.trim().toLowerCase();
		manageBankRepo.findAll().stream()
				.filter(b -> (b.getBankName() != null && b.getBankName().trim().toLowerCase().equals(needle))
						|| (b.getAccountNo() != null && b.getAccountNo().trim().toLowerCase().equals(needle))
						|| (b.getBankId() != null && b.getBankId().trim().toLowerCase().equals(needle)))
				.findFirst()
				.ifPresent(b -> {
					double current = parseDoubleSafe(b.getOpeningBalance());
					b.setOpeningBalance(String.format("%.2f", current + delta));
					manageBankRepo.save(b);
				});
	}

	private boolean matchesBranch(String actual, String filter) {
		if (filter == null || filter.trim().isEmpty() || "ALL".equalsIgnoreCase(filter.trim())
				|| filter.trim().toLowerCase().startsWith("select")) {
			return true;
		}
		return actual != null && actual.trim().equalsIgnoreCase(filter.trim());
	}

	private boolean matchesDateRange(String actualDate, String fromDate, String toDate) {
		String d = safeStr(actualDate);
		if ((fromDate == null || fromDate.trim().isEmpty()) && (toDate == null || toDate.trim().isEmpty())) {
			return true;
		}
		if (d.isEmpty()) {
			return false;
		}
		if (fromDate != null && !fromDate.trim().isEmpty() && d.compareTo(fromDate.trim()) < 0) {
			return false;
		}
		if (toDate != null && !toDate.trim().isEmpty() && d.compareTo(toDate.trim()) > 0) {
			return false;
		}
		return true;
	}

	private String normalizeCrDr(String raw) {
		String s = safeStr(raw).toUpperCase();
		if (s.startsWith("DR") || s.contains("DEBIT") || s.contains("WITHDRAW")) {
			return "DEBIT";
		}
		return "CREDIT";
	}

	private double parseDoubleSafe(String value) {
		if (value == null || value.trim().isEmpty()) {
			return 0.0;
		}
		try {
			return Double.parseDouble(value.trim());
		} catch (NumberFormatException ex) {
			return 0.0;
		}
	}

	private String safeStr(String s) {
		return Objects.toString(s, "").trim();
	}
}
