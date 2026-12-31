package com.society.application.controller;

import java.util.List;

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
import com.society.application.model.LoanScheme;
import com.society.application.service.LoanService;

@RestController
@RequestMapping("/api/loan")
public class LoanController {

	@Autowired
	private LoanService loanService;

	@GetMapping("/schemes")
	public ResponseEntity<ApiResponse<List<LoanScheme>>> getSchemes(
			@RequestParam(required = false) String search) {
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
				"Loan schemes fetched", loanService.getAllLoanSchemes(search)));
	}

	@GetMapping("/schemes/{id}")
	public ResponseEntity<ApiResponse<Object>> getSchemeById(@PathVariable int id) {
		try {
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
					"Loan scheme fetched", loanService.getLoanSchemeById(id)));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(ApiResponse.error(HttpStatus.NOT_FOUND, ex.getMessage()));
		}
	}

	@PostMapping("/schemes/save")
	public ResponseEntity<ApiResponse<Object>> saveScheme(@RequestBody LoanScheme req) {
		try {
			LoanScheme saved = loanService.saveLoanScheme(req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
					"Loan scheme saved successfully.", saved));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest()
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/schemes/update/{id}")
	public ResponseEntity<ApiResponse<Object>> updateScheme(@PathVariable int id,
			@RequestBody LoanScheme req) {
		try {
			LoanScheme updated = loanService.updateLoanScheme(id, req);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
					"Loan scheme updated successfully.", updated));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest()
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}

	@PostMapping("/schemes/delete/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteScheme(@PathVariable int id) {
		try {
			loanService.deleteLoanScheme(id);
			return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK,
					"Loan scheme deleted successfully.", null));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest()
					.body(ApiResponse.error(HttpStatus.BAD_REQUEST, ex.getMessage()));
		}
	}
}
