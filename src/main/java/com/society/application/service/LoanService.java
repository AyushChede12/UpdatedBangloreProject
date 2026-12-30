package com.society.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.society.application.model.LoanScheme;
import com.society.application.repository.LoanSchemeRepo;

@Service
public class LoanService {

	@Autowired
	private LoanSchemeRepo loanSchemeRepo;

	private static String safe(String s) {
		return s == null ? "" : s.trim();
	}

	private static BigDecimal bd(String raw) {
		if (raw == null || raw.trim().isEmpty()) {
			return BigDecimal.ZERO;
		}
		try {
			return new BigDecimal(raw.trim().replace(",", ""));
		} catch (NumberFormatException ex) {
			throw new IllegalArgumentException("Invalid numeric value: " + raw);
		}
	}

	public List<LoanScheme> getAllLoanSchemes(String search) {
		String q = safe(search).toLowerCase();
		return loanSchemeRepo.findAllByOrderByIdDesc().stream()
				.filter(l -> q.isEmpty()
						|| safe(l.getLoanName()).toLowerCase().contains(q)
						|| safe(l.getLoanType()).toLowerCase().contains(q)
						|| safe(l.getSecurityType()).toLowerCase().contains(q))
				.collect(Collectors.toList());
	}

	public LoanScheme getLoanSchemeById(int id) {
		return loanSchemeRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Loan scheme not found with ID: " + id));
	}

	private void validateAndNormalize(LoanScheme req) {
		if (safe(req.getLoanName()).isEmpty()) {
			throw new IllegalArgumentException("Loan Name is required.");
		}
		if (safe(req.getLoanType()).isEmpty()) {
			throw new IllegalArgumentException("Loan Type is required.");
		}
		if (safe(req.getEmiCollection()).isEmpty()) {
			throw new IllegalArgumentException("EMI Mode is required.");
		}
		if (safe(req.getRoiType()).isEmpty()) {
			throw new IllegalArgumentException("ROI Type is required.");
		}
		if (safe(req.getEmiType()).isEmpty()) {
			throw new IllegalArgumentException("EMI Type is required.");
		}

		BigDecimal minAge = bd(req.getMinAge());
		BigDecimal maxAge = bd(req.getMaxAge());
		if (minAge.compareTo(BigDecimal.ZERO) <= 0 || maxAge.compareTo(minAge) < 0) {
			throw new IllegalArgumentException("Max Age must be greater than or equal to Min Age (both > 0).");
		}

		BigDecimal minAmt = bd(req.getMinAmount());
		BigDecimal maxAmt = bd(req.getMaxAmount());
		if (minAmt.compareTo(BigDecimal.ZERO) <= 0 || maxAmt.compareTo(minAmt) < 0) {
			throw new IllegalArgumentException("Max Amount must be greater than or equal to Min Amount (both > 0).");
		}

		BigDecimal minTerm = bd(req.getMinTerm());
		BigDecimal maxTerm = bd(req.getMaxTerm());
		if (minTerm.compareTo(BigDecimal.ZERO) <= 0 || maxTerm.compareTo(minTerm) < 0) {
			throw new IllegalArgumentException("Max Term must be greater than or equal to Min Term (both > 0).");
		}

		BigDecimal roi = bd(req.getRoi());
		if (roi.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("ROI (% p.a.) cannot be negative.");
		}

		if (bd(req.getProcessingFee()).compareTo(BigDecimal.ZERO) < 0
				|| bd(req.getLegalAmt()).compareTo(BigDecimal.ZERO) < 0
				|| bd(req.getGst()).compareTo(BigDecimal.ZERO) < 0
				|| bd(req.getInsuranceAmt()).compareTo(BigDecimal.ZERO) < 0
				|| bd(req.getValuerFees()).compareTo(BigDecimal.ZERO) < 0
				|| bd(req.getGracePeriodDays()).compareTo(BigDecimal.ZERO) < 0
				|| bd(req.getPenalty()).compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Deduction percentages, grace period, and penalty cannot be negative.");
		}

		req.setType("Loan");
		String st = safe(req.getPlanStatus());
		req.setPlanStatus(("Inactive".equalsIgnoreCase(st) || "false".equalsIgnoreCase(st) || "0".equals(st))
				? "Inactive"
				: "Active");
		if (safe(req.getCreatedBy()).isEmpty()) {
			req.setCreatedBy("Admin");
		}
	}

	@Transactional
	public LoanScheme saveLoanScheme(LoanScheme req) {
		validateAndNormalize(req);
		req.setCreatedDate(LocalDate.now().toString());
		req.setUpdatedDate(LocalDate.now().toString());
		req.setUpdatedBy(req.getCreatedBy());
		return loanSchemeRepo.save(req);
	}

	@Transactional
	public LoanScheme updateLoanScheme(int id, LoanScheme req) {
		LoanScheme existing = getLoanSchemeById(id);
		validateAndNormalize(req);
		req.setId(id);
		req.setCreatedDate(!safe(existing.getCreatedDate()).isEmpty() ? existing.getCreatedDate() : LocalDate.now().toString());
		req.setCreatedBy(!safe(existing.getCreatedBy()).isEmpty() ? existing.getCreatedBy() : "Admin");
		req.setUpdatedDate(LocalDate.now().toString());
		req.setUpdatedBy("Admin");
		return loanSchemeRepo.save(req);
	}

	@Transactional
	public void deleteLoanScheme(int id) {
		if (!loanSchemeRepo.existsById(id)) {
			throw new IllegalArgumentException("Loan scheme not found with ID: " + id);
		}
		loanSchemeRepo.deleteById(id);
	}
}
