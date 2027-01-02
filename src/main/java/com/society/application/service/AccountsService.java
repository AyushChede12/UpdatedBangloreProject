package com.society.application.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.society.application.model.AccountChequeClearing;
import com.society.application.model.AccountIncentivePayment;
import com.society.application.model.AccountLedgerEntry;
import com.society.application.model.AccountLegMaster;
import com.society.application.model.AccountMisInterestPayment;
import com.society.application.model.AccountReceipt;
import com.society.application.model.AccountTransaction;
import com.society.application.model.AccountTransfer;
import com.society.application.model.AddBranch;
import com.society.application.model.AddFinancialConsultant;
import com.society.application.model.AddInvestment;
import com.society.application.model.BankTransaction;
import com.society.application.model.ClientMaster;
import com.society.application.model.ContraEntry;
import com.society.application.model.Employee;
import com.society.application.model.JournalEntry;
import com.society.application.model.ManageBank;
import com.society.application.model.MandateDepositToBank;
import com.society.application.model.PaymentEntry2Modal;
import com.society.application.model.SavingsAccountApplication;
import com.society.application.repository.AccountChequeClearingRepo;
import com.society.application.repository.AccountIncentivePaymentRepo;
import com.society.application.repository.AccountLedgerEntryRepo;
import com.society.application.repository.AccountLegMasterRepo;
import com.society.application.repository.AccountMisInterestPaymentRepo;
import com.society.application.repository.AccountReceiptRepo;
import com.society.application.repository.AccountTransactionRepo;
import com.society.application.repository.AccountTransferRepo;
import com.society.application.repository.AddBranchRepo;
import com.society.application.repository.BankTransactionRepo;
import com.society.application.repository.ClientMasterRepo;
import com.society.application.repository.ContraEntryRepo;
import com.society.application.repository.FinancialConsultantRepo;
import com.society.application.repository.JournalEntryRepo;
import com.society.application.repository.ManageBankRepo;
import com.society.application.repository.MandateDepositToBankRepo;
import com.society.application.repository.OutgoingPaymentRepo;
import com.society.application.repository.SavingAccountRepo;
import com.society.application.repository.ContraEntryRepo;
import com.society.application.repository.JournalEntryRepo;
import com.society.application.repository.ManageBankRepo;
import com.society.application.repository.OutgoingPaymentRepo;
import com.society.application.repository.SavingAccountRepo;

@Service
public class AccountsService {

	private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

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
	private AccountTransactionRepo accountTransactionRepo;

	@Autowired
	private BankTransactionRepo bankTransactionRepo;

	@Autowired
	private AddBranchRepo addBranchRepo;

	@Autowired
	private ManageBankRepo manageBankRepo;

	@Autowired
	private SavingAccountRepo savingAccountRepo;

	@Autowired
	private ClientMasterRepo clientMasterRepo;

	@Autowired
	private AccountIncentivePaymentRepo incentivePaymentRepo;

	@Autowired
	private AccountMisInterestPaymentRepo misInterestPaymentRepo;

	@Autowired
	private MandateDepositToBankRepo mandateDepositRepo;

	@Autowired
	private FinancialConsultantRepo financialConsultantRepo;

	@PersistenceContext
	private EntityManager entityManager;

	private volatile boolean backfillCompleted = false;

	// ==================== PRECISION ARITHMETIC HELPERS ====================

