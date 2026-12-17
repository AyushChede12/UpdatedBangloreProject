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
import com.society.application.model.AccountLedgerEntry;
import com.society.application.model.AccountLegMaster;
import com.society.application.model.AccountReceipt;
import com.society.application.model.AccountTransfer;
import com.society.application.model.ContraEntry;
import com.society.application.model.JournalEntry;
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

	@PostMapping("/ledgers/save")
	public ResponseEntity<ApiResponse<Object>> saveLedger(@RequestBody AccountLegMaster req) {
		try {
			AccountLegMaster saved = accountsService.saveLedger(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Ledger saved successfully.", saved));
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

	@PostMapping("/ledger-entries/save")
	public ResponseEntity<ApiResponse<Object>> saveLedgerEntry(@RequestBody AccountLedgerEntry req) {
		try {
			AccountLedgerEntry saved = accountsService.saveLedgerEntry(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cashier / Ledger entry saved successfully.", saved));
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

	@PostMapping("/payments/save")
	public ResponseEntity<ApiResponse<Object>> savePayment(@RequestBody PaymentEntry2Modal req) {
		try {
			PaymentEntry2Modal saved = accountsService.savePayment(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Outgoing payment saved successfully.", saved));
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

	@PostMapping("/receipts/save")
	public ResponseEntity<ApiResponse<Object>> saveReceipt(@RequestBody AccountReceipt req) {
		try {
			AccountReceipt saved = accountsService.saveReceipt(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Receipt saved successfully.", saved));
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

	@PostMapping("/transfers/save")
	public ResponseEntity<ApiResponse<Object>> saveTransfer(@RequestBody AccountTransfer req) {
		try {
			AccountTransfer saved = accountsService.saveTransfer(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Transfer completed successfully.", saved));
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

	@PostMapping("/journals/save")
	public ResponseEntity<ApiResponse<Object>> saveJournal(@RequestBody JournalEntry req) {
		try {
			JournalEntry saved = accountsService.saveJournal(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Journal voucher posted successfully.", saved));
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

	@PostMapping("/contras/save")
	public ResponseEntity<ApiResponse<Object>> saveContra(@RequestBody ContraEntry req) {
		try {
			ContraEntry saved = accountsService.saveContra(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Contra entry saved successfully.", saved));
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
}
