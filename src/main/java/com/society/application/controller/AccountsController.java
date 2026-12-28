package com.society.application.controller;

import java.util.List;
import java.util.Map;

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
import com.society.application.model.AccountChequeClearing;
import com.society.application.model.AccountIncentivePayment;
import com.society.application.model.AccountLedgerEntry;
import com.society.application.model.AccountLegMaster;
import com.society.application.model.AccountMisInterestPayment;
import com.society.application.model.AccountReceipt;
import com.society.application.model.AccountTransaction;
import com.society.application.model.AccountTransfer;
import com.society.application.model.AddFinancialConsultant;
import com.society.application.model.BankTransaction;
import com.society.application.model.ContraEntry;
import com.society.application.model.JournalEntry;
import com.society.application.model.MandateDepositToBank;
import com.society.application.model.PaymentEntry2Modal;
import com.society.application.service.AccountsService;

@RestController
@RequestMapping("/api/accounts")
public class AccountsController {

	@Autowired
	private AccountsService accountsService;

	// ==================== MASTER & LOOKUP ENDPOINTS ====================

	@GetMapping("/branches")
	public ResponseEntity<ApiResponse<Object>> getBranches() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Branches fetched", accountsService.getAllBranches()));
	}

	@GetMapping("/banks")
	public ResponseEntity<ApiResponse<Object>> getBanks() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Banks fetched", accountsService.getAllBanks()));
	}

	@GetMapping("/savings-accounts")
	public ResponseEntity<ApiResponse<Object>> getSavingsAccounts() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Savings accounts fetched",
				accountsService.getAllSavingsAccounts()));
	}

	@GetMapping("/lookup-account")
	public ResponseEntity<ApiResponse<Object>> lookupAccount(
			@RequestParam(required = false) String accountNo,
			@RequestParam(required = false) String query) {
		Map<String, Object> account = accountsService.lookupAccount(accountNo, query);
		if (account == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(ApiResponse.error(HttpStatus.NOT_FOUND, "Account not found."));
		}
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Account found", account));
	}

	@GetMapping("/next-numbers")
	public ResponseEntity<ApiResponse<Object>> getNextNumbers() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Next voucher numbers fetched",
				accountsService.getNextVoucherNumbers()));
	}

	// ==================== LEDGER MASTER ====================

	@GetMapping("/ledgers")
	public ResponseEntity<ApiResponse<Object>> getLedgers() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledgers fetched", accountsService.getAllLedgers()));
	}

	@GetMapping("/ledgers/{id}")
	public ResponseEntity<ApiResponse<Object>> getLedgerById(@PathVariable int id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledger fetched", accountsService.getLedgerById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/ledgers/save")
	public ResponseEntity<ApiResponse<Object>> saveLedger(@RequestBody AccountLegMaster req) {
		try {
			AccountLegMaster saved = accountsService.saveLedger(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledger saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/ledgers/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateLedger(@PathVariable int id, @RequestBody AccountLegMaster req) {
		try {
			AccountLegMaster updated = accountsService.updateLedger(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledger updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/ledgers/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteLedger(@PathVariable int id) {
		try {
			accountsService.deleteLedger(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledger deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== CASHIER / NEW LEDGER ENTRY ====================

	@GetMapping("/ledger-entries")
	public ResponseEntity<ApiResponse<Object>> getLedgerEntries(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		List<AccountLedgerEntry> list = accountsService.getAllLedgerEntries(branchName, fromDate, toDate);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledger entries fetched", list));
	}

	@GetMapping("/ledger-entries/{id}")
	public ResponseEntity<ApiResponse<Object>> getLedgerEntryById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledger entry fetched",
					accountsService.getLedgerEntryById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/ledger-entries/save")
	public ResponseEntity<ApiResponse<Object>> saveLedgerEntry(@RequestBody AccountLedgerEntry req) {
		try {
			AccountLedgerEntry saved = accountsService.saveLedgerEntry(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cashier / Ledger entry saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/ledger-entries/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateLedgerEntry(@PathVariable Long id, @RequestBody AccountLedgerEntry req) {
		try {
			AccountLedgerEntry updated = accountsService.updateLedgerEntry(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cashier / Ledger entry updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/ledger-entries/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteLedgerEntry(@PathVariable Long id) {
		try {
			accountsService.deleteLedgerEntry(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Entry deleted and balance updated.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== OUTGOING PAYMENT ====================

	@GetMapping("/payments")
	public ResponseEntity<ApiResponse<Object>> getPayments(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Payments fetched",
				accountsService.getAllPayments(branchName, fromDate, toDate)));
	}

	@GetMapping("/payments/{id}")
	public ResponseEntity<ApiResponse<Object>> getPaymentById(@PathVariable int id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Payment fetched", accountsService.getPaymentById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/payments/save")
	public ResponseEntity<ApiResponse<Object>> savePayment(@RequestBody PaymentEntry2Modal req) {
		try {
			PaymentEntry2Modal saved = accountsService.savePayment(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Outgoing payment saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/payments/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updatePayment(@PathVariable int id, @RequestBody PaymentEntry2Modal req) {
		try {
			PaymentEntry2Modal updated = accountsService.updatePayment(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Outgoing payment updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/payments/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deletePayment(@PathVariable int id) {
		try {
			accountsService.deletePayment(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Payment deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== INCOMING RECEIPT ====================

	@GetMapping("/receipts")
	public ResponseEntity<ApiResponse<Object>> getReceipts(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Receipts fetched",
				accountsService.getAllReceipts(branchName, fromDate, toDate)));
	}

	@GetMapping("/receipts/{id}")
	public ResponseEntity<ApiResponse<Object>> getReceiptById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Receipt fetched", accountsService.getReceiptById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/receipts/save")
	public ResponseEntity<ApiResponse<Object>> saveReceipt(@RequestBody AccountReceipt req) {
		try {
			AccountReceipt saved = accountsService.saveReceipt(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Receipt saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/receipts/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateReceipt(@PathVariable Long id, @RequestBody AccountReceipt req) {
		try {
			AccountReceipt updated = accountsService.updateReceipt(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Receipt updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/receipts/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteReceipt(@PathVariable Long id) {
		try {
			accountsService.deleteReceipt(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Receipt deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== CASH / ACCOUNT TRANSFER ====================

	@GetMapping("/transfers")
	public ResponseEntity<ApiResponse<Object>> getTransfers() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transfers fetched",
				accountsService.getAllTransfers()));
	}

	@GetMapping("/transfers/{id}")
	public ResponseEntity<ApiResponse<Object>> getTransferById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transfer fetched", accountsService.getTransferById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/transfers/save")
	public ResponseEntity<ApiResponse<Object>> saveTransfer(@RequestBody AccountTransfer req) {
		try {
			AccountTransfer saved = accountsService.saveTransfer(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transfer completed successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/transfers/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateTransfer(@PathVariable Long id, @RequestBody AccountTransfer req) {
		try {
			AccountTransfer updated = accountsService.updateTransfer(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transfer updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/transfers/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteTransfer(@PathVariable Long id) {
		try {
			accountsService.deleteTransfer(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transfer reversed and deleted.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== MANUAL JOURNAL ====================

	@GetMapping("/journals")
	public ResponseEntity<ApiResponse<Object>> getJournals(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Journal entries fetched",
				accountsService.getAllJournals(branchName, fromDate, toDate)));
	}

	@GetMapping("/journals/{id}")
	public ResponseEntity<ApiResponse<Object>> getJournalById(@PathVariable int id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Journal entry fetched", accountsService.getJournalById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/journals/save")
	public ResponseEntity<ApiResponse<Object>> saveJournal(@RequestBody JournalEntry req) {
		try {
			JournalEntry saved = accountsService.saveJournal(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Journal voucher posted successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/journals/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateJournal(@PathVariable int id, @RequestBody JournalEntry req) {
		try {
			JournalEntry updated = accountsService.updateJournal(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Journal voucher updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/journals/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteJournal(@PathVariable int id) {
		try {
			accountsService.deleteJournal(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Journal entry deleted.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== CHEQUE CLEARING ====================

	@GetMapping("/cheques")
	public ResponseEntity<ApiResponse<Object>> getCheques() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cheque clearings fetched",
				accountsService.getAllCheques()));
	}

	@GetMapping("/cheques/{id}")
	public ResponseEntity<ApiResponse<Object>> getChequeById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cheque entry fetched", accountsService.getChequeById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@GetMapping("/cheques/pending")
	public ResponseEntity<ApiResponse<Object>> getPendingCheques() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Pending cheques fetched",
				accountsService.getPendingChequeReceipts()));
	}

	@PostMapping("/cheques/save")
	public ResponseEntity<ApiResponse<Object>> saveCheque(@RequestBody AccountChequeClearing req) {
		try {
			AccountChequeClearing saved = accountsService.saveChequeClearing(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cheque clearing entry saved.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/cheques/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateCheque(@PathVariable Long id, @RequestBody AccountChequeClearing req) {
		try {
			AccountChequeClearing updated = accountsService.updateCheque(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cheque clearing entry updated.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/cheques/status/{id}")
	public ResponseEntity<ApiResponse<Object>> updateChequeStatus(
			@PathVariable Long id,
			@RequestParam String status) {
		try {
			AccountChequeClearing updated = accountsService.updateChequeStatus(id, status);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cheque status updated to " + updated.getStatus(), updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/cheques/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteCheque(@PathVariable Long id) {
		try {
			accountsService.deleteCheque(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cheque entry deleted.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== CONTRA ENTRY ====================

	@GetMapping("/contras")
	public ResponseEntity<ApiResponse<Object>> getContras(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Contra entries fetched",
				accountsService.getAllContras(branchName, fromDate, toDate)));
	}

	@GetMapping("/contras/{id}")
	public ResponseEntity<ApiResponse<Object>> getContraById(@PathVariable int id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Contra entry fetched", accountsService.getContraById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/contras/save")
	public ResponseEntity<ApiResponse<Object>> saveContra(@RequestBody ContraEntry req) {
		try {
			ContraEntry saved = accountsService.saveContra(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Contra entry saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/contras/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateContra(@PathVariable int id, @RequestBody ContraEntry req) {
		try {
			ContraEntry updated = accountsService.updateContra(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Contra entry updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/contras/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteContra(@PathVariable int id) {
		try {
			accountsService.deleteContra(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Contra entry deleted.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== COMMON TABLE 1: ACCOUNT_TRANSACTION CRUD ====================

	@GetMapping("/account-transactions")
	public ResponseEntity<ApiResponse<Object>> getAccountTransactions(
			@RequestParam(required = false) String voucherNo,
			@RequestParam(required = false) String moduleFilter,
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String ledgerName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Account transactions fetched",
				accountsService.getAllAccountTransactions(voucherNo, moduleFilter, branchName, ledgerName, fromDate, toDate)));
	}

	@GetMapping("/account-transactions/{id}")
	public ResponseEntity<ApiResponse<Object>> getAccountTransactionById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Account transaction fetched",
					accountsService.getAccountTransactionById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/account-transactions/save")
	public ResponseEntity<ApiResponse<Object>> saveDirectAccountTransaction(@RequestBody AccountTransaction req) {
		try {
			AccountTransaction saved = accountsService.saveDirectAccountTransaction(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Account transaction saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/account-transactions/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateDirectAccountTransaction(@PathVariable Long id,
			@RequestBody AccountTransaction req) {
		try {
			AccountTransaction updated = accountsService.updateDirectAccountTransaction(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Account transaction updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/account-transactions/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteDirectAccountTransaction(@PathVariable Long id) {
		try {
			accountsService.deleteDirectAccountTransaction(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Account transaction deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== COMMON TABLE 2: BANK_TRANSACTION CRUD ====================

	@GetMapping("/bank-transactions")
	public ResponseEntity<ApiResponse<Object>> getBankTransactions(
			@RequestParam(required = false) String voucherNo,
			@RequestParam(required = false) String accountOrBank,
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Bank transactions fetched",
				accountsService.getAllBankTransactions(voucherNo, accountOrBank, branchName, fromDate, toDate)));
	}

	@GetMapping("/bank-transactions/{id}")
	public ResponseEntity<ApiResponse<Object>> getBankTransactionById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Bank transaction fetched",
					accountsService.getBankTransactionById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/bank-transactions/save")
	public ResponseEntity<ApiResponse<Object>> saveDirectBankTransaction(@RequestBody BankTransaction req) {
		try {
			BankTransaction saved = accountsService.saveDirectBankTransaction(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Bank transaction saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/bank-transactions/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateDirectBankTransaction(@PathVariable Long id,
			@RequestBody BankTransaction req) {
		try {
			BankTransaction updated = accountsService.updateDirectBankTransaction(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Bank transaction updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/bank-transactions/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteDirectBankTransaction(@PathVariable Long id) {
		try {
			accountsService.deleteDirectBankTransaction(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Bank transaction deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== UNIFIED TRANSACTION REGISTER & REPORTS ====================

	@GetMapping("/transactions")
	public ResponseEntity<ApiResponse<Object>> getTransactions(
			@RequestParam(required = false) String voucherNo,
			@RequestParam(required = false) String moduleFilter,
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transactions fetched",
				accountsService.getUnifiedTransactions(voucherNo, moduleFilter, branchName, fromDate, toDate)));
	}

	@PostMapping("/transactions/delete")
	public ResponseEntity<ApiResponse<Object>> deleteTransaction(
			@RequestParam String sourceModule,
			@RequestParam Long sourceId) {
		try {
			accountsService.deleteUnifiedTransaction(sourceModule, sourceId);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transaction deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@GetMapping("/bank-statement")
	public ResponseEntity<ApiResponse<Object>> getBankStatement(
			@RequestParam(required = false) String accountNo,
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Bank statement fetched",
				accountsService.getBankStatement(accountNo, branchName, fromDate, toDate)));
	}

	@GetMapping("/ledger-report")
	public ResponseEntity<ApiResponse<Object>> getLedgerReport(
			@RequestParam(required = false) String ledgerName,
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledger report fetched",
				accountsService.getLedgerReport(ledgerName, branchName, fromDate, toDate)));
	}

	// ==================== MANAGE TEAM, ADVISOR & MIS POLICY LOOKUPS ====================

	@GetMapping("/team-members")
	public ResponseEntity<ApiResponse<Object>> getTeamMembers() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Team members fetched from Manage Team",
				accountsService.getAllTeamMembers()));
	}

	@GetMapping("/lookup-team-member")
	public ResponseEntity<ApiResponse<Object>> lookupTeamMember(@RequestParam String code) {
		Map<String, Object> tm = accountsService.lookupTeamMember(code);
		if (tm == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(ApiResponse.error(HttpStatus.NOT_FOUND, "Team member not found."));
		}
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Team member found", tm));
	}

	@GetMapping("/mis-policies")
	public ResponseEntity<ApiResponse<Object>> getMisPolicies() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "MIS policies fetched",
				accountsService.getAllMisPolicies()));
	}

	@GetMapping("/lookup-mis-policy")
	public ResponseEntity<ApiResponse<Object>> lookupMisPolicy(@RequestParam String policyno) {
		Map<String, Object> pol = accountsService.lookupMisPolicy(policyno);
		if (pol == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(ApiResponse.error(HttpStatus.NOT_FOUND, "MIS policy not found."));
		}
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "MIS policy found", pol));
	}

	@GetMapping("/advisors")
	public ResponseEntity<ApiResponse<Object>> getAdvisors() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Advisors fetched", accountsService.getAllAdvisors()));
	}

	@GetMapping("/lookup-advisor")
	public ResponseEntity<ApiResponse<Object>> lookupAdvisor(@RequestParam String code) {
		AddFinancialConsultant adv = accountsService.lookupAdvisor(code);
		if (adv == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(ApiResponse.error(HttpStatus.NOT_FOUND, "Advisor not found."));
		}
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Advisor found", adv));
	}

	// ==================== INCENTIVE PAYMENT CRUD ====================

	@GetMapping("/incentives")
	public ResponseEntity<ApiResponse<Object>> getIncentives(
			@RequestParam(required = false) String monthname,
			@RequestParam(required = false) String code) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Incentive payments fetched",
				accountsService.getAllIncentivePayments(monthname, code)));
	}

	@GetMapping("/incentives/{id}")
	public ResponseEntity<ApiResponse<Object>> getIncentiveById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Incentive payment fetched",
					accountsService.getIncentivePaymentById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/incentives/save")
	public ResponseEntity<ApiResponse<Object>> saveIncentive(@RequestBody AccountIncentivePayment req) {
		try {
			AccountIncentivePayment saved = accountsService.saveIncentivePayment(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Incentive payment saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/incentives/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateIncentive(@PathVariable Long id,
			@RequestBody AccountIncentivePayment req) {
		try {
			AccountIncentivePayment updated = accountsService.updateIncentivePayment(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Incentive payment updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/incentives/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteIncentive(@PathVariable Long id) {
		try {
			accountsService.deleteIncentivePayment(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Incentive payment deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== MIS INTEREST PAYMENT CRUD ====================

	@GetMapping("/mis-interests")
	public ResponseEntity<ApiResponse<Object>> getMisInterests() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "MIS interest payments fetched",
				accountsService.getAllMisPayments()));
	}

	@GetMapping("/mis-interests/{id}")
	public ResponseEntity<ApiResponse<Object>> getMisInterestById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "MIS interest payment fetched",
					accountsService.getMisPaymentById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/mis-interests/save")
	public ResponseEntity<ApiResponse<Object>> saveMisInterest(@RequestBody AccountMisInterestPayment req) {
		try {
			AccountMisInterestPayment saved = accountsService.saveMisPayment(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "MIS interest payment saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/mis-interests/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateMisInterest(@PathVariable Long id,
			@RequestBody AccountMisInterestPayment req) {
		try {
			AccountMisInterestPayment updated = accountsService.updateMisPayment(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "MIS interest payment updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/mis-interests/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteMisInterest(@PathVariable Long id) {
		try {
			accountsService.deleteMisPayment(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "MIS interest payment deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== MANDATE DEPOSIT TO BANK CRUD ====================

	@GetMapping("/mandates")
	public ResponseEntity<ApiResponse<Object>> getMandates() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Mandate deposits fetched",
				accountsService.getAllMandateDeposits()));
	}

	@GetMapping("/mandates/{id}")
	public ResponseEntity<ApiResponse<Object>> getMandateById(@PathVariable int id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Mandate deposit fetched",
					accountsService.getMandateDepositById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/mandates/save")
	public ResponseEntity<ApiResponse<Object>> saveMandate(@RequestBody MandateDepositToBank req) {
		try {
			MandateDepositToBank saved = accountsService.saveMandateDeposit(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Mandate deposit saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/mandates/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateMandate(@PathVariable int id,
			@RequestBody MandateDepositToBank req) {
		try {
			MandateDepositToBank updated = accountsService.updateMandateDeposit(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Mandate deposit updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/mandates/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteMandate(@PathVariable int id) {
		try {
			accountsService.deleteMandateDeposit(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Mandate deposit deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	// ==================== ACCOUNT REPORTS ====================

	@GetMapping("/cash-book")
	public ResponseEntity<ApiResponse<Object>> getCashBook(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cash book fetched",
				accountsService.getCashBook(branchName, fromDate, toDate)));
	}

	@GetMapping("/transfer-book")
	public ResponseEntity<ApiResponse<Object>> getTransferBook(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transfer book fetched",
				accountsService.getTransferBook(branchName, fromDate, toDate)));
	}

	@GetMapping("/day-book")
	public ResponseEntity<ApiResponse<Object>> getDayBook(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String ledgerName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Day book fetched",
				accountsService.getDayBook(branchName, ledgerName, fromDate, toDate)));
	}

	@GetMapping("/journal-report")
	public ResponseEntity<ApiResponse<Object>> getJournalReport(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Journal report fetched",
				accountsService.getJournalReport(branchName, fromDate, toDate)));
	}
}