	private BigDecimal bd(double value) {
		return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP);
	}

	private double round2(double value) {
		return bd(value).doubleValue();
	}

	private double add2(double a, double b) {
		return bd(a).add(bd(b)).doubleValue();
	}

	private double sub2(double a, double b) {
		return bd(a).subtract(bd(b)).doubleValue();
	}

	private static class BalanceChange {
		final boolean found;
		final double openingBalance;
		final double closingBalance;
		final SavingsAccountApplication savings;
		final ManageBank bank;

		BalanceChange(boolean found, double openingBalance, double closingBalance,
				SavingsAccountApplication savings, ManageBank bank) {
			this.found = found;
			this.openingBalance = openingBalance;
			this.closingBalance = closingBalance;
			this.savings = savings;
			this.bank = bank;
		}
	}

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
		map.put("balance", round2(parseDoubleSafe(sa.getOpeningAmount())));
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
		BigDecimal sum = accountReceiptRepo.findAll().stream()
				.filter(r -> r.getAccountNo() != null && r.getAccountNo().trim().toLowerCase().equals(acc))
				.filter(r -> "PENDING".equalsIgnoreCase(r.getStatus()) || "UNCLEAR".equalsIgnoreCase(r.getStatus()))
				.map(r -> bd(r.getAmount() != null ? r.getAmount() : 0.0))
				.reduce(BigDecimal.ZERO, BigDecimal::add);
		return sum.setScale(2, RoundingMode.HALF_UP).doubleValue();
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
		nums.put("incentiveVoucherNo", String.format("INC-%s-%04d", ym, incentivePaymentRepo.count() + 1));
		nums.put("misVoucherNo", String.format("MIS-%s-%04d", ym, misInterestPaymentRepo.count() + 1));
		nums.put("mandateVoucherNo", String.format("MND-%s-%04d", ym, mandateDepositRepo.count() + 1));
		nums.put("accountTxnVoucherNo", String.format("ACT-%s-%04d", ym, accountTransactionRepo.count() + 1));
		nums.put("bankTxnVoucherNo", String.format("BNK-%s-%04d", ym, bankTransactionRepo.count() + 1));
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

	public AccountLegMaster getLedgerById(int id) {
		return accountLegMasterRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Ledger not found with ID: " + id));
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
	public AccountLegMaster updateLedger(int id, AccountLegMaster req) {
		getLedgerById(id);
		req.setId(id);
		return saveLedger(req);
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

	public AccountLedgerEntry getLedgerEntryById(Long id) {
		return ledgerEntryRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Cashier entry not found with ID: " + id));
	}

	@Transactional
	public AccountLedgerEntry saveLedgerEntry(AccountLedgerEntry entry) {
		validateLedgerEntry(entry);
		String type = normalizeCrDr(entry.getPaymentType());
		entry.setPaymentType(type);
		double amt = round2(entry.getAmount());
		double penalty = round2(entry.getPenaltyAmount() != null ? entry.getPenaltyAmount() : 0.0);
		entry.setAmount(amt);
		entry.setPenaltyAmount(penalty);

		double delta = "DEBIT".equals(type) ? -add2(amt, penalty) : amt;
		BalanceChange bc = applySavingsAccountDelta(entry.getAccountNo(), delta);
		if (bc.found) {
			entry.setBalance(bc.closingBalance);
		} else {
			double open = round2(entry.getBalance() != null ? entry.getBalance() : 0.0);
			entry.setBalance(add2(open, delta));
		}

		if (entry.getCreatedBy() == null || entry.getCreatedBy().trim().isEmpty()) {
			entry.setCreatedBy("Admin");
		}
		AccountLedgerEntry saved = ledgerEntryRepo.save(entry);
		syncLedgerEntryCommonTables(saved, bc);
		return saved;
	}

	@Transactional
	public AccountLedgerEntry updateLedgerEntry(Long id, AccountLedgerEntry req) {
		AccountLedgerEntry existing = getLedgerEntryById(id);
		// Reverse old balance effect first
		double oldAmt = round2(existing.getAmount() != null ? existing.getAmount() : 0.0);
		double oldPen = round2(existing.getPenaltyAmount() != null ? existing.getPenaltyAmount() : 0.0);
		double reverseDelta = "DEBIT".equalsIgnoreCase(existing.getPaymentType()) ? add2(oldAmt, oldPen) : -oldAmt;
		applySavingsAccountDelta(existing.getAccountNo(), reverseDelta);
		deleteSyncedRows("LEDGER_ENTRY", id);

		req.setId(id);
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		if (req.getScrollNo() == null || req.getScrollNo().trim().isEmpty()) {
			req.setScrollNo(existing.getScrollNo());
		}
		return saveLedgerEntry(req);
	}

	@Transactional
	public void deleteLedgerEntry(Long id) {
		AccountLedgerEntry entry = getLedgerEntryById(id);
		double penalty = round2(entry.getPenaltyAmount() != null ? entry.getPenaltyAmount() : 0.0);
		double amt = round2(entry.getAmount() != null ? entry.getAmount() : 0.0);
		double reverseDelta = "DEBIT".equalsIgnoreCase(entry.getPaymentType()) ? add2(amt, penalty) : -amt;
		applySavingsAccountDelta(entry.getAccountNo(), reverseDelta);
		deleteSyncedRows("LEDGER_ENTRY", id);
		ledgerEntryRepo.deleteById(id);
	}

	private void validateLedgerEntry(AccountLedgerEntry entry) {
		if (entry.getAmount() == null || entry.getAmount() <= 0) {
			throw new IllegalArgumentException("Transaction amount must be greater than zero.");
		}
		if (entry.getPenaltyAmount() != null && entry.getPenaltyAmount() < 0) {
			throw new IllegalArgumentException("Penalty amount cannot be negative.");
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
	}

	private void syncLedgerEntryCommonTables(AccountLedgerEntry e, BalanceChange bc) {
		double amt = round2(e.getAmount() != null ? e.getAmount() : 0.0);
		double penalty = round2(e.getPenaltyAmount() != null ? e.getPenaltyAmount() : 0.0);
		boolean isDebit = "DEBIT".equalsIgnoreCase(e.getPaymentType());
		double open = bc.found ? bc.openingBalance : sub2(round2(e.getBalance() != null ? e.getBalance() : 0.0), isDebit ? -add2(amt, penalty) : amt);
		double close = bc.found ? bc.closingBalance : round2(e.getBalance() != null ? e.getBalance() : 0.0);

		AccountTransaction at = new AccountTransaction();
		at.setVoucherNo(safeStr(e.getVoucherNo()));
		at.setScrollNo(safeStr(e.getScrollNo()));
		at.setTxnDate(safeStr(e.getEntryDate()));
		at.setSourceModule("LEDGER_ENTRY");
		at.setSourceId(e.getId());
		at.setBranchCode(safeStr(e.getBranchCode()));
		at.setBranchName(safeStr(e.getBranchName()));
		at.setGlHeadNo(safeStr(e.getGlHeadNo()));
		at.setGlHeadName(safeStr(e.getGlHeadName()));
		at.setContraGlHeadName("Cash in Hand");
		at.setAccountNo(safeStr(e.getAccountNo()));
		at.setAccountHolder(safeStr(e.getAccountHolder()));
		at.setTransactionType(isDebit ? "DEBIT" : "CREDIT");
		at.setDebitAmount(isDebit ? add2(amt, penalty) : 0.0);
		at.setCreditAmount(isDebit ? 0.0 : amt);
		at.setPenaltyAmount(penalty);
		at.setNetAmount(isDebit ? add2(amt, penalty) : amt);
		at.setOpeningBalance(open);
		at.setClosingBalance(close);
		at.setPaymentMode("CASH");
		at.setStatus("POSTED");
		at.setNarration(safeStr(e.getNarration()).isEmpty() ? safeStr(e.getSpecialInstruction()) : safeStr(e.getNarration()));
		at.setCreatedBy(safeStr(e.getCreatedBy()));
		at.setCreatedAt(nowTs());
		at.setUpdatedAt(nowTs());
		accountTransactionRepo.save(at);

		if (bc.found || !safeStr(e.getAccountNo()).isEmpty()) {
			BankTransaction bt = new BankTransaction();
			bt.setVoucherNo(safeStr(e.getVoucherNo()));
			bt.setTxnDate(safeStr(e.getEntryDate()));
			bt.setSourceModule("LEDGER_ENTRY");
			bt.setSourceId(e.getId());
			bt.setBranchCode(safeStr(e.getBranchCode()));
			bt.setBranchName(safeStr(e.getBranchName()));
			bt.setBankName("Cash Counter");
			bt.setCustomerAccountNo(safeStr(e.getAccountNo()));
			bt.setCustomerName(safeStr(e.getAccountHolder()));
			bt.setGlHeadNo(safeStr(e.getGlHeadNo()));
			bt.setGlHeadName(safeStr(e.getGlHeadName()));
			bt.setTransactionType(isDebit ? "DEBIT" : "CREDIT");
			bt.setDebitAmount(isDebit ? add2(amt, penalty) : 0.0);
			bt.setCreditAmount(isDebit ? 0.0 : amt);
			bt.setUnclearedAmount(0.0);
			bt.setOpeningBalance(open);
			bt.setClosingBalance(close);
			bt.setInstrumentType("CASH");
			bt.setInstrumentDate(safeStr(e.getEntryDate()));
			bt.setStatus("POSTED");
			bt.setRemarks(safeStr(e.getNarration()));
			bt.setCreatedBy(safeStr(e.getCreatedBy()));
			bt.setCreatedAt(nowTs());
			bt.setUpdatedAt(nowTs());
			bankTransactionRepo.save(bt);
		}
	}

	// ==================== OUTGOING PAYMENT ====================

	public List<PaymentEntry2Modal> getAllPayments(String branchName, String fromDate, String toDate) {
		return outgoingPaymentRepo.findAllByOrderByIdDesc().stream()
				.filter(p -> matchesBranch(p.getSelectbranch(), branchName))
				.filter(p -> matchesDateRange(p.getTxndate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	public PaymentEntry2Modal getPaymentById(int id) {
		return outgoingPaymentRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Payment entry not found with ID: " + id));
	}

	@Transactional
	public PaymentEntry2Modal savePayment(PaymentEntry2Modal req) {
		double amt = round2(parseDoubleSafe(req.getAmount()));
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
		req.setAmount(String.format(Locale.US, "%.2f", amt));
		req.setCreatedDt(LocalDate.now().toString());

		BalanceChange bankDelta = applyBankDelta(req.getSelectledger(), -amt);
		PaymentEntry2Modal saved = outgoingPaymentRepo.save(req);
		syncPaymentCommonTables(saved, amt, bankDelta);
		return saved;
	}

	@Transactional
	public PaymentEntry2Modal updatePayment(int id, PaymentEntry2Modal req) {
		PaymentEntry2Modal existing = getPaymentById(id);
		double oldAmt = round2(parseDoubleSafe(existing.getAmount()));
		applyBankDelta(existing.getSelectledger(), oldAmt);
		deleteSyncedRows("PAYMENT", Long.valueOf(id));

		req.setId(id);
		if (req.getReciept() == null || req.getReciept().trim().isEmpty()) {
			req.setReciept(existing.getReciept());
		}
		return savePayment(req);
	}

	@Transactional
	public void deletePayment(int id) {
		PaymentEntry2Modal existing = getPaymentById(id);
		double oldAmt = round2(parseDoubleSafe(existing.getAmount()));
		applyBankDelta(existing.getSelectledger(), oldAmt);
		deleteSyncedRows("PAYMENT", Long.valueOf(id));
		outgoingPaymentRepo.deleteById(id);
	}

	private void syncPaymentCommonTables(PaymentEntry2Modal p, double amt, BalanceChange bankDelta) {
		Long sid = Long.valueOf(p.getId());
		String mode = safeStr(p.getDtransfer()).isEmpty() ? "CASH" : safeStr(p.getDtransfer()).toUpperCase();

		// Double-entry leg 1: Debit Destination Ledger
		AccountTransaction drRow = new AccountTransaction();
		drRow.setVoucherNo(safeStr(p.getReciept()));
		drRow.setTxnDate(safeStr(p.getTxndate()));
		drRow.setSourceModule("PAYMENT");
		drRow.setSourceId(sid);
		drRow.setBranchName(safeStr(p.getSelectbranch()));
		drRow.setGlHeadName(safeStr(p.getSelectype()));
		drRow.setContraGlHeadName(safeStr(p.getSelectledger()));
		drRow.setAccountHolder(safeStr(p.getSelectype()));
		drRow.setTransactionType("DEBIT");
		drRow.setDebitAmount(amt);
		drRow.setCreditAmount(0.0);
		drRow.setPenaltyAmount(0.0);
		drRow.setNetAmount(amt);
		drRow.setOpeningBalance(0.0);
		drRow.setClosingBalance(amt);
		drRow.setPaymentMode(mode);
		drRow.setStatus("PAID");
		drRow.setNarration(safeStr(p.getNarration()));
		drRow.setCreatedBy(safeStr(p.getCreatedBy()));
		drRow.setCreatedAt(nowTs());
		drRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(drRow);

		// Double-entry leg 2: Credit Source Ledger (Cash / Bank)
		AccountTransaction crRow = new AccountTransaction();
		crRow.setVoucherNo(safeStr(p.getReciept()));
		crRow.setTxnDate(safeStr(p.getTxndate()));
		crRow.setSourceModule("PAYMENT");
		crRow.setSourceId(sid);
		crRow.setBranchName(safeStr(p.getSelectbranch()));
		crRow.setGlHeadName(safeStr(p.getSelectledger()));
		crRow.setContraGlHeadName(safeStr(p.getSelectype()));
		crRow.setAccountHolder(safeStr(p.getSelectledger()));
		crRow.setTransactionType("CREDIT");
		crRow.setDebitAmount(0.0);
		crRow.setCreditAmount(amt);
		crRow.setPenaltyAmount(0.0);
		crRow.setNetAmount(amt);
		crRow.setOpeningBalance(bankDelta.found ? bankDelta.openingBalance : 0.0);
		crRow.setClosingBalance(bankDelta.found ? bankDelta.closingBalance : 0.0);
		crRow.setPaymentMode(mode);
		crRow.setStatus("PAID");
		crRow.setNarration(safeStr(p.getNarration()));
		crRow.setCreatedBy(safeStr(p.getCreatedBy()));
		crRow.setCreatedAt(nowTs());
		crRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(crRow);

		boolean bankMode = bankDelta.found || !mode.equalsIgnoreCase("CASH")
				|| safeStr(p.getSelectledger()).toLowerCase().contains("bank");
		if (bankMode) {
			BankTransaction bt = new BankTransaction();
			bt.setVoucherNo(safeStr(p.getReciept()));
			bt.setTxnDate(safeStr(p.getTxndate()));
			bt.setSourceModule("PAYMENT");
			bt.setSourceId(sid);
			bt.setBranchName(safeStr(p.getSelectbranch()));
			bt.setBankId(bankDelta.bank != null ? safeStr(bankDelta.bank.getBankId()) : "");
			bt.setBankName(bankDelta.bank != null ? safeStr(bankDelta.bank.getBankName()) : safeStr(p.getSelectledger()));
			bt.setBankAccountNo(bankDelta.bank != null ? safeStr(bankDelta.bank.getAccountNo()) : "");
			bt.setGlHeadName(safeStr(p.getSelectype()));
			bt.setTransactionType("DEBIT");
			bt.setDebitAmount(amt);
			bt.setCreditAmount(0.0);
			bt.setUnclearedAmount(0.0);
			bt.setOpeningBalance(bankDelta.found ? bankDelta.openingBalance : 0.0);
			bt.setClosingBalance(bankDelta.found ? bankDelta.closingBalance : 0.0);
			bt.setInstrumentType(mode);
			bt.setInstrumentDate(safeStr(p.getTxndate()));
			bt.setStatus("PAID");
			bt.setRemarks(safeStr(p.getNarration()));
			bt.setCreatedBy(safeStr(p.getCreatedBy()));
			bt.setCreatedAt(nowTs());
			bt.setUpdatedAt(nowTs());
			bankTransactionRepo.save(bt);
		}
	}

	// ==================== INCOMING RECEIPT ====================

	public List<AccountReceipt> getAllReceipts(String branchName, String fromDate, String toDate) {
		return accountReceiptRepo.findAllByOrderByIdDesc().stream()
				.filter(r -> matchesBranch(r.getBranchName(), branchName))
				.filter(r -> matchesDateRange(r.getEntryDate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	public AccountReceipt getReceiptById(Long id) {
		return accountReceiptRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Receipt not found with ID: " + id));
	}

	@Transactional
	public AccountReceipt saveReceipt(AccountReceipt req) {
		if (req.getAmount() == null || req.getAmount() <= 0) {
			throw new IllegalArgumentException("Receipt amount must be greater than zero.");
		}
		double amt = round2(req.getAmount());
		req.setAmount(amt);
		if (req.getInstrumentAmount() == null || req.getInstrumentAmount() <= 0) {
			req.setInstrumentAmount(amt);
		} else {
			req.setInstrumentAmount(round2(req.getInstrumentAmount()));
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
		String status = (req.getStatus() != null && !req.getStatus().trim().isEmpty())
				? req.getStatus().trim().toUpperCase()
				: (isChequeOrDd ? "PENDING" : "CLEARED");
		req.setStatus(status);

		String txType = normalizeCrDr(req.getTransactionType());
		req.setTransactionType(txType);

		BalanceChange savingsChange = new BalanceChange(false, 0.0, 0.0, null, null);
		BalanceChange bankChange = new BalanceChange(false, 0.0, 0.0, null, null);
		if ("CLEARED".equals(status)) {
			double delta = "DEBIT".equals(txType) ? -amt : amt;
			savingsChange = applySavingsAccountDelta(req.getAccountNo(), delta);
			if (savingsChange.found) {
				req.setAccountBalance(savingsChange.closingBalance);
			}
			bankChange = applyBankDelta(req.getBankOrCash(), delta);
			if (bankChange.found) {
				req.setSourceBalance(bankChange.closingBalance);
			}
			req.setUnclearBalance(getUnclearBalance(req.getAccountNo()));
		} else {
			double existingUnclear = getUnclearBalance(req.getAccountNo());
			req.setUnclearBalance(add2(existingUnclear, amt));
		}

		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		AccountReceipt saved = accountReceiptRepo.save(req);
		syncReceiptCommonTables(saved, savingsChange, bankChange);
		return saved;
	}

	@Transactional
	public AccountReceipt updateReceipt(Long id, AccountReceipt req) {
		AccountReceipt existing = getReceiptById(id);
		if ("CLEARED".equalsIgnoreCase(existing.getStatus())) {
			double amt = round2(existing.getAmount() != null ? existing.getAmount() : 0.0);
			double reverseDelta = "DEBIT".equalsIgnoreCase(existing.getTransactionType()) ? amt : -amt;
			applySavingsAccountDelta(existing.getAccountNo(), reverseDelta);
			applyBankDelta(existing.getBankOrCash(), reverseDelta);
		}
		deleteSyncedRows("RECEIPT", id);

		req.setId(id);
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		if (req.getScrollNo() == null || req.getScrollNo().trim().isEmpty()) {
			req.setScrollNo(existing.getScrollNo());
		}
		req.setStatus(null);
		return saveReceipt(req);
	}

	@Transactional
	public void deleteReceipt(Long id) {
		AccountReceipt receipt = getReceiptById(id);
		if ("CLEARED".equalsIgnoreCase(receipt.getStatus())) {
			double amt = round2(receipt.getAmount() != null ? receipt.getAmount() : 0.0);
			double reverseDelta = "DEBIT".equalsIgnoreCase(receipt.getTransactionType()) ? amt : -amt;
			applySavingsAccountDelta(receipt.getAccountNo(), reverseDelta);
			applyBankDelta(receipt.getBankOrCash(), reverseDelta);
		}
		deleteSyncedRows("RECEIPT", id);
		accountReceiptRepo.deleteById(id);
	}

	private void syncReceiptCommonTables(AccountReceipt r, BalanceChange sc, BalanceChange bc) {
		double amt = round2(r.getAmount() != null ? r.getAmount() : 0.0);
		boolean isDebit = "DEBIT".equalsIgnoreCase(r.getTransactionType());
		String mode = safeStr(r.getInstrumentType()).isEmpty() ? safeStr(r.getModeCashBank()).toUpperCase()
				: safeStr(r.getInstrumentType()).toUpperCase();
		double open = sc.found ? sc.openingBalance : (bc.found ? bc.openingBalance : 0.0);
		double close = sc.found ? sc.closingBalance : (bc.found ? bc.closingBalance : 0.0);

		AccountTransaction at = new AccountTransaction();
		at.setVoucherNo(safeStr(r.getVoucherNo()));
		at.setScrollNo(safeStr(r.getScrollNo()));
		at.setTxnDate(safeStr(r.getEntryDate()));
		at.setSourceModule("RECEIPT");
		at.setSourceId(r.getId());
		at.setBranchCode(safeStr(r.getBranchCode()));
		at.setBranchName(safeStr(r.getBranchName()));
		at.setGlHeadNo(safeStr(r.getGlHeadNo()));
		at.setGlHeadName(safeStr(r.getGlHeadName()));
		at.setContraGlHeadName(safeStr(r.getBankOrCash()));
		at.setAccountNo(safeStr(r.getAccountNo()));
		at.setAccountHolder(safeStr(r.getAccountHolder()));
		at.setTransactionType(isDebit ? "DEBIT" : "CREDIT");
		at.setDebitAmount(isDebit ? amt : 0.0);
		at.setCreditAmount(isDebit ? 0.0 : amt);
		at.setPenaltyAmount(0.0);
		at.setNetAmount(amt);
		at.setOpeningBalance(open);
		at.setClosingBalance(close);
		at.setPaymentMode(mode);
		at.setStatus(safeStr(r.getStatus()));
		at.setNarration(safeStr(r.getDetails()));
		at.setCreatedBy(safeStr(r.getCreatedBy()));
		at.setCreatedAt(nowTs());
		at.setUpdatedAt(nowTs());
		accountTransactionRepo.save(at);

		BankTransaction bt = new BankTransaction();
		bt.setVoucherNo(safeStr(r.getVoucherNo()));
		bt.setTxnDate(safeStr(r.getEntryDate()));
		bt.setSourceModule("RECEIPT");
		bt.setSourceId(r.getId());
		bt.setBranchCode(safeStr(r.getBranchCode()));
		bt.setBranchName(safeStr(r.getBranchName()));
		bt.setBankId(bc.bank != null ? safeStr(bc.bank.getBankId()) : "");
		bt.setBankName(bc.bank != null ? safeStr(bc.bank.getBankName()) : safeStr(r.getBankOrCash()));
		bt.setBankAccountNo(bc.bank != null ? safeStr(bc.bank.getAccountNo()) : "");
		bt.setCustomerAccountNo(safeStr(r.getAccountNo()));
		bt.setCustomerName(safeStr(r.getAccountHolder()));
		bt.setGlHeadNo(safeStr(r.getGlHeadNo()));
		bt.setGlHeadName(safeStr(r.getGlHeadName()));
		bt.setTransactionType(isDebit ? "DEBIT" : "CREDIT");
		bt.setDebitAmount(isDebit ? amt : 0.0);
		bt.setCreditAmount(isDebit ? 0.0 : amt);
		bt.setUnclearedAmount("PENDING".equalsIgnoreCase(r.getStatus()) ? amt : 0.0);
		bt.setOpeningBalance(open);
		bt.setClosingBalance(close);
		bt.setInstrumentType(safeStr(r.getInstrumentType()).isEmpty() ? safeStr(r.getModeCashBank()) : safeStr(r.getInstrumentType()));
		bt.setInstrumentNo(safeStr(r.getInstrumentNo()));
		bt.setInstrumentDate(safeStr(r.getInstrumentDate()));
		bt.setStatus(safeStr(r.getStatus()));
		bt.setRemarks(safeStr(r.getDetails()));
		bt.setCreatedBy(safeStr(r.getCreatedBy()));
		bt.setCreatedAt(nowTs());
		bt.setUpdatedAt(nowTs());
		bankTransactionRepo.save(bt);
	}

	// ==================== CASH / ACCOUNT TRANSFER ====================

	public List<AccountTransfer> getAllTransfers() {
		return accountTransferRepo.findAllByOrderByIdDesc();
	}

	public AccountTransfer getTransferById(Long id) {
		return accountTransferRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Transfer not found with ID: " + id));
	}

	@Transactional
	public AccountTransfer saveTransfer(AccountTransfer req) {
		if (req.getTransAmount() == null || req.getTransAmount() <= 0) {
			throw new IllegalArgumentException("Transfer amount must be greater than zero.");
		}
		double amt = round2(req.getTransAmount());
		req.setTransAmount(amt);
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

		BalanceChange srcChange = applySavingsAccountDelta(req.getAccountNo(), -amt);
		if (srcChange.found) {
			req.setBalance(srcChange.closingBalance);
		} else {
			double open = round2(req.getBalance() != null ? req.getBalance() : 0.0);
			req.setBalance(sub2(open, amt));
		}

		BalanceChange dstChange = new BalanceChange(false, 0.0, 0.0, null, null);
		if (req.getToAccountNo() != null && !req.getToAccountNo().trim().isEmpty()) {
			dstChange = applySavingsAccountDelta(req.getToAccountNo(), amt);
		}

		req.setStatus("COMPLETED");
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		AccountTransfer saved = accountTransferRepo.save(req);
		syncTransferCommonTables(saved, srcChange, dstChange);
		return saved;
	}

	@Transactional
	public AccountTransfer updateTransfer(Long id, AccountTransfer req) {
		AccountTransfer existing = getTransferById(id);
		double oldAmt = round2(existing.getTransAmount() != null ? existing.getTransAmount() : 0.0);
		if (existing.getToAccountNo() != null && !existing.getToAccountNo().trim().isEmpty()) {
			applySavingsAccountDelta(existing.getToAccountNo(), -oldAmt);
		}
		applySavingsAccountDelta(existing.getAccountNo(), oldAmt);
		deleteSyncedRows("TRANSFER", id);

		req.setId(id);
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		return saveTransfer(req);
	}

	@Transactional
	public void deleteTransfer(Long id) {
		AccountTransfer transfer = getTransferById(id);
		double amt = round2(transfer.getTransAmount() != null ? transfer.getTransAmount() : 0.0);
		if (transfer.getToAccountNo() != null && !transfer.getToAccountNo().trim().isEmpty()) {
			applySavingsAccountDelta(transfer.getToAccountNo(), -amt);
		}
		applySavingsAccountDelta(transfer.getAccountNo(), amt);
		deleteSyncedRows("TRANSFER", id);
		accountTransferRepo.deleteById(id);
	}

	private void syncTransferCommonTables(AccountTransfer t, BalanceChange srcChange, BalanceChange dstChange) {
		double amt = round2(t.getTransAmount() != null ? t.getTransAmount() : 0.0);
		double srcOpen = srcChange.found ? srcChange.openingBalance : add2(round2(t.getBalance() != null ? t.getBalance() : 0.0), amt);
		double srcClose = srcChange.found ? srcChange.closingBalance : round2(t.getBalance() != null ? t.getBalance() : 0.0);

		AccountTransaction atDr = new AccountTransaction();
		atDr.setVoucherNo(safeStr(t.getVoucherNo()));
		atDr.setTxnDate(safeStr(t.getEntryDate()));
		atDr.setSourceModule("TRANSFER");
		atDr.setSourceId(t.getId());
		atDr.setBranchCode(safeStr(t.getBranchCode()));
		atDr.setBranchName(safeStr(t.getBranchName()));
		atDr.setGlHeadNo(safeStr(t.getGlHeadNo()));
		atDr.setGlHeadName(safeStr(t.getGlHeadName()));
		atDr.setContraGlHeadName(!safeStr(t.getToAccountNo()).isEmpty() ? safeStr(t.getToAccountNo()) : safeStr(t.getToGlHead()));
		atDr.setAccountNo(safeStr(t.getAccountNo()));
		atDr.setAccountHolder(safeStr(t.getAccountHolder()));
		atDr.setTransactionType("DEBIT");
		atDr.setDebitAmount(amt);
		atDr.setCreditAmount(0.0);
		atDr.setPenaltyAmount(0.0);
		atDr.setNetAmount(amt);
		atDr.setOpeningBalance(srcOpen);
		atDr.setClosingBalance(srcClose);
		atDr.setPaymentMode("TRANSFER");
		atDr.setStatus("COMPLETED");
		atDr.setNarration(safeStr(t.getRemarks()));
		atDr.setCreatedBy(safeStr(t.getCreatedBy()));
		atDr.setCreatedAt(nowTs());
		atDr.setUpdatedAt(nowTs());
		accountTransactionRepo.save(atDr);

		BankTransaction btDr = new BankTransaction();
		btDr.setVoucherNo(safeStr(t.getVoucherNo()));
		btDr.setTxnDate(safeStr(t.getEntryDate()));
		btDr.setSourceModule("TRANSFER");
		btDr.setSourceId(t.getId());
		btDr.setBranchCode(safeStr(t.getBranchCode()));
		btDr.setBranchName(safeStr(t.getBranchName()));
		btDr.setBankName("Account Transfer");
		btDr.setCustomerAccountNo(safeStr(t.getAccountNo()));
		btDr.setCustomerName(safeStr(t.getAccountHolder()));
		btDr.setGlHeadNo(safeStr(t.getGlHeadNo()));
		btDr.setGlHeadName(safeStr(t.getGlHeadName()));
		btDr.setTransactionType("DEBIT");
		btDr.setDebitAmount(amt);
		btDr.setCreditAmount(0.0);
		btDr.setUnclearedAmount(0.0);
		btDr.setOpeningBalance(srcOpen);
		btDr.setClosingBalance(srcClose);
		btDr.setInstrumentType("TRANSFER");
		btDr.setInstrumentDate(safeStr(t.getEntryDate()));
		btDr.setStatus("COMPLETED");
		btDr.setRemarks(safeStr(t.getRemarks()));
		btDr.setCreatedBy(safeStr(t.getCreatedBy()));
		btDr.setCreatedAt(nowTs());
		btDr.setUpdatedAt(nowTs());
		bankTransactionRepo.save(btDr);

		if (!safeStr(t.getToAccountNo()).isEmpty()) {
			String dstHolder = dstChange.savings != null ? safeStr(dstChange.savings.getCustomerName()) : safeStr(t.getToAccountNo());
			double dstOpen = dstChange.found ? dstChange.openingBalance : 0.0;
			double dstClose = dstChange.found ? dstChange.closingBalance : amt;

			AccountTransaction atCr = new AccountTransaction();
			atCr.setVoucherNo(safeStr(t.getVoucherNo()));
			atCr.setTxnDate(safeStr(t.getEntryDate()));
			atCr.setSourceModule("TRANSFER");
			atCr.setSourceId(t.getId());
			atCr.setBranchCode(safeStr(t.getBranchCode()));
			atCr.setBranchName(safeStr(t.getBranchName()));
			atCr.setGlHeadNo(safeStr(t.getGlHeadNo()));
			atCr.setGlHeadName(safeStr(t.getGlHeadName()));
			atCr.setContraGlHeadName(safeStr(t.getAccountNo()));
			atCr.setAccountNo(safeStr(t.getToAccountNo()));
			atCr.setAccountHolder(dstHolder);
			atCr.setTransactionType("CREDIT");
			atCr.setDebitAmount(0.0);
			atCr.setCreditAmount(amt);
			atCr.setPenaltyAmount(0.0);
			atCr.setNetAmount(amt);
			atCr.setOpeningBalance(dstOpen);
			atCr.setClosingBalance(dstClose);
			atCr.setPaymentMode("TRANSFER");
			atCr.setStatus("COMPLETED");
			atCr.setNarration("Transfer from " + safeStr(t.getAccountNo()) + " " + safeStr(t.getRemarks()));
			atCr.setCreatedBy(safeStr(t.getCreatedBy()));
			atCr.setCreatedAt(nowTs());
			atCr.setUpdatedAt(nowTs());
			accountTransactionRepo.save(atCr);

			BankTransaction btCr = new BankTransaction();
			btCr.setVoucherNo(safeStr(t.getVoucherNo()));
			btCr.setTxnDate(safeStr(t.getEntryDate()));
			btCr.setSourceModule("TRANSFER");
			btCr.setSourceId(t.getId());
			btCr.setBranchCode(safeStr(t.getBranchCode()));
			btCr.setBranchName(safeStr(t.getBranchName()));
			btCr.setBankName("Account Transfer");
			btCr.setCustomerAccountNo(safeStr(t.getToAccountNo()));
			btCr.setCustomerName(dstHolder);
			btCr.setGlHeadNo(safeStr(t.getGlHeadNo()));
			btCr.setGlHeadName(safeStr(t.getGlHeadName()));
			btCr.setTransactionType("CREDIT");
			btCr.setDebitAmount(0.0);
			btCr.setCreditAmount(amt);
			btCr.setUnclearedAmount(0.0);
			btCr.setOpeningBalance(dstOpen);
			btCr.setClosingBalance(dstClose);
			btCr.setInstrumentType("TRANSFER");
			btCr.setInstrumentDate(safeStr(t.getEntryDate()));
			btCr.setStatus("COMPLETED");
			btCr.setRemarks("Transfer from " + safeStr(t.getAccountNo()) + " " + safeStr(t.getRemarks()));
			btCr.setCreatedBy(safeStr(t.getCreatedBy()));
			btCr.setCreatedAt(nowTs());
			btCr.setUpdatedAt(nowTs());
			bankTransactionRepo.save(btCr);
		}
	}

	// ==================== MANUAL JOURNAL ====================

	public List<JournalEntry> getAllJournals(String branchName, String fromDate, String toDate) {
		return journalEntryRepo.findAllByOrderByIdDesc().stream()
				.filter(j -> matchesBranch(j.getSelectbranch(), branchName))
				.filter(j -> matchesDateRange(j.getTxndate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	public JournalEntry getJournalById(int id) {
		return journalEntryRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Journal entry not found with ID: " + id));
	}

	@Transactional
	public JournalEntry saveJournal(JournalEntry req) {
		double amt = round2(parseDoubleSafe(req.getAmount()));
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
		req.setAmount(String.format(Locale.US, "%.2f", amt));
		req.setCreatedDt(LocalDate.now().toString());
		JournalEntry saved = journalEntryRepo.save(req);
		syncJournalCommonTables(saved, amt);
		return saved;
	}

	@Transactional
	public JournalEntry updateJournal(int id, JournalEntry req) {
		JournalEntry existing = getJournalById(id);
		deleteSyncedRows("JOURNAL", Long.valueOf(id));
		req.setId(id);
		if (req.getReceiptno() == null || req.getReceiptno().trim().isEmpty()) {
			req.setReceiptno(existing.getReceiptno());
		}
		return saveJournal(req);
	}

	@Transactional
	public void deleteJournal(int id) {
		if (!journalEntryRepo.existsById(id)) {
			throw new IllegalArgumentException("Journal entry not found with ID: " + id);
		}
		deleteSyncedRows("JOURNAL", Long.valueOf(id));
		journalEntryRepo.deleteById(id);
	}

	private void syncJournalCommonTables(JournalEntry j, double amt) {
		Long sid = Long.valueOf(j.getId());
		AccountTransaction drRow = new AccountTransaction();
		drRow.setVoucherNo(safeStr(j.getReceiptno()));
		drRow.setTxnDate(safeStr(j.getTxndate()));
		drRow.setSourceModule("JOURNAL");
		drRow.setSourceId(sid);
		drRow.setBranchName(safeStr(j.getSelectbranch()));
		drRow.setGlHeadName(safeStr(j.getSelectdrledger()));
		drRow.setContraGlHeadName(safeStr(j.getSelectcrledger()));
		drRow.setAccountHolder(safeStr(j.getSelectdrledger()));
		drRow.setTransactionType("DEBIT");
		drRow.setDebitAmount(amt);
		drRow.setCreditAmount(0.0);
		drRow.setPenaltyAmount(0.0);
		drRow.setNetAmount(amt);
		drRow.setOpeningBalance(0.0);
		drRow.setClosingBalance(amt);
		drRow.setPaymentMode("JOURNAL");
		drRow.setStatus("POSTED");
		drRow.setNarration(safeStr(j.getRemarks()));
		drRow.setCreatedBy(safeStr(j.getCreatedBy()));
		drRow.setCreatedAt(nowTs());
		drRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(drRow);

		AccountTransaction crRow = new AccountTransaction();
		crRow.setVoucherNo(safeStr(j.getReceiptno()));
		crRow.setTxnDate(safeStr(j.getTxndate()));
		crRow.setSourceModule("JOURNAL");
		crRow.setSourceId(sid);
		crRow.setBranchName(safeStr(j.getSelectbranch()));
		crRow.setGlHeadName(safeStr(j.getSelectcrledger()));
		crRow.setContraGlHeadName(safeStr(j.getSelectdrledger()));
		crRow.setAccountHolder(safeStr(j.getSelectcrledger()));
		crRow.setTransactionType("CREDIT");
		crRow.setDebitAmount(0.0);
		crRow.setCreditAmount(amt);
		crRow.setPenaltyAmount(0.0);
		crRow.setNetAmount(amt);
		crRow.setOpeningBalance(0.0);
		crRow.setClosingBalance(amt);
		crRow.setPaymentMode("JOURNAL");
		crRow.setStatus("POSTED");
		crRow.setNarration(safeStr(j.getRemarks()));
		crRow.setCreatedBy(safeStr(j.getCreatedBy()));
		crRow.setCreatedAt(nowTs());
		crRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(crRow);
	}

	// ==================== CHEQUE CLEARING ====================

	public List<AccountChequeClearing> getAllCheques() {
		return chequeClearingRepo.findAllByOrderByIdDesc();
	}

	public AccountChequeClearing getChequeById(Long id) {
		return chequeClearingRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Cheque entry not found with ID: " + id));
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
		double amt = round2(req.getTransactionAmount());
		req.setTransactionAmount(amt);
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

		syncPendingReceiptOnClearing(req.getChequeNo(), req.getVoucherNo(), status);

		BalanceChange savingsChange = new BalanceChange(false, 0.0, 0.0, null, null);
		BalanceChange bankChange = new BalanceChange(false, 0.0, 0.0, null, null);
		if ("CLEARED".equals(status)) {
			double delta = "DEBIT".equals(txType) ? -amt : amt;
			savingsChange = applySavingsAccountDelta(req.getAccountNo(), delta);
			if (savingsChange.found) {
				req.setBalance(savingsChange.closingBalance);
			}
			bankChange = applyBankDelta(req.getBankOrCash(), delta);
			if (bankChange.found) {
				req.setSourceBalance(bankChange.closingBalance);
			}
		}

		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		AccountChequeClearing saved = chequeClearingRepo.save(req);
		syncChequeCommonTables(saved, savingsChange, bankChange);
		return saved;
	}

	@Transactional
	public AccountChequeClearing updateCheque(Long id, AccountChequeClearing req) {
		AccountChequeClearing existing = getChequeById(id);
		if ("CLEARED".equalsIgnoreCase(existing.getStatus())) {
			double oldAmt = round2(existing.getTransactionAmount() != null ? existing.getTransactionAmount() : 0.0);
			double reverseDelta = "DEBIT".equalsIgnoreCase(existing.getTransactionType()) ? oldAmt : -oldAmt;
			applySavingsAccountDelta(existing.getAccountNo(), reverseDelta);
			applyBankDelta(existing.getBankOrCash(), reverseDelta);
		}
		deleteSyncedRows("CHEQUE", id);
		req.setId(id);
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		if (req.getScrollNo() == null || req.getScrollNo().trim().isEmpty()) {
			req.setScrollNo(existing.getScrollNo());
		}
		return saveChequeClearing(req);
	}

	@Transactional
	public AccountChequeClearing updateChequeStatus(Long id, String status) {
		AccountChequeClearing cheque = getChequeById(id);
		String prevStatus = safeStr(cheque.getStatus()).toUpperCase();
		String newStatus = safeStr(status).toUpperCase();
		if (newStatus.isEmpty()) {
			throw new IllegalArgumentException("New status is required.");
		}

		double amt = round2(cheque.getTransactionAmount() != null ? cheque.getTransactionAmount() : 0.0);
		boolean isDebit = "DEBIT".equalsIgnoreCase(cheque.getTransactionType());

		BalanceChange sc = new BalanceChange(false, 0.0, 0.0, null, null);
		BalanceChange bc = new BalanceChange(false, 0.0, 0.0, null, null);
		if (!"CLEARED".equals(prevStatus) && "CLEARED".equals(newStatus)) {
			double delta = isDebit ? -amt : amt;
			sc = applySavingsAccountDelta(cheque.getAccountNo(), delta);
			if (sc.found) cheque.setBalance(sc.closingBalance);
			bc = applyBankDelta(cheque.getBankOrCash(), delta);
		} else if ("CLEARED".equals(prevStatus) && !"CLEARED".equals(newStatus)) {
			double reverseDelta = isDebit ? amt : -amt;
			sc = applySavingsAccountDelta(cheque.getAccountNo(), reverseDelta);
			if (sc.found) cheque.setBalance(sc.closingBalance);
			bc = applyBankDelta(cheque.getBankOrCash(), reverseDelta);
		}

		cheque.setStatus(newStatus);
		syncPendingReceiptOnClearing(cheque.getChequeNo(), cheque.getVoucherNo(), newStatus);
		AccountChequeClearing saved = chequeClearingRepo.save(cheque);
		deleteSyncedRows("CHEQUE", id);
		syncChequeCommonTables(saved, sc, bc);
		return saved;
	}

	private void syncPendingReceiptOnClearing(String chequeNo, String voucherNo, String newStatus) {
		for (AccountReceipt r : accountReceiptRepo.findAll()) {
			boolean matchCheque = chequeNo != null && !chequeNo.trim().isEmpty()
					&& r.getInstrumentNo() != null
					&& r.getInstrumentNo().trim().equalsIgnoreCase(chequeNo.trim());
			boolean matchVoucher = voucherNo != null && !voucherNo.trim().isEmpty()
					&& r.getVoucherNo() != null
					&& r.getVoucherNo().trim().equalsIgnoreCase(voucherNo.trim());
			if ((matchCheque || matchVoucher) && !newStatus.equalsIgnoreCase(r.getStatus())) {
				r.setStatus(newStatus);
				if ("CLEARED".equalsIgnoreCase(newStatus)) {
					r.setUnclearBalance(0.0);
				}
				accountReceiptRepo.save(r);
				// Keep matching RECEIPT rows in AccountTransaction and BankTransaction synced
				for (AccountTransaction at : accountTransactionRepo.findBySourceModuleAndSourceId("RECEIPT", r.getId())) {
					at.setStatus(newStatus);
					at.setUpdatedAt(nowTs());
					accountTransactionRepo.save(at);
				}
				for (BankTransaction bt : bankTransactionRepo.findBySourceModuleAndSourceId("RECEIPT", r.getId())) {
					bt.setStatus(newStatus);
					if ("CLEARED".equalsIgnoreCase(newStatus)) {
						bt.setUnclearedAmount(0.0);
					}
					bt.setUpdatedAt(nowTs());
					bankTransactionRepo.save(bt);
				}
			}
		}
	}

	@Transactional
	public void deleteCheque(Long id) {
		AccountChequeClearing cheque = getChequeById(id);
		if ("CLEARED".equalsIgnoreCase(cheque.getStatus())) {
			double amt = round2(cheque.getTransactionAmount() != null ? cheque.getTransactionAmount() : 0.0);
			double reverseDelta = "DEBIT".equalsIgnoreCase(cheque.getTransactionType()) ? amt : -amt;
			applySavingsAccountDelta(cheque.getAccountNo(), reverseDelta);
			applyBankDelta(cheque.getBankOrCash(), reverseDelta);
		}
		deleteSyncedRows("CHEQUE", id);
		chequeClearingRepo.deleteById(id);
	}

	private void syncChequeCommonTables(AccountChequeClearing c, BalanceChange sc, BalanceChange bc) {
		double amt = round2(c.getTransactionAmount() != null ? c.getTransactionAmount() : 0.0);
		boolean isDebit = "DEBIT".equalsIgnoreCase(c.getTransactionType());
		double open = sc.found ? sc.openingBalance : (bc.found ? bc.openingBalance : 0.0);
		double close = sc.found ? sc.closingBalance : round2(c.getBalance() != null ? c.getBalance() : 0.0);

		AccountTransaction at = new AccountTransaction();
		at.setVoucherNo(safeStr(c.getVoucherNo()));
		at.setScrollNo(safeStr(c.getScrollNo()));
		at.setTxnDate(safeStr(c.getEntryDate()));
		at.setSourceModule("CHEQUE");
		at.setSourceId(c.getId());
		at.setBranchCode(safeStr(c.getBranchCode()));
		at.setBranchName(safeStr(c.getBranchName()));
		at.setGlHeadNo(safeStr(c.getGlHeadNo()));
		at.setGlHeadName(safeStr(c.getGlHeadName()));
		at.setContraGlHeadName(safeStr(c.getBankOrCash()));
		at.setAccountNo(safeStr(c.getAccountNo()));
		at.setAccountHolder(safeStr(c.getAccountHolder()));
		at.setTransactionType(isDebit ? "DEBIT" : "CREDIT");
		at.setDebitAmount(isDebit ? amt : 0.0);
		at.setCreditAmount(isDebit ? 0.0 : amt);
		at.setPenaltyAmount(0.0);
		at.setNetAmount(amt);
		at.setOpeningBalance(open);
		at.setClosingBalance(close);
		at.setPaymentMode("CHEQUE");
		at.setStatus(safeStr(c.getStatus()));
		at.setNarration(safeStr(c.getNarration()));
		at.setCreatedBy(safeStr(c.getCreatedBy()));
		at.setCreatedAt(nowTs());
		at.setUpdatedAt(nowTs());
		accountTransactionRepo.save(at);

		BankTransaction bt = new BankTransaction();
		bt.setVoucherNo(safeStr(c.getVoucherNo()));
		bt.setTxnDate(safeStr(c.getEntryDate()));
		bt.setSourceModule("CHEQUE");
		bt.setSourceId(c.getId());
		bt.setBranchCode(safeStr(c.getBranchCode()));
		bt.setBranchName(safeStr(c.getBranchName()));
		bt.setBankId(bc.bank != null ? safeStr(bc.bank.getBankId()) : "");
		bt.setBankName(bc.bank != null ? safeStr(bc.bank.getBankName()) : safeStr(c.getBankOrCash()));
		bt.setBankAccountNo(bc.bank != null ? safeStr(bc.bank.getAccountNo()) : "");
		bt.setCustomerAccountNo(safeStr(c.getAccountNo()));
		bt.setCustomerName(safeStr(c.getAccountHolder()));
		bt.setGlHeadNo(safeStr(c.getGlHeadNo()));
		bt.setGlHeadName(safeStr(c.getGlHeadName()));
		bt.setTransactionType(isDebit ? "DEBIT" : "CREDIT");
		bt.setDebitAmount(isDebit ? amt : 0.0);
		bt.setCreditAmount(isDebit ? 0.0 : amt);
		bt.setUnclearedAmount("PENDING".equalsIgnoreCase(c.getStatus()) ? amt : 0.0);
		bt.setOpeningBalance(open);
		bt.setClosingBalance(close);
		bt.setInstrumentType("CHEQUE");
		bt.setInstrumentNo(safeStr(c.getChequeNo()));
		bt.setInstrumentDate(safeStr(c.getEntryDate()));
		bt.setStatus(safeStr(c.getStatus()));
		bt.setRemarks(safeStr(c.getNarration()));
		bt.setCreatedBy(safeStr(c.getCreatedBy()));
		bt.setCreatedAt(nowTs());
		bt.setUpdatedAt(nowTs());
		bankTransactionRepo.save(bt);
	}

	// ==================== CONTRA ENTRY ====================

	public List<ContraEntry> getAllContras(String branchName, String fromDate, String toDate) {
		return contraEntryRepo.findAllByOrderByIdDesc().stream()
				.filter(c -> matchesBranch(c.getSelectbranch(), branchName))
				.filter(c -> matchesDateRange(c.getTxndate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	public ContraEntry getContraById(int id) {
		return contraEntryRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Contra entry not found with ID: " + id));
	}

	@Transactional
	public ContraEntry saveContra(ContraEntry req) {
		double amt = round2(parseDoubleSafe(req.getAmount()));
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
		req.setAmount(String.format(Locale.US, "%.2f", amt));
		req.setCreatedDt(LocalDate.now().toString());

		BalanceChange crBank = applyBankDelta(req.getSelectcrledger(), -amt);
		BalanceChange drBank = applyBankDelta(req.getSelectdrledger(), amt);
		ContraEntry saved = contraEntryRepo.save(req);
		syncContraCommonTables(saved, amt, crBank, drBank);
		return saved;
	}

	@Transactional
	public ContraEntry updateContra(int id, ContraEntry req) {
		ContraEntry existing = getContraById(id);
		double oldAmt = round2(parseDoubleSafe(existing.getAmount()));
		applyBankDelta(existing.getSelectcrledger(), oldAmt);
		applyBankDelta(existing.getSelectdrledger(), -oldAmt);
		deleteSyncedRows("CONTRA", Long.valueOf(id));

		req.setId(id);
		if (req.getReceiptno() == null || req.getReceiptno().trim().isEmpty()) {
			req.setReceiptno(existing.getReceiptno());
		}
		return saveContra(req);
	}

	@Transactional
	public void deleteContra(int id) {
		ContraEntry existing = getContraById(id);
		double oldAmt = round2(parseDoubleSafe(existing.getAmount()));
		applyBankDelta(existing.getSelectcrledger(), oldAmt);
		applyBankDelta(existing.getSelectdrledger(), -oldAmt);
		deleteSyncedRows("CONTRA", Long.valueOf(id));
		contraEntryRepo.deleteById(id);
	}

	private void syncContraCommonTables(ContraEntry c, double amt, BalanceChange crBank, BalanceChange drBank) {
		Long sid = Long.valueOf(c.getId());
		AccountTransaction drRow = new AccountTransaction();
		drRow.setVoucherNo(safeStr(c.getReceiptno()));
		drRow.setTxnDate(safeStr(c.getTxndate()));
		drRow.setSourceModule("CONTRA");
		drRow.setSourceId(sid);
		drRow.setBranchName(safeStr(c.getSelectbranch()));
		drRow.setGlHeadName(safeStr(c.getSelectdrledger()));
		drRow.setContraGlHeadName(safeStr(c.getSelectcrledger()));
		drRow.setAccountHolder(safeStr(c.getSelectdrledger()));
		drRow.setTransactionType("DEBIT");
		drRow.setDebitAmount(amt);
		drRow.setCreditAmount(0.0);
		drRow.setPenaltyAmount(0.0);
		drRow.setNetAmount(amt);
		drRow.setOpeningBalance(drBank.found ? drBank.openingBalance : 0.0);
		drRow.setClosingBalance(drBank.found ? drBank.closingBalance : amt);
		drRow.setPaymentMode("CONTRA");
		drRow.setStatus("POSTED");
		drRow.setNarration(safeStr(c.getRemarks()));
		drRow.setCreatedBy(safeStr(c.getCreatedBy()));
		drRow.setCreatedAt(nowTs());
		drRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(drRow);

		AccountTransaction crRow = new AccountTransaction();
		crRow.setVoucherNo(safeStr(c.getReceiptno()));
		crRow.setTxnDate(safeStr(c.getTxndate()));
		crRow.setSourceModule("CONTRA");
		crRow.setSourceId(sid);
		crRow.setBranchName(safeStr(c.getSelectbranch()));
		crRow.setGlHeadName(safeStr(c.getSelectcrledger()));
		crRow.setContraGlHeadName(safeStr(c.getSelectdrledger()));
		crRow.setAccountHolder(safeStr(c.getSelectcrledger()));
		crRow.setTransactionType("CREDIT");
		crRow.setDebitAmount(0.0);
		crRow.setCreditAmount(amt);
		crRow.setPenaltyAmount(0.0);
		crRow.setNetAmount(amt);
		crRow.setOpeningBalance(crBank.found ? crBank.openingBalance : 0.0);
		crRow.setClosingBalance(crBank.found ? crBank.closingBalance : 0.0);
		crRow.setPaymentMode("CONTRA");
		crRow.setStatus("POSTED");
		crRow.setNarration(safeStr(c.getRemarks()));
		crRow.setCreatedBy(safeStr(c.getCreatedBy()));
		crRow.setCreatedAt(nowTs());
		crRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(crRow);

		if (drBank.found || crBank.found
				|| safeStr(c.getSelectdrledger()).toLowerCase().contains("bank")
				|| safeStr(c.getSelectcrledger()).toLowerCase().contains("bank")) {
			boolean bankDebited = drBank.found || safeStr(c.getSelectdrledger()).toLowerCase().contains("bank");
			BalanceChange target = bankDebited ? drBank : crBank;
			BankTransaction bt = new BankTransaction();
			bt.setVoucherNo(safeStr(c.getReceiptno()));
			bt.setTxnDate(safeStr(c.getTxndate()));
			bt.setSourceModule("CONTRA");
			bt.setSourceId(sid);
			bt.setBranchName(safeStr(c.getSelectbranch()));
			bt.setBankId(target.bank != null ? safeStr(target.bank.getBankId()) : "");
			bt.setBankName(target.bank != null ? safeStr(target.bank.getBankName()) : (bankDebited ? safeStr(c.getSelectdrledger()) : safeStr(c.getSelectcrledger())));
			bt.setBankAccountNo(target.bank != null ? safeStr(target.bank.getAccountNo()) : "");
			bt.setGlHeadName(bankDebited ? safeStr(c.getSelectdrledger()) : safeStr(c.getSelectcrledger()));
			bt.setTransactionType(bankDebited ? "CREDIT" : "DEBIT");
			bt.setDebitAmount(bankDebited ? 0.0 : amt);
			bt.setCreditAmount(bankDebited ? amt : 0.0);
			bt.setUnclearedAmount(0.0);
			bt.setOpeningBalance(target.found ? target.openingBalance : 0.0);
			bt.setClosingBalance(target.found ? target.closingBalance : 0.0);
			bt.setInstrumentType("CONTRA");
			bt.setInstrumentDate(safeStr(c.getTxndate()));
			bt.setStatus("POSTED");
			bt.setRemarks(safeStr(c.getRemarks()));
			bt.setCreatedBy(safeStr(c.getCreatedBy()));
			bt.setCreatedAt(nowTs());
			bt.setUpdatedAt(nowTs());
			bankTransactionRepo.save(bt);
		}
	}

	// ==================== ACCOUNT_TRANSACTION DIRECT CRUD ====================

	@Transactional
	public List<AccountTransaction> getAllAccountTransactions(String voucherNo, String moduleFilter,
			String branchName, String ledgerName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		return accountTransactionRepo.findAllByOrderByIdDesc().stream()
				.filter(t -> voucherNo == null || voucherNo.trim().isEmpty()
						|| safeStr(t.getVoucherNo()).toLowerCase().contains(voucherNo.trim().toLowerCase()))
				.filter(t -> moduleFilter == null || moduleFilter.trim().isEmpty()
						|| "ALL".equalsIgnoreCase(moduleFilter.trim())
						|| safeStr(t.getSourceModule()).equalsIgnoreCase(moduleFilter.trim()))
				.filter(t -> matchesBranch(t.getBranchName(), branchName))
				.filter(t -> ledgerName == null || ledgerName.trim().isEmpty()
						|| "ALL".equalsIgnoreCase(ledgerName.trim())
						|| safeStr(t.getGlHeadName()).toLowerCase().contains(ledgerName.trim().toLowerCase())
						|| safeStr(t.getAccountNo()).toLowerCase().contains(ledgerName.trim().toLowerCase())
						|| safeStr(t.getAccountHolder()).toLowerCase().contains(ledgerName.trim().toLowerCase()))
				.filter(t -> matchesDateRange(t.getTxnDate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	public AccountTransaction getAccountTransactionById(Long id) {
		return accountTransactionRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Account transaction not found with ID: " + id));
	}

	@Transactional
	public AccountTransaction saveDirectAccountTransaction(AccountTransaction req) {
		double rawAmt = req.getNetAmount() != null && req.getNetAmount() > 0 ? req.getNetAmount()
				: Math.max(req.getCreditAmount() != null ? req.getCreditAmount() : 0.0,
						req.getDebitAmount() != null ? req.getDebitAmount() : 0.0);
		double amt = round2(rawAmt);
		if (amt <= 0) {
			throw new IllegalArgumentException("Transaction amount must be greater than zero.");
		}
		double penalty = round2(req.getPenaltyAmount() != null ? req.getPenaltyAmount() : 0.0);
		String type = normalizeCrDr(req.getTransactionType());

		if (req.getTxnDate() == null || req.getTxnDate().trim().isEmpty()) {
			req.setTxnDate(LocalDate.now().toString());
		}
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(String.valueOf(getNextVoucherNumbers().get("accountTxnVoucherNo")));
		}
		if (req.getSourceModule() == null || req.getSourceModule().trim().isEmpty()) {
			req.setSourceModule("MANUAL");
		}
		if (req.getPaymentMode() == null || req.getPaymentMode().trim().isEmpty()) {
			req.setPaymentMode("CASH");
		}
		if (req.getStatus() == null || req.getStatus().trim().isEmpty()) {
			req.setStatus("POSTED");
		}
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}

		req.setTransactionType(type);
		req.setDebitAmount("DEBIT".equals(type) ? add2(amt, penalty) : 0.0);
		req.setCreditAmount("CREDIT".equals(type) ? amt : 0.0);
		req.setPenaltyAmount(penalty);
		req.setNetAmount("DEBIT".equals(type) ? add2(amt, penalty) : amt);

		double delta = "DEBIT".equals(type) ? -add2(amt, penalty) : amt;
		BalanceChange bc = applySavingsAccountDelta(req.getAccountNo(), delta);
		if (bc.found) {
			req.setOpeningBalance(bc.openingBalance);
			req.setClosingBalance(bc.closingBalance);
		} else {
			double open = round2(req.getOpeningBalance() != null ? req.getOpeningBalance() : 0.0);
			req.setOpeningBalance(open);
			req.setClosingBalance(add2(open, delta));
		}

		if (req.getCreatedAt() == null || req.getCreatedAt().trim().isEmpty()) {
			req.setCreatedAt(nowTs());
		}
		req.setUpdatedAt(nowTs());
		return accountTransactionRepo.save(req);
	}

	@Transactional
	public AccountTransaction updateDirectAccountTransaction(Long id, AccountTransaction req) {
		AccountTransaction existing = getAccountTransactionById(id);
		if (!"MANUAL".equalsIgnoreCase(existing.getSourceModule()) && existing.getSourceId() != null) {
			// Reverse balance for non-manual linked savings entry if account changed/amount changed
			double oldAmt = round2(existing.getNetAmount() != null ? existing.getNetAmount() : 0.0);
			double rev = "DEBIT".equalsIgnoreCase(existing.getTransactionType()) ? oldAmt : -oldAmt;
			applySavingsAccountDelta(existing.getAccountNo(), rev);
		} else {
			double oldAmt = round2(existing.getNetAmount() != null ? existing.getNetAmount() : 0.0);
			double rev = "DEBIT".equalsIgnoreCase(existing.getTransactionType()) ? oldAmt : -oldAmt;
			applySavingsAccountDelta(existing.getAccountNo(), rev);
		}

		req.setId(id);
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		req.setSourceModule(existing.getSourceModule());
		req.setSourceId(existing.getSourceId());
		req.setCreatedAt(existing.getCreatedAt());
		return saveDirectAccountTransaction(req);
	}

	@Transactional
	public void deleteDirectAccountTransaction(Long id) {
		AccountTransaction existing = getAccountTransactionById(id);
		if (existing.getSourceModule() != null && !"MANUAL".equalsIgnoreCase(existing.getSourceModule())
				&& existing.getSourceId() != null) {
			deleteUnifiedTransaction(existing.getSourceModule(), existing.getSourceId());
			return;
		}
		double amt = round2(existing.getNetAmount() != null ? existing.getNetAmount() : 0.0);
		double rev = "DEBIT".equalsIgnoreCase(existing.getTransactionType()) ? amt : -amt;
		applySavingsAccountDelta(existing.getAccountNo(), rev);
		accountTransactionRepo.deleteById(id);
	}

	// ==================== BANK_TRANSACTION DIRECT CRUD ====================

	@Transactional
	public List<BankTransaction> getAllBankTransactions(String voucherNo, String accountOrBank,
			String branchName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		return bankTransactionRepo.findAllByOrderByIdDesc().stream()
				.filter(t -> voucherNo == null || voucherNo.trim().isEmpty()
						|| safeStr(t.getVoucherNo()).toLowerCase().contains(voucherNo.trim().toLowerCase()))
				.filter(t -> accountOrBank == null || accountOrBank.trim().isEmpty()
						|| "ALL".equalsIgnoreCase(accountOrBank.trim())
						|| safeStr(t.getBankName()).toLowerCase().contains(accountOrBank.trim().toLowerCase())
						|| safeStr(t.getBankAccountNo()).toLowerCase().contains(accountOrBank.trim().toLowerCase())
						|| safeStr(t.getCustomerAccountNo()).toLowerCase().contains(accountOrBank.trim().toLowerCase())
						|| safeStr(t.getCustomerName()).toLowerCase().contains(accountOrBank.trim().toLowerCase()))
				.filter(t -> matchesBranch(t.getBranchName(), branchName))
				.filter(t -> matchesDateRange(t.getTxnDate(), fromDate, toDate))
				.collect(Collectors.toList());
	}

	public BankTransaction getBankTransactionById(Long id) {
		return bankTransactionRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Bank transaction not found with ID: " + id));
	}

	@Transactional
	public BankTransaction saveDirectBankTransaction(BankTransaction req) {
		double amt = round2(Math.max(req.getCreditAmount() != null ? req.getCreditAmount() : 0.0,
				req.getDebitAmount() != null ? req.getDebitAmount() : 0.0));
		if (amt <= 0) {
			throw new IllegalArgumentException("Bank transaction amount must be greater than zero.");
		}
		String type = normalizeCrDr(req.getTransactionType());
		if (req.getTxnDate() == null || req.getTxnDate().trim().isEmpty()) {
			req.setTxnDate(LocalDate.now().toString());
		}
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(String.valueOf(getNextVoucherNumbers().get("bankTxnVoucherNo")));
		}
		if (req.getSourceModule() == null || req.getSourceModule().trim().isEmpty()) {
			req.setSourceModule("MANUAL_BANK");
		}
		if (req.getInstrumentType() == null || req.getInstrumentType().trim().isEmpty()) {
			req.setInstrumentType("NEFT");
		}
		String status = req.getStatus() != null && !req.getStatus().trim().isEmpty()
				? req.getStatus().trim().toUpperCase()
				: ("CHEQUE".equalsIgnoreCase(req.getInstrumentType()) || "DD".equalsIgnoreCase(req.getInstrumentType())
						? "PENDING"
						: "CLEARED");

		req.setTransactionType(type);
		req.setDebitAmount("DEBIT".equals(type) ? amt : 0.0);
		req.setCreditAmount("CREDIT".equals(type) ? amt : 0.0);
		req.setStatus(status);
		req.setUnclearedAmount("PENDING".equals(status) ? amt : 0.0);
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}

		double delta = "DEBIT".equals(type) ? -amt : amt;
		boolean affectsCleared = "CLEARED".equals(status) || "COMPLETED".equals(status)
				|| "PAID".equals(status) || "POSTED".equals(status);
		if (affectsCleared) {
			BalanceChange sc = applySavingsAccountDelta(req.getCustomerAccountNo(), delta);
			BalanceChange bc = applyBankDelta(!safeStr(req.getBankAccountNo()).isEmpty() ? req.getBankAccountNo() : req.getBankName(), delta);
			if (sc.found) {
				req.setOpeningBalance(sc.openingBalance);
				req.setClosingBalance(sc.closingBalance);
			} else if (bc.found) {
				req.setOpeningBalance(bc.openingBalance);
				req.setClosingBalance(bc.closingBalance);
			} else {
				double open = round2(req.getOpeningBalance() != null ? req.getOpeningBalance() : 0.0);
				req.setOpeningBalance(open);
				req.setClosingBalance(add2(open, delta));
			}
		}

		if (req.getCreatedAt() == null || req.getCreatedAt().trim().isEmpty()) {
			req.setCreatedAt(nowTs());
		}
		req.setUpdatedAt(nowTs());
		return bankTransactionRepo.save(req);
	}

	@Transactional
	public BankTransaction updateDirectBankTransaction(Long id, BankTransaction req) {
		BankTransaction existing = getBankTransactionById(id);
		boolean prevCleared = "CLEARED".equalsIgnoreCase(existing.getStatus())
				|| "COMPLETED".equalsIgnoreCase(existing.getStatus())
				|| "PAID".equalsIgnoreCase(existing.getStatus())
				|| "POSTED".equalsIgnoreCase(existing.getStatus());
		if (prevCleared) {
			double oldAmt = round2(Math.max(existing.getCreditAmount() != null ? existing.getCreditAmount() : 0.0,
					existing.getDebitAmount() != null ? existing.getDebitAmount() : 0.0));
			double rev = "DEBIT".equalsIgnoreCase(existing.getTransactionType()) ? oldAmt : -oldAmt;
			applySavingsAccountDelta(existing.getCustomerAccountNo(), rev);
			applyBankDelta(!safeStr(existing.getBankAccountNo()).isEmpty() ? existing.getBankAccountNo() : existing.getBankName(), rev);
		}
		req.setId(id);
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		req.setSourceModule(existing.getSourceModule());
		req.setSourceId(existing.getSourceId());
		req.setCreatedAt(existing.getCreatedAt());
		return saveDirectBankTransaction(req);
	}

	@Transactional
	public void deleteDirectBankTransaction(Long id) {
		BankTransaction existing = getBankTransactionById(id);
		if (existing.getSourceModule() != null && !"MANUAL_BANK".equalsIgnoreCase(existing.getSourceModule())
				&& existing.getSourceId() != null) {
			deleteUnifiedTransaction(existing.getSourceModule(), existing.getSourceId());
			return;
		}
		boolean prevCleared = "CLEARED".equalsIgnoreCase(existing.getStatus())
				|| "COMPLETED".equalsIgnoreCase(existing.getStatus())
				|| "PAID".equalsIgnoreCase(existing.getStatus())
				|| "POSTED".equalsIgnoreCase(existing.getStatus());
		if (prevCleared) {
			double oldAmt = round2(Math.max(existing.getCreditAmount() != null ? existing.getCreditAmount() : 0.0,
					existing.getDebitAmount() != null ? existing.getDebitAmount() : 0.0));
			double rev = "DEBIT".equalsIgnoreCase(existing.getTransactionType()) ? oldAmt : -oldAmt;
			applySavingsAccountDelta(existing.getCustomerAccountNo(), rev);
			applyBankDelta(!safeStr(existing.getBankAccountNo()).isEmpty() ? existing.getBankAccountNo() : existing.getBankName(), rev);
		}
		bankTransactionRepo.deleteById(id);
	}

	// ==================== UNIFIED TRANSACTION REGISTER ====================

	@Transactional
	public List<Map<String, Object>> getUnifiedTransactions(String voucherNo, String moduleFilter,
			String branchName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		List<AccountTransaction> txns = getAllAccountTransactions(voucherNo, moduleFilter, branchName, null, fromDate, toDate);
		List<Map<String, Object>> rows = new ArrayList<>();
		for (AccountTransaction t : txns) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("id", t.getId());
			row.put("sourceModule", safeStr(t.getSourceModule()));
			row.put("sourceId", t.getSourceId() != null ? t.getSourceId() : t.getId());
			row.put("voucherNo", safeStr(t.getVoucherNo()));
			row.put("entryDate", safeStr(t.getTxnDate()));
			row.put("type", formatModuleLabel(t.getSourceModule()));
			row.put("branchName", safeStr(t.getBranchName()));
			row.put("glHead", safeStr(t.getGlHeadName()));
			row.put("contraGlHead", safeStr(t.getContraGlHeadName()));
			row.put("accountNo", safeStr(t.getAccountNo()).isEmpty() ? "-" : safeStr(t.getAccountNo()));
			row.put("accountHolder", safeStr(t.getAccountHolder()));
			row.put("drCr", safeStr(t.getTransactionType()));
			row.put("debitAmount", round2(t.getDebitAmount() != null ? t.getDebitAmount() : 0.0));
			row.put("creditAmount", round2(t.getCreditAmount() != null ? t.getCreditAmount() : 0.0));
			row.put("amount", round2(t.getNetAmount() != null ? t.getNetAmount() : 0.0));
			row.put("openingBalance", round2(t.getOpeningBalance() != null ? t.getOpeningBalance() : 0.0));
			row.put("closingBalance", round2(t.getClosingBalance() != null ? t.getClosingBalance() : 0.0));
			row.put("mode", safeStr(t.getPaymentMode()));
			row.put("status", safeStr(t.getStatus()));
			row.put("narration", safeStr(t.getNarration()));
			rows.add(row);
		}
		return rows;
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
			case "INCENTIVE":
				deleteIncentivePayment(sourceId);
				break;
			case "MIS_INTEREST":
				deleteMisPayment(sourceId);
				break;
			case "MANDATE":
				deleteMandateDeposit(sourceId.intValue());
				break;
			case "MANUAL":
				deleteDirectAccountTransaction(sourceId);
				break;
			case "MANUAL_BANK":
				deleteDirectBankTransaction(sourceId);
				break;
			default:
				throw new IllegalArgumentException("Unsupported sourceModule: " + sourceModule);
		}
	}

	// ==================== MANAGE TEAM & ADVISOR LOOKUP ====================

	public List<Map<String, Object>> getAllTeamMembers() {
		List<Map<String, Object>> result = new ArrayList<>();
		try {
			List<Employee> employees = entityManager
					.createQuery("SELECT e FROM Employee e ORDER BY e.id DESC", Employee.class)
					.getResultList();
			for (Employee e : employees) {
				result.add(buildTeamMemberMap(e));
			}
		} catch (Exception ignored) {
			// Employee table may not exist yet if Manage Team hasn't been initialized
		}
		return result;
	}

	public Map<String, Object> lookupTeamMember(String code) {
		if (code == null || code.trim().isEmpty()) {
			return null;
		}
		String needle = code.trim().toLowerCase();
		try {
			List<Employee> employees = entityManager
					.createQuery("SELECT e FROM Employee e ORDER BY e.id DESC", Employee.class)
					.getResultList();

			Optional<Employee> match = employees.stream()
					.filter(e -> safeStr(e.getEmpCode()).equalsIgnoreCase(needle)
							|| ("emp-" + e.getId()).equalsIgnoreCase(needle)
							|| String.valueOf(e.getId()).equals(needle))
					.findFirst();

			if (!match.isPresent()) {
				match = employees.stream()
						.filter(e -> safeStr(e.getEmpCode()).toLowerCase().contains(needle)
								|| safeStr(e.getEmpName()).toLowerCase().contains(needle)
								|| safeStr(e.getMemberName()).toLowerCase().contains(needle))
						.findFirst();
			}

			if (match.isPresent()) {
				return buildTeamMemberMap(match.get());
			}
		} catch (Exception ignored) {
		}

		AddFinancialConsultant adv = lookupAdvisor(code);
		if (adv != null) {
			Map<String, Object> map = new LinkedHashMap<>();
			map.put("id", adv.getId());
			map.put("code", safeStr(adv.getFinancialCode()));
			map.put("name", safeStr(adv.getFinancialName()));
			map.put("position", safeStr(adv.getPosition()));
			map.put("department", "Consultant");
			map.put("branch", safeStr(adv.getBranchName()));
			map.put("bankAccount", "");
			map.put("phoneNo", safeStr(adv.getContactNo()));
			map.put("salary", 0.0);
			map.put("source", "CONSULTANT");
			return map;
		}
		return null;
	}

	private Map<String, Object> buildTeamMemberMap(Employee e) {
		Map<String, Object> m = new LinkedHashMap<>();
		String empCode = !safeStr(e.getEmpCode()).isEmpty() ? safeStr(e.getEmpCode()) : ("EMP-" + e.getId());
		String name = !safeStr(e.getEmpName()).isEmpty() ? safeStr(e.getEmpName()) : safeStr(e.getMemberName());
		String pos = !safeStr(e.getDesignation()).isEmpty() ? safeStr(e.getDesignation()) : safeStr(e.getPost());
		String bankAc = !safeStr(e.getBankAc()).isEmpty() ? safeStr(e.getBankAc()) : safeStr(e.getBankAccount());
		m.put("id", e.getId());
		m.put("code", empCode);
		m.put("empCode", empCode);
		m.put("name", name);
		m.put("empName", name);
		m.put("position", pos);
		m.put("designation", pos);
		m.put("department", safeStr(e.getDepartment()));
		m.put("branch", safeStr(e.getBranch()));
		m.put("bankAccount", bankAc);
		m.put("phoneNo", safeStr(e.getPhoneNo()));
		m.put("salary", round2(parseDoubleSafe(e.getSalary())));
		m.put("source", "MANAGE_TEAM");
		return m;
	}

	// ==================== MIS POLICY LOOKUP (READ-ONLY) ====================

	public List<Map<String, Object>> getAllMisPolicies() {
		List<Map<String, Object>> list = new ArrayList<>();
		try {
			List<AddInvestment> all = entityManager
					.createQuery("SELECT a FROM AddInvestment a ORDER BY a.id DESC", AddInvestment.class)
					.getResultList();
			for (AddInvestment a : all) {
				String st = safeStr(a.getSchemeType()).toUpperCase();
				String sn = safeStr(a.getSchemeName()).toUpperCase();
				String pn = safeStr(a.getPlanName()).toUpperCase();
				if (st.contains("MIS") || sn.contains("MIS") || pn.contains("MIS") || !safeStr(a.getMisMode()).isEmpty()
						|| parseDoubleSafe(a.getmISInterest()) > 0) {
					list.add(buildMisPolicyMap(a));
				}
			}
			if (list.isEmpty()) {
				for (AddInvestment a : all) {
					list.add(buildMisPolicyMap(a));
				}
			}
		} catch (Exception ignored) {
			// AddInvestment table may not exist yet
		}
		return list;
	}

	public Map<String, Object> lookupMisPolicy(String policyno) {
		if (policyno == null || policyno.trim().isEmpty()) {
			return null;
		}
		String needle = policyno.trim().toLowerCase();
		try {
			List<AddInvestment> all = entityManager
					.createQuery("SELECT a FROM AddInvestment a ORDER BY a.id DESC", AddInvestment.class)
					.getResultList();
			return all.stream()
					.filter(a -> safeStr(a.getPolicyno()).equalsIgnoreCase(needle)
							|| String.valueOf(a.getId()).equals(needle))
					.findFirst()
					.map(this::buildMisPolicyMap)
					.orElse(null);
		} catch (Exception ignored) {
			return null;
		}
	}

	private Map<String, Object> buildMisPolicyMap(AddInvestment a) {
		Map<String, Object> m = new LinkedHashMap<>();
		double pAmt = round2(parseDoubleSafe(a.getPolicyAmount()) > 0 ? parseDoubleSafe(a.getPolicyAmount()) : parseDoubleSafe(a.getAmount()));
		double roi = round2(parseDoubleSafe(a.getRoi()));
		double misInt = round2(parseDoubleSafe(a.getmISInterest()));
		if (misInt <= 0 && pAmt > 0 && roi > 0) {
			misInt = BigDecimal.valueOf(pAmt).multiply(BigDecimal.valueOf(roi))
					.divide(BigDecimal.valueOf(1200), 2, RoundingMode.HALF_UP).doubleValue();
		}
		m.put("id", a.getId());
		m.put("policyno", !safeStr(a.getPolicyno()).isEmpty() ? safeStr(a.getPolicyno()) : String.valueOf(a.getId()));
		m.put("applicantname", !safeStr(a.getApplicantName()).isEmpty() ? safeStr(a.getApplicantName()) : safeStr(a.getMemberName()));
		m.put("policydate", safeStr(a.getPolicyDate()));
		m.put("policyamount", pAmt);
		m.put("interestRate", roi);
		m.put("intrestamount", misInt);
		m.put("schemename", !safeStr(a.getSchemeName()).isEmpty() ? safeStr(a.getSchemeName()) : safeStr(a.getPlanName()));
		m.put("policybranch", !safeStr(a.getBranchName()).isEmpty() ? safeStr(a.getBranchName()) : safeStr(a.getAppBranch()));
		m.put("membercode", safeStr(a.getSearchMemberCode()));
		return m;
	}

	public List<AddFinancialConsultant> getAllAdvisors() {
		return financialConsultantRepo.findAll();
	}

	public AddFinancialConsultant lookupAdvisor(String code) {
		if (code == null || code.trim().isEmpty()) {
			return null;
		}
		AddFinancialConsultant exact = financialConsultantRepo.findByFinancialCode(code.trim());
		if (exact != null) return exact;
		String needle = code.trim().toLowerCase();
		return financialConsultantRepo.findAll().stream()
				.filter(a -> (a.getFinancialCode() != null && a.getFinancialCode().toLowerCase().contains(needle))
						|| (a.getFinancialName() != null && a.getFinancialName().toLowerCase().contains(needle)))
				.findFirst()
				.orElse(null);
	}

	// ==================== INCENTIVE PAYMENT ====================

	public List<AccountIncentivePayment> getAllIncentivePayments(String monthname, String code) {
		return incentivePaymentRepo.findAllByOrderByIdDesc().stream()
				.filter(p -> monthname == null || monthname.trim().isEmpty()
						|| "ALL".equalsIgnoreCase(monthname.trim())
						|| safeStr(p.getMonthname()).equalsIgnoreCase(monthname.trim()))
				.filter(p -> code == null || code.trim().isEmpty()
						|| safeStr(p.getCode()).toLowerCase().contains(code.trim().toLowerCase())
						|| safeStr(p.getName()).toLowerCase().contains(code.trim().toLowerCase()))
				.collect(Collectors.toList());
	}

	public AccountIncentivePayment getIncentivePaymentById(Long id) {
		return incentivePaymentRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Incentive payment not found with ID: " + id));
	}

	@Transactional
	public AccountIncentivePayment saveIncentivePayment(AccountIncentivePayment req) {
		if (req.getName() == null || req.getName().trim().isEmpty()) {
			throw new IllegalArgumentException("Consultant / Recipient Name is required.");
		}
		double selfBiz = round2(req.getSelfbusiness() != null ? req.getSelfbusiness() : 0.0);
		double teamBiz = round2(req.getTeambusiness() != null ? req.getTeambusiness() : 0.0);
		double totalBiz = add2(selfBiz, teamBiz);
		double totalInc = round2(req.getTotalincentive() != null ? req.getTotalincentive() : 0.0);
		double allowance = round2(req.getAllowance() != null ? req.getAllowance() : 0.0);
		double tds = round2(req.getTds() != null ? req.getTds() : 0.0);
		double svcCharge = round2(req.getServicecharge() != null ? req.getServicecharge() : 0.0);
		double net = sub2(add2(totalInc, allowance), add2(tds, svcCharge));
		if (net <= 0) {
			throw new IllegalArgumentException("Net Payable Incentive must be greater than zero.");
		}

		req.setSelfbusiness(selfBiz);
		req.setTeambusiness(teamBiz);
		req.setTotalbusiness(totalBiz);
		req.setTotalincentive(totalInc);
		req.setAllowance(allowance);
		req.setTds(tds);
		req.setServicecharge(svcCharge);
		req.setNetpayable(net);
		if (req.getPaydate() == null || req.getPaydate().trim().isEmpty()) {
			req.setPaydate(LocalDate.now().toString());
		}
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(String.valueOf(getNextVoucherNumbers().get("incentiveVoucherNo")));
		}
		if (req.getPaymentby() == null || req.getPaymentby().trim().isEmpty()) {
			req.setPaymentby("Cash");
		}
		req.setStatus("PAID");
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}

		// Credit advisor SBAccount if SBAccount chosen, and debit bank if bank chosen
		BalanceChange sbCredit = new BalanceChange(false, 0.0, 0.0, null, null);
		if ("SBAccount".equalsIgnoreCase(req.getPaymentby()) && !safeStr(req.getAccountNo()).isEmpty()) {
			sbCredit = applySavingsAccountDelta(req.getAccountNo(), net);
		}
		String sourceBank = !safeStr(req.getBankOrCash()).isEmpty() ? req.getBankOrCash() : "Cash in Hand";
		BalanceChange bankDelta = applyBankDelta(sourceBank, -net);

		AccountIncentivePayment saved = incentivePaymentRepo.save(req);
		syncIncentiveCommonTables(saved, sbCredit, bankDelta);
		return saved;
	}

	@Transactional
	public AccountIncentivePayment updateIncentivePayment(Long id, AccountIncentivePayment req) {
		AccountIncentivePayment existing = getIncentivePaymentById(id);
		double oldNet = round2(existing.getNetpayable() != null ? existing.getNetpayable() : 0.0);
		if ("SBAccount".equalsIgnoreCase(existing.getPaymentby()) && !safeStr(existing.getAccountNo()).isEmpty()) {
			applySavingsAccountDelta(existing.getAccountNo(), -oldNet);
		}
		String oldSrc = !safeStr(existing.getBankOrCash()).isEmpty() ? existing.getBankOrCash() : "Cash in Hand";
		applyBankDelta(oldSrc, oldNet);
		deleteSyncedRows("INCENTIVE", id);

		req.setId(id);
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		return saveIncentivePayment(req);
	}

	@Transactional
	public void deleteIncentivePayment(Long id) {
		AccountIncentivePayment existing = getIncentivePaymentById(id);
		double oldNet = round2(existing.getNetpayable() != null ? existing.getNetpayable() : 0.0);
		if ("SBAccount".equalsIgnoreCase(existing.getPaymentby()) && !safeStr(existing.getAccountNo()).isEmpty()) {
			applySavingsAccountDelta(existing.getAccountNo(), -oldNet);
		}
		String oldSrc = !safeStr(existing.getBankOrCash()).isEmpty() ? existing.getBankOrCash() : "Cash in Hand";
		applyBankDelta(oldSrc, oldNet);
		deleteSyncedRows("INCENTIVE", id);
		incentivePaymentRepo.deleteById(id);
	}

	private void syncIncentiveCommonTables(AccountIncentivePayment p, BalanceChange sbCredit, BalanceChange bankDelta) {
		double net = round2(p.getNetpayable() != null ? p.getNetpayable() : 0.0);
		String srcLedger = !safeStr(p.getBankOrCash()).isEmpty() ? safeStr(p.getBankOrCash()) : "Cash in Hand";
		String narration = "Incentive (" + safeStr(p.getMonthname()) + ") to " + safeStr(p.getName()) + " [" + safeStr(p.getCode()) + "]";

		AccountTransaction drRow = new AccountTransaction();
		drRow.setVoucherNo(safeStr(p.getVoucherNo()));
		drRow.setTxnDate(safeStr(p.getPaydate()));
		drRow.setSourceModule("INCENTIVE");
		drRow.setSourceId(p.getId());
		drRow.setBranchName(safeStr(p.getPaybranch()));
		drRow.setGlHeadName("Incentive Expense");
		drRow.setContraGlHeadName(srcLedger);
		drRow.setAccountNo(safeStr(p.getAccountNo()));
		drRow.setAccountHolder(safeStr(p.getName()));
		drRow.setTransactionType("DEBIT");
		drRow.setDebitAmount(net);
		drRow.setCreditAmount(0.0);
		drRow.setPenaltyAmount(0.0);
		drRow.setNetAmount(net);
		drRow.setOpeningBalance(0.0);
		drRow.setClosingBalance(net);
		drRow.setPaymentMode(safeStr(p.getPaymentby()).toUpperCase());
		drRow.setStatus("PAID");
		drRow.setNarration(narration);
		drRow.setCreatedBy(safeStr(p.getCreatedBy()));
		drRow.setCreatedAt(nowTs());
		drRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(drRow);

		AccountTransaction crRow = new AccountTransaction();
		crRow.setVoucherNo(safeStr(p.getVoucherNo()));
		crRow.setTxnDate(safeStr(p.getPaydate()));
		crRow.setSourceModule("INCENTIVE");
		crRow.setSourceId(p.getId());
		crRow.setBranchName(safeStr(p.getPaybranch()));
		crRow.setGlHeadName(srcLedger);
		crRow.setContraGlHeadName("Incentive Expense");
		crRow.setAccountNo(safeStr(p.getAccountNo()));
		crRow.setAccountHolder(safeStr(p.getName()));
		crRow.setTransactionType("CREDIT");
		crRow.setDebitAmount(0.0);
		crRow.setCreditAmount(net);
		crRow.setPenaltyAmount(0.0);
		crRow.setNetAmount(net);
		crRow.setOpeningBalance(bankDelta.found ? bankDelta.openingBalance : 0.0);
		crRow.setClosingBalance(bankDelta.found ? bankDelta.closingBalance : 0.0);
		crRow.setPaymentMode(safeStr(p.getPaymentby()).toUpperCase());
		crRow.setStatus("PAID");
		crRow.setNarration(narration);
		crRow.setCreatedBy(safeStr(p.getCreatedBy()));
		crRow.setCreatedAt(nowTs());
		crRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(crRow);

		if (bankDelta.found || sbCredit.found || !"Cash".equalsIgnoreCase(safeStr(p.getPaymentby()))) {
			BankTransaction bt = new BankTransaction();
			bt.setVoucherNo(safeStr(p.getVoucherNo()));
			bt.setTxnDate(safeStr(p.getPaydate()));
			bt.setSourceModule("INCENTIVE");
			bt.setSourceId(p.getId());
			bt.setBranchName(safeStr(p.getPaybranch()));
			bt.setBankId(bankDelta.bank != null ? safeStr(bankDelta.bank.getBankId()) : "");
			bt.setBankName(bankDelta.bank != null ? safeStr(bankDelta.bank.getBankName()) : srcLedger);
			bt.setBankAccountNo(bankDelta.bank != null ? safeStr(bankDelta.bank.getAccountNo()) : "");
			bt.setCustomerAccountNo(safeStr(p.getAccountNo()));
			bt.setCustomerName(safeStr(p.getName()));
			bt.setGlHeadName("Incentive Payment");
			bt.setTransactionType(sbCredit.found ? "CREDIT" : "DEBIT");
			bt.setDebitAmount(sbCredit.found ? 0.0 : net);
			bt.setCreditAmount(sbCredit.found ? net : 0.0);
			bt.setUnclearedAmount(0.0);
			bt.setOpeningBalance(sbCredit.found ? sbCredit.openingBalance : (bankDelta.found ? bankDelta.openingBalance : 0.0));
			bt.setClosingBalance(sbCredit.found ? sbCredit.closingBalance : (bankDelta.found ? bankDelta.closingBalance : 0.0));
			bt.setInstrumentType(safeStr(p.getPaymentby()));
			bt.setInstrumentDate(safeStr(p.getPaydate()));
			bt.setStatus("PAID");
			bt.setRemarks(narration);
			bt.setCreatedBy(safeStr(p.getCreatedBy()));
			bt.setCreatedAt(nowTs());
			bt.setUpdatedAt(nowTs());
			bankTransactionRepo.save(bt);
		}
	}

	// ==================== MIS INTEREST PAYMENT ====================

	public List<AccountMisInterestPayment> getAllMisPayments() {
		return misInterestPaymentRepo.findAllByOrderByIdDesc();
	}

	public AccountMisInterestPayment getMisPaymentById(Long id) {
		return misInterestPaymentRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("MIS interest payment not found with ID: " + id));
	}

	@Transactional
	public AccountMisInterestPayment saveMisPayment(AccountMisInterestPayment req) {
		if (req.getPolicyno() == null || req.getPolicyno().trim().isEmpty()) {
			throw new IllegalArgumentException("Policy No. is required.");
		}
		if (req.getApplicantname() == null || req.getApplicantname().trim().isEmpty()) {
			throw new IllegalArgumentException("Applicant Name is required.");
		}
		double policyAmt = round2(req.getPolicyamount() != null ? req.getPolicyamount() : 0.0);
		double rate = round2(req.getInterestRate() != null ? req.getInterestRate() : 0.0);
		double calcInt = rate > 0 && policyAmt > 0
				? BigDecimal.valueOf(policyAmt).multiply(BigDecimal.valueOf(rate))
						.divide(BigDecimal.valueOf(1200), 2, RoundingMode.HALF_UP).doubleValue()
				: round2(req.getIntrestamount() != null ? req.getIntrestamount() : 0.0);
		double payAmt = req.getPayamount() != null && req.getPayamount() > 0 ? round2(req.getPayamount()) : calcInt;
		if (payAmt <= 0) {
			throw new IllegalArgumentException("Pay Amount must be greater than zero.");
		}

		req.setPolicyamount(policyAmt);
		req.setInterestRate(rate);
		req.setIntrestamount(calcInt);
		req.setPayamount(payAmt);
		if (req.getPaydate() == null || req.getPaydate().trim().isEmpty()) {
			req.setPaydate(LocalDate.now().toString());
		}
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(String.valueOf(getNextVoucherNumbers().get("misVoucherNo")));
		}
		if (req.getPaymentby() == null || req.getPaymentby().trim().isEmpty()) {
			req.setPaymentby("Cash");
		}
		req.setStatus("PAID");
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}

		BalanceChange sbCredit = new BalanceChange(false, 0.0, 0.0, null, null);
		if ("SBAccount".equalsIgnoreCase(req.getPaymentby()) && !safeStr(req.getAccountNo()).isEmpty()) {
			sbCredit = applySavingsAccountDelta(req.getAccountNo(), payAmt);
		}
		String srcLedger = !safeStr(req.getBankOrCash()).isEmpty() ? req.getBankOrCash() : "Cash in Hand";
		BalanceChange bankDelta = applyBankDelta(srcLedger, -payAmt);

		AccountMisInterestPayment saved = misInterestPaymentRepo.save(req);
		syncMisCommonTables(saved, sbCredit, bankDelta);
		return saved;
	}

	@Transactional
	public AccountMisInterestPayment updateMisPayment(Long id, AccountMisInterestPayment req) {
		AccountMisInterestPayment existing = getMisPaymentById(id);
		double oldAmt = round2(existing.getPayamount() != null ? existing.getPayamount() : 0.0);
		if ("SBAccount".equalsIgnoreCase(existing.getPaymentby()) && !safeStr(existing.getAccountNo()).isEmpty()) {
			applySavingsAccountDelta(existing.getAccountNo(), -oldAmt);
		}
		String oldSrc = !safeStr(existing.getBankOrCash()).isEmpty() ? existing.getBankOrCash() : "Cash in Hand";
		applyBankDelta(oldSrc, oldAmt);
		deleteSyncedRows("MIS_INTEREST", id);

		req.setId(id);
		if (req.getVoucherNo() == null || req.getVoucherNo().trim().isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		return saveMisPayment(req);
	}

	@Transactional
	public void deleteMisPayment(Long id) {
		AccountMisInterestPayment existing = getMisPaymentById(id);
		double oldAmt = round2(existing.getPayamount() != null ? existing.getPayamount() : 0.0);
		if ("SBAccount".equalsIgnoreCase(existing.getPaymentby()) && !safeStr(existing.getAccountNo()).isEmpty()) {
			applySavingsAccountDelta(existing.getAccountNo(), -oldAmt);
		}
		String oldSrc = !safeStr(existing.getBankOrCash()).isEmpty() ? existing.getBankOrCash() : "Cash in Hand";
		applyBankDelta(oldSrc, oldAmt);
		deleteSyncedRows("MIS_INTEREST", id);
		misInterestPaymentRepo.deleteById(id);
	}

	private void syncMisCommonTables(AccountMisInterestPayment m, BalanceChange sbCredit, BalanceChange bankDelta) {
		double pay = round2(m.getPayamount() != null ? m.getPayamount() : 0.0);
		String srcLedger = !safeStr(m.getBankOrCash()).isEmpty() ? safeStr(m.getBankOrCash()) : "Cash in Hand";
		String branch = !safeStr(m.getPaybranch()).isEmpty() ? safeStr(m.getPaybranch()) : safeStr(m.getPolicybranch());
		String narration = "MIS Interest Policy #" + safeStr(m.getPolicyno()) + " - " + safeStr(m.getApplicantname());

		AccountTransaction drRow = new AccountTransaction();
		drRow.setVoucherNo(safeStr(m.getVoucherNo()));
		drRow.setTxnDate(safeStr(m.getPaydate()));
		drRow.setSourceModule("MIS_INTEREST");
		drRow.setSourceId(m.getId());
		drRow.setBranchName(branch);
		drRow.setGlHeadName("Interest Paid on Deposits");
		drRow.setContraGlHeadName(srcLedger);
		drRow.setAccountNo(safeStr(m.getAccountNo()));
		drRow.setAccountHolder(safeStr(m.getApplicantname()));
		drRow.setTransactionType("DEBIT");
		drRow.setDebitAmount(pay);
		drRow.setCreditAmount(0.0);
		drRow.setPenaltyAmount(0.0);
		drRow.setNetAmount(pay);
		drRow.setOpeningBalance(0.0);
		drRow.setClosingBalance(pay);
		drRow.setPaymentMode(safeStr(m.getPaymentby()).toUpperCase());
		drRow.setStatus("PAID");
		drRow.setNarration(narration);
		drRow.setCreatedBy(safeStr(m.getCreatedBy()));
		drRow.setCreatedAt(nowTs());
		drRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(drRow);

		AccountTransaction crRow = new AccountTransaction();
		crRow.setVoucherNo(safeStr(m.getVoucherNo()));
		crRow.setTxnDate(safeStr(m.getPaydate()));
		crRow.setSourceModule("MIS_INTEREST");
		crRow.setSourceId(m.getId());
		crRow.setBranchName(branch);
		crRow.setGlHeadName(srcLedger);
		crRow.setContraGlHeadName("Interest Paid on Deposits");
		crRow.setAccountNo(safeStr(m.getAccountNo()));
		crRow.setAccountHolder(safeStr(m.getApplicantname()));
		crRow.setTransactionType("CREDIT");
		crRow.setDebitAmount(0.0);
		crRow.setCreditAmount(pay);
		crRow.setPenaltyAmount(0.0);
		crRow.setNetAmount(pay);
		crRow.setOpeningBalance(bankDelta.found ? bankDelta.openingBalance : 0.0);
		crRow.setClosingBalance(bankDelta.found ? bankDelta.closingBalance : 0.0);
		crRow.setPaymentMode(safeStr(m.getPaymentby()).toUpperCase());
		crRow.setStatus("PAID");
		crRow.setNarration(narration);
		crRow.setCreatedBy(safeStr(m.getCreatedBy()));
		crRow.setCreatedAt(nowTs());
		crRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(crRow);

		if (bankDelta.found || sbCredit.found || !"Cash".equalsIgnoreCase(safeStr(m.getPaymentby()))) {
			BankTransaction bt = new BankTransaction();
			bt.setVoucherNo(safeStr(m.getVoucherNo()));
			bt.setTxnDate(safeStr(m.getPaydate()));
			bt.setSourceModule("MIS_INTEREST");
			bt.setSourceId(m.getId());
			bt.setBranchName(branch);
			bt.setBankId(bankDelta.bank != null ? safeStr(bankDelta.bank.getBankId()) : "");
			bt.setBankName(bankDelta.bank != null ? safeStr(bankDelta.bank.getBankName()) : srcLedger);
			bt.setBankAccountNo(bankDelta.bank != null ? safeStr(bankDelta.bank.getAccountNo()) : "");
			bt.setCustomerAccountNo(safeStr(m.getAccountNo()));
			bt.setCustomerName(safeStr(m.getApplicantname()));
			bt.setGlHeadName("MIS Interest Payment");
			bt.setTransactionType(sbCredit.found ? "CREDIT" : "DEBIT");
			bt.setDebitAmount(sbCredit.found ? 0.0 : pay);
			bt.setCreditAmount(sbCredit.found ? pay : 0.0);
			bt.setUnclearedAmount(0.0);
			bt.setOpeningBalance(sbCredit.found ? sbCredit.openingBalance : (bankDelta.found ? bankDelta.openingBalance : 0.0));
			bt.setClosingBalance(sbCredit.found ? sbCredit.closingBalance : (bankDelta.found ? bankDelta.closingBalance : 0.0));
			bt.setInstrumentType(safeStr(m.getPaymentby()));
			bt.setInstrumentDate(safeStr(m.getPaydate()));
			bt.setStatus("PAID");
			bt.setRemarks(narration);
			bt.setCreatedBy(safeStr(m.getCreatedBy()));
			bt.setCreatedAt(nowTs());
			bt.setUpdatedAt(nowTs());
			bankTransactionRepo.save(bt);
		}
	}

	// ==================== MANDATE DEPOSIT TO BANK ====================

	public List<MandateDepositToBank> getAllMandateDeposits() {
		return mandateDepositRepo.findAllByOrderByIdDesc();
	}

	public MandateDepositToBank getMandateDepositById(int id) {
		return mandateDepositRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Mandate deposit record not found with ID: " + id));
	}

	@Transactional
	public MandateDepositToBank saveMandateDeposit(MandateDepositToBank req) {
		if (req.getBankname() == null || req.getBankname().trim().isEmpty()) {
			throw new IllegalArgumentException("Bank Name is required.");
		}
		double fdDep = round2(parseDoubleSafe(req.getFddeposit()));
		double misDep = round2(parseDoubleSafe(req.getMisdeposit()));
		double rdDep = round2(parseDoubleSafe(req.getRddeposit()));
		double sbDep = round2(parseDoubleSafe(req.getSavingsdeposit()));
		double flxDep = round2(parseDoubleSafe(req.getFlexideposit()));
		double totDep = bd(fdDep).add(bd(misDep)).add(bd(rdDep)).add(bd(sbDep)).add(bd(flxDep)).setScale(2, RoundingMode.HALF_UP).doubleValue();

		double sbWd = round2(parseDoubleSafe(req.getSavingswithdrawal()));
		double flxWd = round2(parseDoubleSafe(req.getFlexiwithdrawal()));
		double matPr = round2(parseDoubleSafe(req.getMaturityprincipal()));
		double totWd = bd(sbWd).add(bd(flxWd)).add(bd(matPr)).setScale(2, RoundingMode.HALF_UP).doubleValue();
		double totBal = sub2(totDep, totWd);

		double fdAmt = round2(parseDoubleSafe(req.getFdamt()));
		if (fdAmt <= 0) {
			throw new IllegalArgumentException("FD Deposit Amount (fdamt) must be greater than zero.");
		}
		if (req.getFddate() == null || req.getFddate().trim().isEmpty()) {
			req.setFddate(LocalDate.now().toString());
		}

		req.setTotaldeposit(String.format(Locale.US, "%.2f", totDep));
		req.setTotalwithdrawal(String.format(Locale.US, "%.2f", totWd));
		req.setTotalbalance(String.format(Locale.US, "%.2f", totBal));
		req.setFdamt(String.format(Locale.US, "%.2f", fdAmt));
		if (req.getCreatedBy() == null || req.getCreatedBy().trim().isEmpty()) {
			req.setCreatedBy("Admin");
		}
		req.setCreatedDt(LocalDate.now().toString());

		BalanceChange bankDelta = applyBankDelta(req.getBankname(), fdAmt);
		MandateDepositToBank saved = mandateDepositRepo.save(req);
		syncMandateCommonTables(saved, fdAmt, bankDelta);
		return saved;
	}

	@Transactional
	public MandateDepositToBank updateMandateDeposit(int id, MandateDepositToBank req) {
		MandateDepositToBank existing = getMandateDepositById(id);
		double oldFd = round2(parseDoubleSafe(existing.getFdamt()));
		applyBankDelta(existing.getBankname(), -oldFd);
		deleteSyncedRows("MANDATE", Long.valueOf(id));
		req.setId(id);
		return saveMandateDeposit(req);
	}

	@Transactional
	public void deleteMandateDeposit(int id) {
		MandateDepositToBank existing = getMandateDepositById(id);
		double oldFd = round2(parseDoubleSafe(existing.getFdamt()));
		applyBankDelta(existing.getBankname(), -oldFd);
		deleteSyncedRows("MANDATE", Long.valueOf(id));
		mandateDepositRepo.deleteById(id);
	}

	private void syncMandateCommonTables(MandateDepositToBank m, double fdAmt, BalanceChange bankDelta) {
		Long sid = Long.valueOf(m.getId());
		String voucherNo = "MND-" + m.getId();
		String narration = "Mandate Deposit to " + safeStr(m.getBankname()) + " FD#" + safeStr(m.getFdno());

		AccountTransaction drRow = new AccountTransaction();
		drRow.setVoucherNo(voucherNo);
		drRow.setTxnDate(safeStr(m.getFddate()));
		drRow.setSourceModule("MANDATE");
		drRow.setSourceId(sid);
		drRow.setGlHeadName(safeStr(m.getBankname()));
		drRow.setContraGlHeadName("Fixed & Recurring Deposit");
		drRow.setAccountHolder(safeStr(m.getBankname()));
		drRow.setTransactionType("DEBIT");
		drRow.setDebitAmount(fdAmt);
		drRow.setCreditAmount(0.0);
		drRow.setPenaltyAmount(0.0);
		drRow.setNetAmount(fdAmt);
		drRow.setOpeningBalance(bankDelta.found ? bankDelta.openingBalance : 0.0);
		drRow.setClosingBalance(bankDelta.found ? bankDelta.closingBalance : fdAmt);
		drRow.setPaymentMode(safeStr(m.getPaymentby()).isEmpty() ? "BANK" : safeStr(m.getPaymentby()).toUpperCase());
		drRow.setStatus("DEPOSITED");
		drRow.setNarration(narration);
		drRow.setCreatedBy(safeStr(m.getCreatedBy()));
		drRow.setCreatedAt(nowTs());
		drRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(drRow);

		BankTransaction bt = new BankTransaction();
		bt.setVoucherNo(voucherNo);
		bt.setTxnDate(safeStr(m.getFddate()));
		bt.setSourceModule("MANDATE");
		bt.setSourceId(sid);
		bt.setBankId(bankDelta.bank != null ? safeStr(bankDelta.bank.getBankId()) : "");
		bt.setBankName(safeStr(m.getBankname()));
		bt.setBankAccountNo(bankDelta.bank != null ? safeStr(bankDelta.bank.getAccountNo()) : safeStr(m.getFdno()));
		bt.setGlHeadName("Mandate Deposit");
		bt.setTransactionType("CREDIT");
		bt.setDebitAmount(0.0);
		bt.setCreditAmount(fdAmt);
		bt.setUnclearedAmount(0.0);
		bt.setOpeningBalance(bankDelta.found ? bankDelta.openingBalance : 0.0);
		bt.setClosingBalance(bankDelta.found ? bankDelta.closingBalance : fdAmt);
		bt.setInstrumentType(safeStr(m.getPaymentby()).isEmpty() ? "FD" : safeStr(m.getPaymentby()));
		bt.setInstrumentNo(safeStr(m.getFdno()));
		bt.setInstrumentDate(safeStr(m.getFddate()));
		bt.setStatus("CLEARED");
		bt.setRemarks(narration);
		bt.setCreatedBy(safeStr(m.getCreatedBy()));
		bt.setCreatedAt(nowTs());
		bt.setUpdatedAt(nowTs());
		bankTransactionRepo.save(bt);
	}

	// ==================== CASH BOOK, TRANSFER BOOK, DAY BOOK, JOURNAL REPORT ====================

	@Transactional
	public Map<String, Object> getCashBook(String branchName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		List<AccountTransaction> rows = getAllAccountTransactions(null, null, branchName, null, fromDate, toDate)
				.stream()
				.filter(t -> "CASH".equalsIgnoreCase(safeStr(t.getPaymentMode()))
						|| "Cash in Hand".equalsIgnoreCase(safeStr(t.getGlHeadName())))
				.collect(Collectors.toList());
		return buildReportSummary(rows);
	}

	@Transactional
	public Map<String, Object> getTransferBook(String branchName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		List<AccountTransaction> rows = getAllAccountTransactions(null, null, branchName, null, fromDate, toDate)
				.stream()
				.filter(t -> "TRANSFER".equalsIgnoreCase(safeStr(t.getSourceModule()))
						|| "CONTRA".equalsIgnoreCase(safeStr(t.getSourceModule()))
						|| "TRANSFER".equalsIgnoreCase(safeStr(t.getPaymentMode())))
				.collect(Collectors.toList());
		return buildReportSummary(rows);
	}

	@Transactional
	public Map<String, Object> getDayBook(String branchName, String ledgerName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		List<AccountTransaction> rows = getAllAccountTransactions(null, null, branchName, ledgerName, fromDate, toDate);
		return buildReportSummary(rows);
	}

	@Transactional
	public Map<String, Object> getJournalReport(String branchName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		List<AccountTransaction> rows = getAllAccountTransactions(null, "JOURNAL", branchName, null, fromDate, toDate);
		return buildReportSummary(rows);
	}

	private Map<String, Object> buildReportSummary(List<AccountTransaction> rows) {
		BigDecimal totalCr = BigDecimal.ZERO;
		BigDecimal totalDr = BigDecimal.ZERO;
		for (AccountTransaction t : rows) {
			totalCr = totalCr.add(bd(t.getCreditAmount() != null ? t.getCreditAmount() : 0.0));
			totalDr = totalDr.add(bd(t.getDebitAmount() != null ? t.getDebitAmount() : 0.0));
		}
		Map<String, Object> res = new LinkedHashMap<>();
		res.put("totalCredit", totalCr.setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("totalDebit", totalDr.setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("netBalance", totalCr.subtract(totalDr).setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("rows", rows);
		return res;
	}

	// ==================== BANK STATEMENT & LEDGER REPORT ====================

	@Transactional
	public Map<String, Object> getBankStatement(String accountNo, String branchName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		double currentMasterBalance = 0.0;
		String resolvedAccountName = "";

		if (accountNo != null && !accountNo.trim().isEmpty()) {
			String needle = accountNo.trim().toLowerCase();
			Optional<ManageBank> bankOpt = manageBankRepo.findAll().stream()
					.filter(b -> (b.getAccountNo() != null && b.getAccountNo().toLowerCase().contains(needle))
							|| (b.getBankName() != null && b.getBankName().toLowerCase().contains(needle)))
					.findFirst();
			if (bankOpt.isPresent()) {
				ManageBank bankObj = bankOpt.get();
				String rawBal = (bankObj.getCurrentBalance() != null && !bankObj.getCurrentBalance().trim().isEmpty())
						? bankObj.getCurrentBalance()
						: bankObj.getOpeningBalance();
				currentMasterBalance = round2(parseDoubleSafe(rawBal));
				resolvedAccountName = safeStr(bankObj.getBankName());
			} else {
				Optional<SavingsAccountApplication> saOpt = savingAccountRepo.findAll().stream()
						.filter(s -> s.getAccountNo() != null && s.getAccountNo().toLowerCase().contains(needle))
						.findFirst();
				if (saOpt.isPresent()) {
					currentMasterBalance = round2(parseDoubleSafe(saOpt.get().getOpeningAmount()));
					resolvedAccountName = safeStr(saOpt.get().getCustomerName());
				}
			}
		}

		List<BankTransaction> btxns = getAllBankTransactions(null, accountNo, branchName, fromDate, toDate);
		// Sort chronological (oldest -> newest) for true running passbook calculation
		List<BankTransaction> sorted = new ArrayList<>(btxns);
		sorted.sort(Comparator.comparing((BankTransaction b) -> safeStr(b.getTxnDate()))
				.thenComparing(b -> b.getId() != null ? b.getId() : 0L));

		BigDecimal totalCredit = BigDecimal.ZERO;
		BigDecimal totalDebit = BigDecimal.ZERO;
		BigDecimal totalUnclear = BigDecimal.ZERO;
		for (BankTransaction bt : sorted) {
			boolean cleared = !"PENDING".equalsIgnoreCase(bt.getStatus()) && !"BOUNCED".equalsIgnoreCase(bt.getStatus());
			if (cleared) {
				totalCredit = totalCredit.add(bd(bt.getCreditAmount() != null ? bt.getCreditAmount() : 0.0));
				totalDebit = totalDebit.add(bd(bt.getDebitAmount() != null ? bt.getDebitAmount() : 0.0));
			} else if ("PENDING".equalsIgnoreCase(bt.getStatus())) {
				totalUnclear = totalUnclear.add(bd(bt.getUnclearedAmount() != null ? bt.getUnclearedAmount() : 0.0));
			}
		}

		// Opening balance before displayed transactions: currentMasterBalance - (clearedCredit - clearedDebit)
		double netPeriodChange = totalCredit.subtract(totalDebit).setScale(2, RoundingMode.HALF_UP).doubleValue();
		double openingBalance = (accountNo != null && !accountNo.trim().isEmpty())
				? sub2(currentMasterBalance, netPeriodChange)
				: 0.0;
		BigDecimal running = bd(openingBalance);

		List<Map<String, Object>> rows = new ArrayList<>();
		for (BankTransaction bt : sorted) {
			double cr = round2(bt.getCreditAmount() != null ? bt.getCreditAmount() : 0.0);
			double dr = round2(bt.getDebitAmount() != null ? bt.getDebitAmount() : 0.0);
			boolean cleared = !"PENDING".equalsIgnoreCase(bt.getStatus()) && !"BOUNCED".equalsIgnoreCase(bt.getStatus());
			if (cleared) {
				running = running.add(bd(cr)).subtract(bd(dr));
			}
			Map<String, Object> r = new LinkedHashMap<>();
			r.put("id", bt.getId());
			r.put("sourceModule", safeStr(bt.getSourceModule()));
			r.put("voucherNo", safeStr(bt.getVoucherNo()));
			r.put("branchName", !safeStr(bt.getBankName()).isEmpty() ? safeStr(bt.getBankName()) : safeStr(bt.getBranchName()));
			r.put("accountNo", !safeStr(bt.getCustomerAccountNo()).isEmpty() ? safeStr(bt.getCustomerAccountNo()) : safeStr(bt.getBankAccountNo()));
			r.put("entryDate", safeStr(bt.getTxnDate()));
			r.put("glHead", safeStr(bt.getGlHeadName()));
			r.put("narration", safeStr(bt.getRemarks()));
			r.put("instrumentType", safeStr(bt.getInstrumentType()));
			r.put("instrumentNo", safeStr(bt.getInstrumentNo()));
			r.put("status", safeStr(bt.getStatus()));
			r.put("credit", cr);
			r.put("debit", dr);
			r.put("uncleared", round2(bt.getUnclearedAmount() != null ? bt.getUnclearedAmount() : 0.0));
			r.put("runningBalance", running.setScale(2, RoundingMode.HALF_UP).doubleValue());
			rows.add(r);
		}

		Map<String, Object> res = new LinkedHashMap<>();
		res.put("accountNo", safeStr(accountNo));
		res.put("accountName", resolvedAccountName);
		res.put("openingBalance", openingBalance);
		res.put("currentBalance", currentMasterBalance);
		res.put("totalCredit", totalCredit.setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("totalDebit", totalDebit.setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("totalUncleared", totalUnclear.setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("closingBalance", running.setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("rows", rows);
		return res;
	}

	@Transactional
	public Map<String, Object> getLedgerReport(String ledgerName, String branchName, String fromDate, String toDate) {
		ensureCommonTablesBackfilled();
		List<AccountTransaction> txns = getAllAccountTransactions(null, null, branchName, ledgerName, fromDate, toDate);
		List<AccountTransaction> sorted = new ArrayList<>(txns);
		sorted.sort(Comparator.comparing((AccountTransaction t) -> safeStr(t.getTxnDate()))
				.thenComparing(t -> t.getId() != null ? t.getId() : 0L));

		BigDecimal totalCredit = BigDecimal.ZERO;
		BigDecimal totalDebit = BigDecimal.ZERO;
		BigDecimal running = BigDecimal.ZERO;

		List<Map<String, Object>> rows = new ArrayList<>();
		for (AccountTransaction t : sorted) {
			double dr = round2(t.getDebitAmount() != null ? t.getDebitAmount() : 0.0);
			double cr = round2(t.getCreditAmount() != null ? t.getCreditAmount() : 0.0);
			totalDebit = totalDebit.add(bd(dr));
			totalCredit = totalCredit.add(bd(cr));
			running = running.add(bd(cr)).subtract(bd(dr));

			Map<String, Object> r = new LinkedHashMap<>();
			r.put("id", t.getId());
			r.put("entryDate", safeStr(t.getTxnDate()));
			r.put("voucherNo", safeStr(t.getVoucherNo()));
			r.put("glHead", safeStr(t.getGlHeadName()));
			r.put("contraGlHead", safeStr(t.getContraGlHeadName()));
			r.put("narration", safeStr(t.getNarration()));
			r.put("accountNo", !safeStr(t.getAccountNo()).isEmpty() ? safeStr(t.getAccountNo()) : safeStr(t.getSourceModule()));
			r.put("sourceModule", safeStr(t.getSourceModule()));
			r.put("status", safeStr(t.getStatus()));
			r.put("debit", dr);
			r.put("credit", cr);
			r.put("runningBalance", running.setScale(2, RoundingMode.HALF_UP).doubleValue());
			rows.add(r);
		}

		Map<String, Object> res = new LinkedHashMap<>();
		res.put("ledgerName", safeStr(ledgerName));
		res.put("totalCredit", totalCredit.setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("totalDebit", totalDebit.setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("netBalance", totalCredit.subtract(totalDebit).setScale(2, RoundingMode.HALF_UP).doubleValue());
		res.put("rows", rows);
		return res;
	}

	// ==================== IDEMPOTENT BACKFILL ====================

	@Transactional
	public synchronized void ensureCommonTablesBackfilled() {
		if (backfillCompleted) {
			return;
		}
		if (accountTransactionRepo.count() == 0) {
			for (AccountLedgerEntry e : ledgerEntryRepo.findAll()) {
				syncLedgerEntryCommonTables(e, new BalanceChange(false, 0.0, round2(e.getBalance() != null ? e.getBalance() : 0.0), null, null));
			}
			for (PaymentEntry2Modal p : outgoingPaymentRepo.findAll()) {
				syncPaymentCommonTables(p, round2(parseDoubleSafe(p.getAmount())), new BalanceChange(false, 0.0, 0.0, null, null));
			}
			for (AccountReceipt r : accountReceiptRepo.findAll()) {
				syncReceiptCommonTables(r, new BalanceChange(false, 0.0, round2(r.getAccountBalance() != null ? r.getAccountBalance() : 0.0), null, null),
						new BalanceChange(false, 0.0, round2(r.getSourceBalance() != null ? r.getSourceBalance() : 0.0), null, null));
			}
			for (AccountTransfer t : accountTransferRepo.findAll()) {
				syncTransferCommonTables(t, new BalanceChange(false, 0.0, round2(t.getBalance() != null ? t.getBalance() : 0.0), null, null),
						new BalanceChange(false, 0.0, 0.0, null, null));
			}
			for (JournalEntry j : journalEntryRepo.findAll()) {
				syncJournalCommonTables(j, round2(parseDoubleSafe(j.getAmount())));
			}
			for (AccountChequeClearing c : chequeClearingRepo.findAll()) {
				syncChequeCommonTables(c, new BalanceChange(false, 0.0, round2(c.getBalance() != null ? c.getBalance() : 0.0), null, null),
						new BalanceChange(false, 0.0, round2(c.getSourceBalance() != null ? c.getSourceBalance() : 0.0), null, null));
			}
			for (ContraEntry c : contraEntryRepo.findAll()) {
				syncContraCommonTables(c, round2(parseDoubleSafe(c.getAmount())),
						new BalanceChange(false, 0.0, 0.0, null, null),
						new BalanceChange(false, 0.0, 0.0, null, null));
			}
		}
		backfillCompleted = true;
	}

	// ==================== INTERNAL HELPERS ====================

	private void deleteSyncedRows(String sourceModule, Long sourceId) {
		accountTransactionRepo.deleteBySourceModuleAndSourceId(sourceModule, sourceId);
		bankTransactionRepo.deleteBySourceModuleAndSourceId(sourceModule, sourceId);
	}

	private BalanceChange applySavingsAccountDelta(String accountNo, double delta) {
		if (accountNo == null || accountNo.trim().isEmpty()) {
			return new BalanceChange(false, 0.0, 0.0, null, null);
		}
		String needle = accountNo.trim().toLowerCase();
		Optional<SavingsAccountApplication> saOpt = savingAccountRepo.findAll().stream()
				.filter(sa -> sa.getAccountNo() != null && sa.getAccountNo().trim().toLowerCase().equals(needle))
				.findFirst();
		if (!saOpt.isPresent()) {
			return new BalanceChange(false, 0.0, 0.0, null, null);
		}
		SavingsAccountApplication sa = saOpt.get();
		double current = round2(parseDoubleSafe(sa.getOpeningAmount()));
		double next = add2(current, delta);
		if (delta < 0 && next < 0) {
			throw new IllegalArgumentException(
					"Insufficient balance in account " + sa.getAccountNo() + ". Available balance: " + String.format(Locale.US, "%.2f", current));
		}
		sa.setOpeningAmount(String.format(Locale.US, "%.2f", next));
		savingAccountRepo.save(sa);
		return new BalanceChange(true, current, next, sa, null);
	}

	private BalanceChange applyBankDelta(String bankOrCash, double delta) {
		if (bankOrCash == null || bankOrCash.trim().isEmpty() || "Cash".equalsIgnoreCase(bankOrCash.trim())
				|| "Cash in Hand".equalsIgnoreCase(bankOrCash.trim()) || "Cash Counter".equalsIgnoreCase(bankOrCash.trim())) {
			return new BalanceChange(false, 0.0, 0.0, null, null);
		}
		String needle = bankOrCash.trim().toLowerCase();
		Optional<ManageBank> bankOpt = manageBankRepo.findAll().stream()
				.filter(b -> (b.getBankName() != null && b.getBankName().trim().toLowerCase().equals(needle))
						|| (b.getAccountNo() != null && b.getAccountNo().trim().toLowerCase().equals(needle))
						|| (b.getBankId() != null && b.getBankId().trim().toLowerCase().equals(needle)))
				.findFirst();
		if (!bankOpt.isPresent()) {
			return new BalanceChange(false, 0.0, 0.0, null, null);
		}
		ManageBank b = bankOpt.get();
		String rawCur = (b.getCurrentBalance() != null && !b.getCurrentBalance().trim().isEmpty())
				? b.getCurrentBalance()
				: b.getOpeningBalance();
		double current = round2(parseDoubleSafe(rawCur));
		double next = add2(current, delta);
		b.setCurrentBalance(String.format(Locale.US, "%.2f", next));
		manageBankRepo.save(b);
		return new BalanceChange(true, current, next, null, b);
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

	private String formatModuleLabel(String sourceModule) {
		if (sourceModule == null) return "Transaction";
		switch (sourceModule.toUpperCase()) {
			case "LEDGER_ENTRY": return "Cashier / Ledger";
			case "PAYMENT": return "Outgoing Payment";
			case "RECEIPT": return "Incoming Receipt";
			case "TRANSFER": return "Cash / Account Transfer";
			case "JOURNAL": return "Manual Journal";
			case "CHEQUE": return "Cheque Clearing";
			case "CONTRA": return "Contra Entry";
			case "INCENTIVE": return "Incentive Payment";
			case "MIS_INTEREST": return "MIS Interest Payment";
			case "MANDATE": return "Mandate Deposit";
			case "MANUAL": return "Direct Account Txn";
			case "MANUAL_BANK": return "Direct Bank Txn";
			default: return sourceModule;
		}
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

	private String nowTs() {
		return LocalDateTime.now().format(TS_FMT);
	}
}
