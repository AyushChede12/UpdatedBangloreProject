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
import com.society.application.model.ShareTransferMaster;
import com.society.application.service.SharesService;

@RestController
@RequestMapping("/api/shares")
public class SharesController {

	@Autowired
	private SharesService sharesService;

	@GetMapping("/bootstrap")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getBootstrap() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"Share transfer master data fetched", sharesService.getTransferBootstrap()));
	}

	@GetMapping("/customers")
	public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getCustomers() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"Customers fetched from ClientMaster", sharesService.getAllCustomersFromClientMaster()));
	}

	@GetMapping("/banks")
	public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getBanks() {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"Banks fetched from ManageBank", sharesService.getAllBanksFromBankMaster()));
	}

	@GetMapping("/transfers")
	public ResponseEntity<ApiResponse<List<ShareTransferMaster>>> getAllTransfers(
			@RequestParam(required = false) String transferType,
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate,
			@RequestParam(required = false) String search) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"Share transfers fetched",
				sharesService.getAllShareTransfers(transferType, branchName, fromDate, toDate, search)));
	}

	@GetMapping("/transfers/{id}")
	public ResponseEntity<ApiResponse<Object>> getTransferById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
					"Share transfer fetched", sharesService.getShareTransferById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(ApiResponse.error(HttpStatus.NOT_FOUND, ex.getMessage()));
		}
	}

	@PostMapping("/transfers/save")
	public ResponseEntity<ApiResponse<Object>> saveTransfer(@RequestBody ShareTransferMaster req) {
		try {
			ShareTransferMaster saved = sharesService.saveShareTransfer(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
					"Share transfer completed successfully (" + saved.getVoucherNo() + ").", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest()
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/transfers/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateTransfer(@PathVariable Long id,
			@RequestBody ShareTransferMaster req) {
		try {
			ShareTransferMaster updated = sharesService.updateShareTransfer(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
					"Share transfer updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest()
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/transfers/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteTransfer(@PathVariable Long id) {
		try {
			sharesService.deleteShareTransfer(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
					"Share transfer deleted and share/ledger balances reversed.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest()
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@GetMapping("/unalloted")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getUnallotedShares(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String search,
			@RequestParam(required = false) Boolean onlyZero) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"Unallotted share data fetched",
				sharesService.getUnallotedShareData(branchName, search, onlyZero)));
	}

	@GetMapping("/certificates")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getCertificates(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String customerId,
			@RequestParam(required = false) String certificateNo,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate,
			@RequestParam(required = false) String search) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"Share certificates fetched",
				sharesService.getShareCertificates(branchName, customerId, certificateNo, fromDate, toDate, search)));
	}

	@GetMapping("/dno-report")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getDnoReport(
			@RequestParam(required = false) String branchName,
			@RequestParam(required = false) String fromDate,
			@RequestParam(required = false) String toDate,
			@RequestParam(required = false) String memberName,
			@RequestParam(required = false) String memberNo,
			@RequestParam(required = false) String clientNo) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"DNO register fetched",
				sharesService.getDnoReport(branchName, fromDate, toDate, memberName, memberNo, clientNo)));
	}

	@PostMapping("/generate-dno")
	public ResponseEntity<ApiResponse<Map<String, Object>>> generateDno(
			@RequestParam(required = false) String branchName) {
		Map<String, Object> result = sharesService.generateMissingDnos(branchName);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"Generated/updated " + result.get("totalGenerated") + " DNO record(s).", result));
	}
}
