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
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.society.application.model.AccountTransaction;
import com.society.application.model.AddBranch;
import com.society.application.model.BankTransaction;
import com.society.application.model.ClientMaster;
import com.society.application.model.CompanyAdministration;
import com.society.application.model.ExecutiveFounder;
import com.society.application.model.ManageBank;
import com.society.application.model.SavingsAccountApplication;
import com.society.application.model.ShareTransferMaster;
import com.society.application.repository.AccountTransactionRepo;
import com.society.application.repository.AddBranchRepo;
import com.society.application.repository.BankTransactionRepo;
import com.society.application.repository.ClientMasterRepo;
import com.society.application.repository.CompanyAdministrationRepo;
import com.society.application.repository.ExecutiveFounderRepo;
import com.society.application.repository.ManageBankRepo;
import com.society.application.repository.SavingAccountRepo;
import com.society.application.repository.ShareTransferMasterRepo;

@Service
public class SharesService {

	private static final String SOURCE_MODULE_SHARE_TRANSFER = "SHARE_TRANSFER";
	private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	@Autowired
	private ShareTransferMasterRepo shareTransferMasterRepo;

	@Autowired
	private ClientMasterRepo clientMasterRepo;

	@Autowired
	private AddBranchRepo addBranchRepo;

	@Autowired
	private ManageBankRepo manageBankRepo;

	@Autowired
	private SavingAccountRepo savingAccountRepo;

	@Autowired
	private CompanyAdministrationRepo companyRepo;

	@Autowired
	private ExecutiveFounderRepo executiveFounderRepo;

	@Autowired
	private AccountTransactionRepo accountTransactionRepo;

	@Autowired
	private BankTransactionRepo bankTransactionRepo;

	private static BigDecimal bd(String raw) {
		if (raw == null || raw.trim().isEmpty()) {
			return BigDecimal.ZERO;
		}
		try {
			return new BigDecimal(raw.trim().replace(",", ""));
		} catch (NumberFormatException ex) {
			return BigDecimal.ZERO;
		}
	}

	private static String fmt2(BigDecimal val) {
		return (val == null ? BigDecimal.ZERO : val).setScale(2, RoundingMode.HALF_UP).toPlainString();
	}

	private static String fmtQty(BigDecimal val) {
		if (val == null) {
			return "0";
		}
		BigDecimal stripped = val.stripTrailingZeros();
		return stripped.scale() < 0 ? stripped.setScale(0, RoundingMode.UNNECESSARY).toPlainString() : stripped.toPlainString();
	}

	private static String safe(String s) {
		return s == null ? "" : s.trim();
	}

	private static String nowTs() {
		return LocalDateTime.now().format(TS_FMT);
	}

	private BigDecimal getDefaultFaceValue() {
		try {
			for (CompanyAdministration ca : companyRepo.findAll()) {
				BigDecimal sv = bd(ca.getShareValue());
				if (sv.compareTo(BigDecimal.ZERO) > 0) {
					return sv.setScale(2, RoundingMode.HALF_UP);
				}
			}
		} catch (Exception ignored) {
		}
		return new BigDecimal("10.00");
	}

	private long computeNextStartSerial() {
		long maxEnd = 0;
		try {
			for (ShareTransferMaster m : shareTransferMasterRepo.findAll()) {
				String s = safe(m.getShareSerialNo());
				if (s.contains("-")) {
					String[] parts = s.split("-");
					try {
						long end = Long.parseLong(parts[parts.length - 1].trim());
						if (end > maxEnd) {
							maxEnd = end;
						}
					} catch (NumberFormatException ignored) {
					}
				}
			}
		} catch (Exception ignored) {
		}
		if (maxEnd == 0) {
			long existingShares = 0;
			for (ClientMaster c : clientMasterRepo.findAll()) {
				existingShares += bd(c.getNoOfShares()).longValue();
			}
			maxEnd = existingShares;
		}
		return maxEnd + 1;
	}

	public Map<String, Object> getTransferBootstrap() {
		Map<String, Object> data = new LinkedHashMap<>();

		List<Map<String, Object>> branches = new ArrayList<>();
		List<String> seenBranches = new ArrayList<>();
		for (AddBranch b : addBranchRepo.findAll()) {
			String name = safe(b.getBranchName());
			if (!name.isEmpty() && !seenBranches.contains(name.toLowerCase(Locale.ROOT))) {
				seenBranches.add(name.toLowerCase(Locale.ROOT));
				Map<String, Object> bm = new LinkedHashMap<>();
				bm.put("branchName", name);
				bm.put("branchCode", safe(b.getBranchCode()));
				branches.add(bm);
			}
		}
		data.put("branches", branches);

		List<Map<String, Object>> customers = new ArrayList<>();
		for (ClientMaster c : clientMasterRepo.findAll()) {
			Map<String, Object> cm = new LinkedHashMap<>();
			String code = !safe(c.getCustomerId()).isEmpty() ? safe(c.getCustomerId())
					: (!safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : String.valueOf(c.getId()));
			cm.put("id", c.getId());
			cm.put("customerId", code);
			cm.put("customerNo", !safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : code);
			cm.put("customerName", safe(c.getCustomerName()));
			cm.put("branchName", safe(c.getBranchName()));
			cm.put("registrationDate", safe(c.getRegistrationDate()));
			cm.put("noOfShares", fmtQty(bd(c.getNoOfShares())));
			cm.put("shareAmount", fmt2(bd(c.getShareAmount())));
			cm.put("shareAllotedfrom", safe(c.getShareAllotedfrom()));
			cm.put("mobileNo", safe(c.getMobileNo()));
			cm.put("photo", safe(c.getPhoto()));
			cm.put("approved", c.isApproved());
			customers.add(cm);
		}
		data.put("customers", customers);

		List<Map<String, Object>> founders = new ArrayList<>();
		try {
			for (ExecutiveFounder f : executiveFounderRepo.findAll()) {
				Map<String, Object> fm = new LinkedHashMap<>();
				String fCode = !safe(f.getFounderNo()).isEmpty() ? safe(f.getFounderNo()) : "FND-" + f.getId();
				fm.put("id", f.getId());
				fm.put("founderNo", fCode);
				fm.put("fullName", safe(f.getFullName()));
				fm.put("type", safe(f.getType()));
				fm.put("branchName", safe(f.getBranchName()));
				fm.put("noOfShare", fmtQty(bd(f.getNoOfShare())));
				fm.put("shareAmount", fmt2(bd(f.getShareAmount())));
				founders.add(fm);
			}
		} catch (Exception ignored) {
		}
		data.put("founders", founders);

		List<Map<String, Object>> banks = new ArrayList<>();
		for (ManageBank b : manageBankRepo.findAll()) {
			Map<String, Object> bk = new LinkedHashMap<>();
			bk.put("id", b.getId());
			bk.put("bankId", !safe(b.getBankId()).isEmpty() ? safe(b.getBankId()) : ("BNK-" + b.getId()));
			bk.put("bankName", safe(b.getBankName()));
			bk.put("accountNo", safe(b.getAccountNo()));
			bk.put("mobileNo", safe(b.getMobileNo()));
			bk.put("address", safe(b.getAddress()));
			bk.put("openingDate", safe(b.getOpeningDate()));
			String effectiveCur = (b.getCurrentBalance() != null && !b.getCurrentBalance().trim().isEmpty())
					? b.getCurrentBalance()
					: b.getOpeningBalance();
			bk.put("openingBalance", fmt2(bd(effectiveCur)));
			bk.put("currentBalance", fmt2(bd(effectiveCur)));
			banks.add(bk);
		}
		data.put("banks", banks);

		List<Map<String, Object>> savings = new ArrayList<>();
		for (SavingsAccountApplication sa : savingAccountRepo.findAll()) {
			Map<String, Object> sm = new LinkedHashMap<>();
			sm.put("id", sa.getId());
			sm.put("accountNo", safe(sa.getAccountNo()));
			sm.put("customerName", safe(sa.getCustomerName()));
			sm.put("memberCode", safe(sa.getSearchMemberCode()));
			sm.put("branchName", safe(sa.getBranchName()));
			sm.put("balance", fmt2(bd(sa.getOpeningAmount())));
			savings.add(sm);
		}
		data.put("savingsAccounts", savings);

		BigDecimal faceVal = getDefaultFaceValue();
		Map<String, Object> companyCap = new LinkedHashMap<>();
		companyCap.put("companyName", "Bank Authorized Share Capital");
		companyCap.put("shareValue", fmt2(faceVal));
		companyCap.put("authorizedCapital", "0.00");
		companyCap.put("paidUpCapital", "0.00");
		try {
			List<CompanyAdministration> comps = companyRepo.findAll();
			if (!comps.isEmpty()) {
				CompanyAdministration ca = comps.get(0);
				if (!safe(ca.getCompanyName()).isEmpty()) {
					companyCap.put("companyName", safe(ca.getCompanyName()));
				}
				companyCap.put("authorizedCapital", fmt2(bd(ca.getAuthorizedcapital())));
				companyCap.put("paidUpCapital", fmt2(bd(ca.getPaidup())));
			}
		} catch (Exception ignored) {
		}

		long count = shareTransferMasterRepo.count() + 1;
		String ym = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
		data.put("companyCapital", companyCap);
		data.put("defaultFaceValue", fmt2(faceVal));
		data.put("today", LocalDate.now().toString());
		data.put("nextVoucherNo", String.format("SHF-%s-%04d", ym, count));
		data.put("nextCertificateNo", String.format("SH-%04d", count));
		data.put("nextStartSerial", computeNextStartSerial());
		return data;
	}

	public List<Map<String, Object>> getAllCustomersFromClientMaster() {
		@SuppressWarnings("unchecked")
		List<Map<String, Object>> customers = (List<Map<String, Object>>) getTransferBootstrap().get("customers");
		return customers;
	}

	public List<Map<String, Object>> getAllBanksFromBankMaster() {
		@SuppressWarnings("unchecked")
		List<Map<String, Object>> banks = (List<Map<String, Object>>) getTransferBootstrap().get("banks");
		return banks;
	}

	public List<ShareTransferMaster> getAllShareTransfers(String transferType, String branchName,
			String fromDate, String toDate, String search) {
		return shareTransferMasterRepo.findAllByOrderByIdDesc().stream()
				.filter(r -> transferType == null || transferType.trim().isEmpty()
						|| "ALL".equalsIgnoreCase(transferType.trim())
						|| safe(r.getTransferType()).equalsIgnoreCase(transferType.trim()))
				.filter(r -> branchName == null || branchName.trim().isEmpty()
						|| "ALL".equalsIgnoreCase(branchName.trim())
						|| safe(r.getBranchName()).equalsIgnoreCase(branchName.trim()))
				.filter(r -> fromDate == null || fromDate.trim().isEmpty()
						|| safe(r.getTransferDate()).compareTo(fromDate.trim()) >= 0)
				.filter(r -> toDate == null || toDate.trim().isEmpty()
						|| safe(r.getTransferDate()).compareTo(toDate.trim()) <= 0)
				.filter(r -> {
					if (search == null || search.trim().isEmpty()) {
						return true;
					}
					String q = search.trim().toLowerCase(Locale.ROOT);
					return safe(r.getVoucherNo()).toLowerCase(Locale.ROOT).contains(q)
							|| safe(r.getMemberNoFrom()).toLowerCase(Locale.ROOT).contains(q)
							|| safe(r.getMemberNameFrom()).toLowerCase(Locale.ROOT).contains(q)
							|| safe(r.getMemberNoTo()).toLowerCase(Locale.ROOT).contains(q)
							|| safe(r.getMemberNameTo()).toLowerCase(Locale.ROOT).contains(q)
							|| safe(r.getCertificateNoTo()).toLowerCase(Locale.ROOT).contains(q)
							|| safe(r.getShareSerialNo()).toLowerCase(Locale.ROOT).contains(q);
				})
				.sorted(Comparator.comparingLong(ShareTransferMaster::getId).reversed())
				.collect(Collectors.toList());
	}

	public ShareTransferMaster getShareTransferById(Long id) {
		return shareTransferMasterRepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Share transfer record not found with ID: " + id));
	}

	private Optional<ClientMaster> findCustomerByCodeOrName(String identifier) {
		if (identifier == null || identifier.trim().isEmpty()) {
			return Optional.empty();
		}
		String key = identifier.trim();
		return clientMasterRepo.findAll().stream()
				.filter(c -> safe(c.getCustomerId()).equalsIgnoreCase(key)
						|| safe(c.getCustomerNo()).equalsIgnoreCase(key)
						|| String.valueOf(c.getId()).equals(key))
				.findFirst();
	}

	private Optional<ExecutiveFounder> findFounder(String identifier) {
		if (identifier == null || identifier.trim().isEmpty()) {
			return Optional.empty();
		}
		String key = identifier.trim();
		return executiveFounderRepo.findAll().stream()
				.filter(f -> safe(f.getFounderNo()).equalsIgnoreCase(key)
						|| safe(f.getFullName()).equalsIgnoreCase(key)
						|| String.valueOf(f.getId()).equals(key)
						|| ("FND-" + f.getId()).equalsIgnoreCase(key))
				.findFirst();
	}

	private Optional<ManageBank> findBank(String bankOrAcc) {
		if (bankOrAcc == null || bankOrAcc.trim().isEmpty() || "Cash".equalsIgnoreCase(bankOrAcc.trim())) {
			return Optional.empty();
		}
		String key = bankOrAcc.trim();
		return manageBankRepo.findAll().stream()
				.filter(b -> safe(b.getBankName()).equalsIgnoreCase(key)
						|| safe(b.getAccountNo()).equalsIgnoreCase(key)
						|| safe(b.getBankId()).equalsIgnoreCase(key)
						|| ("BNK-" + b.getId()).equalsIgnoreCase(key)
						|| String.valueOf(b.getId()).equals(key))
				.findFirst();
	}

	private Optional<SavingsAccountApplication> findSavingsAccount(String accountNo) {
		if (accountNo == null || accountNo.trim().isEmpty()) {
			return Optional.empty();
		}
		String key = accountNo.trim();
		return savingAccountRepo.findAll().stream()
				.filter(sa -> safe(sa.getAccountNo()).equalsIgnoreCase(key))
				.findFirst();
	}

	private void adjustSavingsBalance(String accountNo, BigDecimal delta, boolean failIfInsufficient) {
		if (accountNo == null || accountNo.trim().isEmpty() || delta.compareTo(BigDecimal.ZERO) == 0) {
			return;
		}
		SavingsAccountApplication sa = findSavingsAccount(accountNo)
				.orElseThrow(() -> new IllegalArgumentException("Savings Account not found: " + accountNo));
		BigDecimal open = bd(sa.getOpeningAmount());
		BigDecimal updated = open.add(delta).setScale(2, RoundingMode.HALF_UP);
		if (failIfInsufficient && updated.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Insufficient balance in SB Account " + accountNo
					+ ". Available: Rs. " + fmt2(open));
		}
		sa.setOpeningAmount(fmt2(updated));
		savingAccountRepo.save(sa);
	}

	private void adjustBankBalance(String bankOrAcc, BigDecimal delta) {
		if (bankOrAcc == null || bankOrAcc.trim().isEmpty() || delta.compareTo(BigDecimal.ZERO) == 0) {
			return;
		}
		findBank(bankOrAcc).ifPresent(b -> {
			String rawCur = (b.getCurrentBalance() != null && !b.getCurrentBalance().trim().isEmpty())
					? b.getCurrentBalance()
					: b.getOpeningBalance();
			BigDecimal cur = bd(rawCur);
			b.setCurrentBalance(fmt2(cur.add(delta)));
			manageBankRepo.save(b);
		});
	}

	private void adjustCompanyPaidUp(BigDecimal delta) {
		if (delta.compareTo(BigDecimal.ZERO) == 0) {
			return;
		}
		try {
			List<CompanyAdministration> list = companyRepo.findAll();
			if (!list.isEmpty()) {
				CompanyAdministration ca = list.get(0);
				BigDecimal auth = bd(ca.getAuthorizedcapital());
				BigDecimal paid = bd(ca.getPaidup());
				BigDecimal nextPaid = paid.add(delta).setScale(2, RoundingMode.HALF_UP);
				if (delta.compareTo(BigDecimal.ZERO) > 0 && auth.compareTo(BigDecimal.ZERO) > 0
						&& nextPaid.compareTo(auth) > 0) {
					throw new IllegalArgumentException("Transfer exceeds Company Authorized Share Capital (Rs. "
							+ fmt2(auth) + ").");
				}
				if (nextPaid.compareTo(BigDecimal.ZERO) < 0) {
					nextPaid = BigDecimal.ZERO;
				}
				ca.setPaidup(fmt2(nextPaid));
				companyRepo.save(ca);
			}
		} catch (IllegalArgumentException ex) {
			throw ex;
		} catch (Exception ignored) {
		}
	}

	@Transactional
	public ShareTransferMaster saveShareTransfer(ShareTransferMaster req) {
		String type = safe(req.getTransferType()).toUpperCase(Locale.ROOT);
		if (!"CUSTOMER_TO_CUSTOMER".equals(type)) {
			type = "BANK_TO_CUSTOMER";
		}
		req.setTransferType(type);

		BigDecimal qty = bd(req.getNoOfShare());
		if (qty.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("No. of Shares must be greater than zero.");
		}
		BigDecimal faceVal = bd(req.getFaceValue());
		if (faceVal.compareTo(BigDecimal.ZERO) <= 0) {
			faceVal = getDefaultFaceValue();
		}
		BigDecimal transferAmt = qty.multiply(faceVal).setScale(2, RoundingMode.HALF_UP);

		ClientMaster toClient = findCustomerByCodeOrName(req.getMemberNoTo())
				.orElseThrow(() -> new IllegalArgumentException("Destination Customer is required and must be a valid Customer."));

		String toCode = !safe(toClient.getCustomerId()).isEmpty() ? safe(toClient.getCustomerId())
				: (!safe(toClient.getCustomerNo()).isEmpty() ? safe(toClient.getCustomerNo()) : String.valueOf(toClient.getId()));
		req.setMemberNoTo(toCode);
		req.setMemberNameTo(safe(toClient.getCustomerName()));
		if (safe(req.getMembershipDate()).isEmpty()) {
			req.setMembershipDate(safe(toClient.getRegistrationDate()));
		}
		if (safe(req.getBranchName()).isEmpty()) {
			req.setBranchName(safe(toClient.getBranchName()));
		}
		if (safe(req.getTransferDate()).isEmpty()) {
			req.setTransferDate(LocalDate.now().toString());
		}
		if (safe(req.getPaymode()).isEmpty()) {
			req.setPaymode("Cash");
		}

		long count = shareTransferMasterRepo.count() + 1;
		if (safe(req.getVoucherNo()).isEmpty()) {
			String ym = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
			req.setVoucherNo(String.format("SHF-%s-%04d", ym, count));
		}
		if (safe(req.getCertificateNoTo()).isEmpty()) {
			req.setCertificateNoTo(String.format("SH-%04d", count));
		}
		if (safe(req.getShareSerialNo()).isEmpty()) {
			long start = computeNextStartSerial();
			long end = start + Math.max(1L, qty.longValue()) - 1L;
			req.setShareSerialNo(start + " - " + end);
		}

		BigDecimal toPrevShares = bd(toClient.getNoOfShares());
		BigDecimal toPrevAmt = bd(toClient.getShareAmount());
		BigDecimal toNewShares = toPrevShares.add(qty);
		BigDecimal toNewAmt = toPrevAmt.add(transferAmt);

		req.setPreviousNoOfShare(fmtQty(toPrevShares));
		req.setPreviousBalance(fmt2(toPrevAmt));
		req.setTotalShare(fmtQty(toNewShares));
		req.setTotalAmount(fmt2(toNewAmt));
		req.setFaceValue(fmt2(faceVal));
		req.setNoOfShare(fmtQty(qty));
		req.setShareAmount(fmt2(transferAmt));
		req.setTransferAmount(fmt2(transferAmt));

		if ("CUSTOMER_TO_CUSTOMER".equals(type)) {
			req.setSourceType("CUSTOMER");
			ClientMaster fromClient = findCustomerByCodeOrName(req.getMemberNoFrom())
					.orElseThrow(() -> new IllegalArgumentException("Source Customer is required for Customer-to-Customer share transfer."));
			if (fromClient.getId().equals(toClient.getId())) {
				throw new IllegalArgumentException("Source Customer and Destination Customer cannot be the same.");
			}
			BigDecimal fromPrevShares = bd(fromClient.getNoOfShares());
			BigDecimal fromPrevAmt = bd(fromClient.getShareAmount());
			if (fromPrevShares.compareTo(qty) < 0) {
				throw new IllegalArgumentException("Insufficient shares held by Source Customer ("
						+ safe(fromClient.getCustomerName()) + "). Available: " + fmtQty(fromPrevShares));
			}
			BigDecimal fromRemShares = fromPrevShares.subtract(qty);
			BigDecimal fromRemAmt = fromPrevAmt.subtract(transferAmt);
			if (fromRemAmt.compareTo(BigDecimal.ZERO) < 0) {
				fromRemAmt = BigDecimal.ZERO;
			}
			fromClient.setNoOfShares(fmtQty(fromRemShares));
			fromClient.setShareAmount(fmt2(fromRemAmt));
			clientMasterRepo.save(fromClient);

			String fromCode = !safe(fromClient.getCustomerId()).isEmpty() ? safe(fromClient.getCustomerId())
					: (!safe(fromClient.getCustomerNo()).isEmpty() ? safe(fromClient.getCustomerNo()) : String.valueOf(fromClient.getId()));
			req.setMemberNoFrom(fromCode);
			req.setMemberNameFrom(safe(fromClient.getCustomerName()));
			req.setReamingNoOfShare(fmtQty(fromRemShares));
			req.setReamingShareAmount(fmt2(fromRemAmt));
		} else {
			// BANK_TO_CUSTOMER: ManageBank (BankMaster), ExecutiveFounder pool, OR Bank Authorized Capital
			String srcType = safe(req.getSourceType()).toUpperCase(Locale.ROOT);
			Optional<ExecutiveFounder> founderOpt = "FOUNDER".equals(srcType) ? findFounder(req.getMemberNoFrom()) : Optional.empty();
			Optional<ManageBank> bankSrcOpt = ("BANK".equals(srcType) || (!"BANK_CAPITAL".equals(srcType) && !"FOUNDER".equals(srcType)))
					? findBank(!safe(req.getMemberNoFrom()).isEmpty() ? req.getMemberNoFrom() : req.getBankOrCash())
					: Optional.empty();

			if (founderOpt.isPresent()) {
				ExecutiveFounder founder = founderOpt.get();
				BigDecimal fShares = bd(founder.getNoOfShare());
				BigDecimal fAmt = bd(founder.getShareAmount());
				if (fShares.compareTo(qty) < 0) {
					throw new IllegalArgumentException("Insufficient shares with Promoter/Founder ("
							+ safe(founder.getFullName()) + "). Available: " + fmtQty(fShares));
				}
				BigDecimal remFShares = fShares.subtract(qty);
				BigDecimal remFAmt = fAmt.subtract(transferAmt).max(BigDecimal.ZERO);
				founder.setNoOfShare(fmtQty(remFShares));
				founder.setShareAmount(fmt2(remFAmt));
				executiveFounderRepo.save(founder);

				req.setSourceType("FOUNDER");
				req.setMemberNoFrom(!safe(founder.getFounderNo()).isEmpty() ? safe(founder.getFounderNo()) : "FND-" + founder.getId());
				req.setMemberNameFrom(safe(founder.getFullName()));
				req.setReamingNoOfShare(fmtQty(remFShares));
				req.setReamingShareAmount(fmt2(remFAmt));
			} else if (bankSrcOpt.isPresent()) {
				ManageBank bank = bankSrcOpt.get();
				String rawBankBal = (bank.getCurrentBalance() != null && !bank.getCurrentBalance().trim().isEmpty())
						? bank.getCurrentBalance()
						: bank.getOpeningBalance();
				BigDecimal bankOpenBal = bd(rawBankBal);
				adjustCompanyPaidUp(transferAmt);

				req.setSourceType("BANK");
				req.setMemberNoFrom(!safe(bank.getBankId()).isEmpty() ? safe(bank.getBankId()) : ("BNK-" + bank.getId()));
				req.setMemberNameFrom(safe(bank.getBankName()));
				if (safe(req.getBankOrCash()).isEmpty() || "Cash".equalsIgnoreCase(safe(req.getBankOrCash()))) {
					req.setBankOrCash(safe(bank.getBankName()));
				}
				req.setBankAccountNo(safe(bank.getAccountNo()));
				BigDecimal updatedBankBal = "SBAccount".equalsIgnoreCase(safe(req.getPaymode()))
						? bankOpenBal
						: bankOpenBal.add(transferAmt).setScale(2, RoundingMode.HALF_UP);
				req.setReamingNoOfShare(safe(bank.getAccountNo()));
				req.setReamingShareAmount(fmt2(updatedBankBal));
			} else {
				req.setSourceType("BANK_CAPITAL");
				adjustCompanyPaidUp(transferAmt);
				req.setMemberNoFrom("BANK-CAPITAL");
				if (safe(req.getMemberNameFrom()).isEmpty()) {
					req.setMemberNameFrom("Bank Authorized Share Capital");
				}
				req.setReamingNoOfShare("N/A");
				req.setReamingShareAmount("0.00");
			}
		}

		// Update Destination Customer Share Balance
		toClient.setNoOfShares(fmtQty(toNewShares));
		toClient.setShareAmount(fmt2(toNewAmt));
		if (safe(toClient.getShareAllotedfrom()).isEmpty()) {
			toClient.setShareAllotedfrom(req.getMemberNameFrom());
		}
		clientMasterRepo.save(toClient);

		// Payment / Bank / SB Account Settlement
		String mode = safe(req.getPaymode());
		if ("SBAccount".equalsIgnoreCase(mode) && !safe(req.getSbAccountNo()).isEmpty()) {
			adjustSavingsBalance(req.getSbAccountNo(), transferAmt.negate(), true);
		} else if ("BANK_TO_CUSTOMER".equals(type)) {
			String bankTarget = !safe(req.getBankOrCash()).isEmpty() && !"Cash".equalsIgnoreCase(safe(req.getBankOrCash()))
					? req.getBankOrCash()
					: ("BANK".equalsIgnoreCase(req.getSourceType()) ? req.getMemberNoFrom() : "");
			if (!safe(bankTarget).isEmpty()) {
				findBank(bankTarget).ifPresent(bk -> req.setBankAccountNo(safe(bk.getAccountNo())));
				adjustBankBalance(bankTarget, transferAmt);
			}
		} else if (!safe(req.getBankOrCash()).isEmpty() && !"Cash".equalsIgnoreCase(safe(req.getBankOrCash()))) {
			findBank(req.getBankOrCash()).ifPresent(bk -> req.setBankAccountNo(safe(bk.getAccountNo())));
		}

		req.setShareTransfer(type);
		req.setStatus("COMPLETED");
		req.setFlag("1");
		if (safe(req.getCreatedBy()).isEmpty()) {
			req.setCreatedBy("Admin");
		}
		if (safe(req.getCreatedDt()).isEmpty()) {
			req.setCreatedDt(nowTs());
		}
		req.setUpdatedDt(nowTs());

		ShareTransferMaster saved = shareTransferMasterRepo.save(req);
		syncShareTransferToCommonLedgers(saved, transferAmt.doubleValue());
		return saved;
	}

	@Transactional
	public ShareTransferMaster updateShareTransfer(Long id, ShareTransferMaster req) {
		ShareTransferMaster existing = getShareTransferById(id);
		reverseShareTransferEffects(existing);

		req.setId(id);
		if (safe(req.getVoucherNo()).isEmpty()) {
			req.setVoucherNo(existing.getVoucherNo());
		}
		if (safe(req.getCertificateNoTo()).isEmpty()) {
			req.setCertificateNoTo(existing.getCertificateNoTo());
		}
		req.setCreatedDt(existing.getCreatedDt());
		return saveShareTransfer(req);
	}

	@Transactional
	public void deleteShareTransfer(Long id) {
		ShareTransferMaster existing = getShareTransferById(id);
		reverseShareTransferEffects(existing);
		shareTransferMasterRepo.deleteById(id);
	}

	private void reverseShareTransferEffects(ShareTransferMaster existing) {
		BigDecimal qty = bd(existing.getNoOfShare());
		BigDecimal amt = bd(existing.getTransferAmount());

		// Reverse Destination Customer
		findCustomerByCodeOrName(existing.getMemberNoTo()).ifPresent(toClient -> {
			BigDecimal newShares = bd(toClient.getNoOfShares()).subtract(qty).max(BigDecimal.ZERO);
			BigDecimal newAmt = bd(toClient.getShareAmount()).subtract(amt).max(BigDecimal.ZERO);
			toClient.setNoOfShares(fmtQty(newShares));
			toClient.setShareAmount(fmt2(newAmt));
			clientMasterRepo.save(toClient);
		});

		// Reverse Source
		if ("CUSTOMER_TO_CUSTOMER".equalsIgnoreCase(existing.getTransferType())) {
			findCustomerByCodeOrName(existing.getMemberNoFrom()).ifPresent(fromClient -> {
				BigDecimal restoredShares = bd(fromClient.getNoOfShares()).add(qty);
				BigDecimal restoredAmt = bd(fromClient.getShareAmount()).add(amt);
				fromClient.setNoOfShares(fmtQty(restoredShares));
				fromClient.setShareAmount(fmt2(restoredAmt));
				clientMasterRepo.save(fromClient);
			});
		} else if ("FOUNDER".equalsIgnoreCase(existing.getSourceType())) {
			findFounder(existing.getMemberNoFrom()).ifPresent(founder -> {
				BigDecimal restoredShares = bd(founder.getNoOfShare()).add(qty);
				BigDecimal restoredAmt = bd(founder.getShareAmount()).add(amt);
				founder.setNoOfShare(fmtQty(restoredShares));
				founder.setShareAmount(fmt2(restoredAmt));
				executiveFounderRepo.save(founder);
			});
		} else {
			adjustCompanyPaidUp(amt.negate());
		}

		// Reverse SB / Bank
		if ("SBAccount".equalsIgnoreCase(safe(existing.getPaymode())) && !safe(existing.getSbAccountNo()).isEmpty()) {
			adjustSavingsBalance(existing.getSbAccountNo(), amt, false);
		} else if ("BANK_TO_CUSTOMER".equalsIgnoreCase(existing.getTransferType())) {
			String bankTarget = !safe(existing.getBankOrCash()).isEmpty()
					&& !"Cash".equalsIgnoreCase(safe(existing.getBankOrCash()))
							? existing.getBankOrCash()
							: ("BANK".equalsIgnoreCase(existing.getSourceType()) ? existing.getMemberNoFrom() : "");
			if (!safe(bankTarget).isEmpty()) {
				adjustBankBalance(bankTarget, amt.negate());
			}
		}

		// Delete synced ledger & bank transactions
		accountTransactionRepo.deleteBySourceModuleAndSourceId(SOURCE_MODULE_SHARE_TRANSFER, existing.getId());
		bankTransactionRepo.deleteBySourceModuleAndSourceId(SOURCE_MODULE_SHARE_TRANSFER, existing.getId());
	}

	private void syncShareTransferToCommonLedgers(ShareTransferMaster s, double amt) {
		Long sid = Long.valueOf(s.getId());
		String mode = safe(s.getPaymode()).isEmpty() ? "CASH" : safe(s.getPaymode()).toUpperCase(Locale.ROOT);
		boolean isC2C = "CUSTOMER_TO_CUSTOMER".equalsIgnoreCase(s.getTransferType());

		String narration = (isC2C ? "Share Transfer C2C: " : "Share Issue Bank->Customer: ")
				+ safe(s.getNoOfShare()) + " shares [" + safe(s.getShareSerialNo()) + "] "
				+ safe(s.getMemberNameFrom()) + " -> " + safe(s.getMemberNameTo())
				+ (!safe(s.getRemarks()).isEmpty() ? " | " + safe(s.getRemarks()) : "");

		// Leg 1: Debit Source / Payment Side
		AccountTransaction drRow = new AccountTransaction();
		drRow.setVoucherNo(safe(s.getVoucherNo()));
		drRow.setTxnDate(safe(s.getTransferDate()));
		drRow.setSourceModule(SOURCE_MODULE_SHARE_TRANSFER);
		drRow.setSourceId(sid);
		drRow.setBranchName(safe(s.getBranchName()));
		drRow.setGlHeadName(isC2C ? "Member Share Capital A/C"
				: ("SBAccount".equalsIgnoreCase(mode) ? "Savings Deposit A/C"
						: (!safe(s.getBankOrCash()).isEmpty() ? safe(s.getBankOrCash()) : "Cash in Hand")));
		drRow.setContraGlHeadName("Share Capital A/C");
		drRow.setAccountNo(isC2C ? safe(s.getMemberNoFrom()) : safe(s.getSbAccountNo()));
		drRow.setAccountHolder(safe(s.getMemberNameFrom()));
		drRow.setTransactionType("DEBIT");
		drRow.setDebitAmount(amt);
		drRow.setCreditAmount(0.0);
		drRow.setPenaltyAmount(0.0);
		drRow.setNetAmount(amt);
		drRow.setOpeningBalance(bd(s.getReamingShareAmount()).doubleValue());
		drRow.setClosingBalance(bd(s.getReamingShareAmount()).doubleValue());
		drRow.setPaymentMode(mode);
		drRow.setStatus("POSTED");
		drRow.setNarration(narration);
		drRow.setCreatedBy(safe(s.getCreatedBy()));
		drRow.setCreatedAt(nowTs());
		drRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(drRow);

		// Leg 2: Credit Destination Customer Share Capital
		AccountTransaction crRow = new AccountTransaction();
		crRow.setVoucherNo(safe(s.getVoucherNo()));
		crRow.setTxnDate(safe(s.getTransferDate()));
		crRow.setSourceModule(SOURCE_MODULE_SHARE_TRANSFER);
		crRow.setSourceId(sid);
		crRow.setBranchName(safe(s.getBranchName()));
		crRow.setGlHeadName("Share Capital A/C");
		crRow.setContraGlHeadName(drRow.getGlHeadName());
		crRow.setAccountNo(safe(s.getMemberNoTo()));
		crRow.setAccountHolder(safe(s.getMemberNameTo()));
		crRow.setTransactionType("CREDIT");
		crRow.setDebitAmount(0.0);
		crRow.setCreditAmount(amt);
		crRow.setPenaltyAmount(0.0);
		crRow.setNetAmount(amt);
		crRow.setOpeningBalance(bd(s.getPreviousBalance()).doubleValue());
		crRow.setClosingBalance(bd(s.getTotalAmount()).doubleValue());
		crRow.setPaymentMode(mode);
		crRow.setStatus("POSTED");
		crRow.setNarration(narration);
		crRow.setCreatedBy(safe(s.getCreatedBy()));
		crRow.setCreatedAt(nowTs());
		crRow.setUpdatedAt(nowTs());
		accountTransactionRepo.save(crRow);

		// Record BankTransaction if routed through Bank or Savings Account or non-Cash bank instrument
		boolean usesBankOrSb = "SBAccount".equalsIgnoreCase(mode)
				|| (!safe(s.getBankOrCash()).isEmpty() && !"Cash".equalsIgnoreCase(safe(s.getBankOrCash())))
				|| "CHEQUE".equalsIgnoreCase(mode) || "NEFT".equalsIgnoreCase(mode)
				|| "RTGS".equalsIgnoreCase(mode) || "ONLINE".equalsIgnoreCase(mode) || "UPI".equalsIgnoreCase(mode);
		if (usesBankOrSb) {
			BankTransaction bt = new BankTransaction();
			bt.setVoucherNo(safe(s.getVoucherNo()));
			bt.setTxnDate(safe(s.getTransferDate()));
			bt.setSourceModule(SOURCE_MODULE_SHARE_TRANSFER);
			bt.setSourceId(sid);
			bt.setBranchName(safe(s.getBranchName()));
			bt.setBankName(!safe(s.getBankOrCash()).isEmpty() ? safe(s.getBankOrCash()) : "Share Capital Bank A/C");
			bt.setBankAccountNo(safe(s.getBankAccountNo()));
			bt.setCustomerAccountNo(!safe(s.getSbAccountNo()).isEmpty() ? safe(s.getSbAccountNo()) : safe(s.getMemberNoTo()));
			bt.setCustomerName(safe(s.getMemberNameTo()));
			bt.setGlHeadName("Share Capital A/C");
			bt.setTransactionType("SBAccount".equalsIgnoreCase(mode) ? "DEBIT" : "CREDIT");
			bt.setDebitAmount("SBAccount".equalsIgnoreCase(mode) ? amt : 0.0);
			bt.setCreditAmount("SBAccount".equalsIgnoreCase(mode) ? 0.0 : amt);
			bt.setUnclearedAmount(0.0);
			bt.setOpeningBalance(bd(s.getPreviousBalance()).doubleValue());
			bt.setClosingBalance(bd(s.getTotalAmount()).doubleValue());
			bt.setInstrumentType(mode);
			bt.setInstrumentNo(safe(s.getCertificateNoTo()));
			bt.setInstrumentDate(safe(s.getTransferDate()));
			bt.setStatus("CLEARED");
			bt.setRemarks(narration);
			bt.setCreatedBy(safe(s.getCreatedBy()));
			bt.setCreatedAt(nowTs());
			bt.setUpdatedAt(nowTs());
			bankTransactionRepo.save(bt);
		}
	}

	// ==================== UNALLOTTED SHARES / EXTRA ALLOTMENT ====================

	public Map<String, Object> getUnallotedShareData(String branchName, String search, Boolean onlyZero) {
		BigDecimal faceVal = getDefaultFaceValue();
		List<ClientMaster> allClients = clientMasterRepo.findAll();

		BigDecimal totalAllottedShares = BigDecimal.ZERO;
		BigDecimal totalPaidUpAmt = BigDecimal.ZERO;
		int zeroCount = 0;
		int allottedCount = 0;

		List<Map<String, Object>> filteredCustomers = new ArrayList<>();
		String brFilter = safe(branchName);
		String q = safe(search).toLowerCase(Locale.ROOT);

		for (ClientMaster c : allClients) {
			BigDecimal shares = bd(c.getNoOfShares());
			BigDecimal amt = bd(c.getShareAmount());
			if (shares.compareTo(BigDecimal.ZERO) > 0) {
				allottedCount++;
				totalAllottedShares = totalAllottedShares.add(shares);
				totalPaidUpAmt = totalPaidUpAmt.add(amt.compareTo(BigDecimal.ZERO) > 0 ? amt : shares.multiply(faceVal));
			} else {
				zeroCount++;
			}

			if (!brFilter.isEmpty() && !"ALL".equalsIgnoreCase(brFilter)
					&& !safe(c.getBranchName()).equalsIgnoreCase(brFilter)) {
				continue;
			}
			if (Boolean.TRUE.equals(onlyZero) && shares.compareTo(BigDecimal.ZERO) > 0) {
				continue;
			}
			String code = !safe(c.getCustomerId()).isEmpty() ? safe(c.getCustomerId())
					: (!safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : String.valueOf(c.getId()));
			String custNo = !safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : code;
			if (!q.isEmpty()
					&& !code.toLowerCase(Locale.ROOT).contains(q)
					&& !custNo.toLowerCase(Locale.ROOT).contains(q)
					&& !safe(c.getCustomerName()).toLowerCase(Locale.ROOT).contains(q)
					&& !safe(c.getMobileNo()).toLowerCase(Locale.ROOT).contains(q)) {
				continue;
			}

			Map<String, Object> cm = new LinkedHashMap<>();
			cm.put("id", c.getId());
			cm.put("customerId", code);
			cm.put("customerNo", custNo);
			cm.put("customerName", safe(c.getCustomerName()));
			cm.put("branchName", safe(c.getBranchName()));
			cm.put("registrationDate", safe(c.getRegistrationDate()));
			cm.put("noOfShares", fmtQty(shares));
			cm.put("shareAmount", fmt2(amt));
			cm.put("shareAllotedfrom", safe(c.getShareAllotedfrom()));
			cm.put("mobileNo", safe(c.getMobileNo()));
			cm.put("photo", safe(c.getPhoto()));
			cm.put("latestSerialRange", findLatestSerialForCustomer(code, custNo));
			filteredCustomers.add(cm);
		}

		BigDecimal authCap = BigDecimal.ZERO;
		try {
			List<CompanyAdministration> comps = companyRepo.findAll();
			if (!comps.isEmpty()) {
				authCap = bd(comps.get(0).getAuthorizedcapital());
			}
		} catch (Exception ignored) {
		}
		BigDecimal authShares = faceVal.compareTo(BigDecimal.ZERO) > 0
				? authCap.divide(faceVal, 0, RoundingMode.DOWN)
				: BigDecimal.ZERO;
		BigDecimal unallottedCap = authCap.compareTo(BigDecimal.ZERO) > 0
				? authCap.subtract(totalPaidUpAmt).max(BigDecimal.ZERO)
				: BigDecimal.ZERO;
		BigDecimal unallottedShares = authShares.compareTo(BigDecimal.ZERO) > 0
				? authShares.subtract(totalAllottedShares).max(BigDecimal.ZERO)
				: BigDecimal.ZERO;

		Map<String, Object> summary = new LinkedHashMap<>();
		summary.put("defaultFaceValue", fmt2(faceVal));
		summary.put("authorizedCapital", fmt2(authCap));
		summary.put("authorizedShares", fmtQty(authShares));
		summary.put("totalAllottedShares", fmtQty(totalAllottedShares));
		summary.put("totalPaidUpAmount", fmt2(totalPaidUpAmt));
		summary.put("unallottedCapital", fmt2(unallottedCap));
		summary.put("unallottedShares", fmtQty(unallottedShares));
		summary.put("totalCustomers", allClients.size());
		summary.put("zeroShareCustomers", zeroCount);
		summary.put("allottedCustomers", allottedCount);
		summary.put("nextStartSerial", computeNextStartSerial());

		List<ShareTransferMaster> history = getAllShareTransfers("BANK_TO_CUSTOMER", branchName, null, null, search);

		Map<String, Object> result = new LinkedHashMap<>();
		result.put("summary", summary);
		result.put("customers", filteredCustomers);
		result.put("allotmentHistory", history);
		return result;
	}

	private String findLatestSerialForCustomer(String customerId, String customerNo) {
		for (ShareTransferMaster m : shareTransferMasterRepo.findAllByOrderByIdDesc()) {
			String to = safe(m.getMemberNoTo());
			if ((to.equalsIgnoreCase(customerId) || to.equalsIgnoreCase(customerNo)) && !safe(m.getShareSerialNo()).isEmpty()) {
				return safe(m.getShareSerialNo());
			}
		}
		return "";
	}

	// ==================== SHARE CERTIFICATE REGISTER ====================

	public Map<String, Object> getShareCertificates(String branchName, String customerId,
			String certificateNo, String fromDate, String toDate, String search) {
		BigDecimal defaultFace = getDefaultFaceValue();
		String companyName = "EQFI NIDHI LIMITED";
		String companyAddress = "";
		String companyCin = "";
		try {
			List<CompanyAdministration> comps = companyRepo.findAll();
			if (!comps.isEmpty()) {
				CompanyAdministration ca = comps.get(0);
				if (!safe(ca.getCompanyName()).isEmpty()) companyName = safe(ca.getCompanyName());
				companyAddress = safe(ca.getAddress());
				companyCin = safe(ca.getCin());
			}
		} catch (Exception ignored) {
		}

		Map<String, ClientMaster> clientIndex = new LinkedHashMap<>();
		for (ClientMaster c : clientMasterRepo.findAll()) {
			if (!safe(c.getCustomerId()).isEmpty()) clientIndex.put(safe(c.getCustomerId()).toLowerCase(Locale.ROOT), c);
			if (!safe(c.getCustomerNo()).isEmpty()) clientIndex.put(safe(c.getCustomerNo()).toLowerCase(Locale.ROOT), c);
		}

		List<Map<String, Object>> certificates = new ArrayList<>();
		List<ShareTransferMaster> transfers = shareTransferMasterRepo.findAllByOrderByIdDesc();
		List<String> coveredCustomerKeys = new ArrayList<>();

		for (ShareTransferMaster m : transfers) {
			String toKey = safe(m.getMemberNoTo()).toLowerCase(Locale.ROOT);
			if (!toKey.isEmpty()) coveredCustomerKeys.add(toKey);
			ClientMaster cm = clientIndex.get(toKey);

			Map<String, Object> row = new LinkedHashMap<>();
			row.put("recordType", "TRANSFER_CERTIFICATE");
			row.put("id", m.getId());
			row.put("voucherNo", safe(m.getVoucherNo()));
			row.put("certificateNo", !safe(m.getCertificateNoTo()).isEmpty() ? safe(m.getCertificateNoTo()) : ("SH-" + String.format("%04d", m.getId())));
			row.put("transferType", safe(m.getTransferType()));
			row.put("customerId", safe(m.getMemberNoTo()));
			row.put("customerName", safe(m.getMemberNameTo()));
			row.put("fromSource", safe(m.getMemberNameFrom()));
			row.put("branchName", safe(m.getBranchName()));
			row.put("issueDate", safe(m.getTransferDate()));
			row.put("faceValue", !safe(m.getFaceValue()).isEmpty() ? safe(m.getFaceValue()) : fmt2(defaultFace));
			row.put("noOfShares", fmtQty(bd(m.getNoOfShare())));
			row.put("shareAmount", fmt2(bd(m.getTransferAmount())));
			row.put("totalCustomerShares", !safe(m.getTotalShare()).isEmpty() ? safe(m.getTotalShare()) : fmtQty(bd(m.getNoOfShare())));
			row.put("dnoRange", safe(m.getShareSerialNo()));
			row.put("paymode", safe(m.getPaymode()));
			row.put("photo", cm != null ? safe(cm.getPhoto()) : "");
			certificates.add(row);
		}

		// Include ClientMaster members holding shares who don't yet have a ShareTransferMaster certificate row
		for (ClientMaster c : clientMasterRepo.findAll()) {
			BigDecimal shares = bd(c.getNoOfShares());
			if (shares.compareTo(BigDecimal.ZERO) <= 0) {
				continue;
			}
			String code = !safe(c.getCustomerId()).isEmpty() ? safe(c.getCustomerId())
					: (!safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : String.valueOf(c.getId()));
			String custNo = !safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : code;
			if (coveredCustomerKeys.contains(code.toLowerCase(Locale.ROOT))
					|| coveredCustomerKeys.contains(custNo.toLowerCase(Locale.ROOT))) {
				continue;
			}
			BigDecimal amt = bd(c.getShareAmount());
			if (amt.compareTo(BigDecimal.ZERO) <= 0) {
				amt = shares.multiply(defaultFace).setScale(2, RoundingMode.HALF_UP);
			}

			Map<String, Object> row = new LinkedHashMap<>();
			row.put("recordType", "MEMBER_HOLDING");
			row.put("id", c.getId());
			row.put("voucherNo", "OPENING-" + code);
			row.put("certificateNo", "SH-M-" + String.format("%04d", c.getId()));
			row.put("transferType", "MEMBER_OPENING");
			row.put("customerId", code);
			row.put("customerName", safe(c.getCustomerName()));
			row.put("fromSource", !safe(c.getShareAllotedfrom()).isEmpty() ? safe(c.getShareAllotedfrom()) : "Initial Allotment");
			row.put("branchName", safe(c.getBranchName()));
			row.put("issueDate", safe(c.getRegistrationDate()));
			row.put("faceValue", fmt2(defaultFace));
			row.put("noOfShares", fmtQty(shares));
			row.put("shareAmount", fmt2(amt));
			row.put("totalCustomerShares", fmtQty(shares));
			row.put("dnoRange", "Pending DNO");
			row.put("paymode", !safe(c.getPaymentMode()).isEmpty() ? safe(c.getPaymentMode()) : "Cash");
			row.put("photo", safe(c.getPhoto()));
			certificates.add(row);
		}

		// Filter
		String br = safe(branchName);
		String cid = safe(customerId).toLowerCase(Locale.ROOT);
		String cno = safe(certificateNo).toLowerCase(Locale.ROOT);
		String fDt = safe(fromDate);
		String tDt = safe(toDate);
		String q = safe(search).toLowerCase(Locale.ROOT);

		List<Map<String, Object>> filtered = certificates.stream()
				.filter(r -> br.isEmpty() || "ALL".equalsIgnoreCase(br) || safe((String) r.get("branchName")).equalsIgnoreCase(br))
				.filter(r -> cid.isEmpty() || "ALL".equalsIgnoreCase(cid) || safe((String) r.get("customerId")).equalsIgnoreCase(cid))
				.filter(r -> cno.isEmpty() || safe((String) r.get("certificateNo")).toLowerCase(Locale.ROOT).contains(cno))
				.filter(r -> fDt.isEmpty() || safe((String) r.get("issueDate")).compareTo(fDt) >= 0)
				.filter(r -> tDt.isEmpty() || safe((String) r.get("issueDate")).compareTo(tDt) <= 0)
				.filter(r -> q.isEmpty()
						|| safe((String) r.get("certificateNo")).toLowerCase(Locale.ROOT).contains(q)
						|| safe((String) r.get("voucherNo")).toLowerCase(Locale.ROOT).contains(q)
						|| safe((String) r.get("customerId")).toLowerCase(Locale.ROOT).contains(q)
						|| safe((String) r.get("customerName")).toLowerCase(Locale.ROOT).contains(q)
						|| safe((String) r.get("dnoRange")).toLowerCase(Locale.ROOT).contains(q))
				.collect(Collectors.toList());

		BigDecimal totalCertShares = BigDecimal.ZERO;
		BigDecimal totalCertAmt = BigDecimal.ZERO;
		for (Map<String, Object> r : filtered) {
			totalCertShares = totalCertShares.add(bd((String) r.get("noOfShares")));
			totalCertAmt = totalCertAmt.add(bd((String) r.get("shareAmount")));
		}

		Map<String, Object> companyInfo = new LinkedHashMap<>();
		companyInfo.put("companyName", companyName);
		companyInfo.put("companyAddress", companyAddress);
		companyInfo.put("companyCin", companyCin);
		companyInfo.put("faceValue", fmt2(defaultFace));

		Map<String, Object> resp = new LinkedHashMap<>();
		resp.put("company", companyInfo);
		resp.put("certificates", filtered);
		resp.put("totalCertificates", filtered.size());
		resp.put("totalShares", fmtQty(totalCertShares));
		resp.put("totalAmount", fmt2(totalCertAmt));
		return resp;
	}

	// ==================== GENERATE DNO (DISTINCTIVE NUMBER REGISTER) ====================

	public Map<String, Object> getDnoReport(String branchName, String fromDate, String toDate,
			String memberName, String memberNo, String clientNo) {
		BigDecimal defaultFace = getDefaultFaceValue();
		List<Map<String, Object>> rows = new ArrayList<>();
		List<String> coveredKeys = new ArrayList<>();
		long totalAssignedShares = 0;

		for (ShareTransferMaster m : shareTransferMasterRepo.findAllByOrderByIdDesc()) {
			String toKey = safe(m.getMemberNoTo()).toLowerCase(Locale.ROOT);
			if (!toKey.isEmpty()) coveredKeys.add(toKey);
			long qty = bd(m.getNoOfShare()).longValue();
			String serial = safe(m.getShareSerialNo());
			String dnoFrom = "";
			String dnoTo = "";
			if (serial.contains("-")) {
				String[] parts = serial.split("-");
				dnoFrom = parts[0].trim();
				dnoTo = parts[parts.length - 1].trim();
				totalAssignedShares += qty;
			}

			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceType", "TRANSFER_DNO");
			row.put("id", m.getId());
			row.put("memberName", safe(m.getMemberNameTo()));
			row.put("branchName", safe(m.getBranchName()));
			row.put("doj", !safe(m.getMembershipDate()).isEmpty() ? safe(m.getMembershipDate()) : safe(m.getTransferDate()));
			row.put("transferDate", safe(m.getTransferDate()));
			row.put("noOfShare", fmtQty(bd(m.getNoOfShare())));
			row.put("faceValue", !safe(m.getFaceValue()).isEmpty() ? safe(m.getFaceValue()) : fmt2(defaultFace));
			row.put("shareBalance", fmt2(bd(m.getTransferAmount())));
			row.put("paymode", !safe(m.getPaymode()).isEmpty() ? safe(m.getPaymode()) : "Cash");
			row.put("memberNo", safe(m.getMemberNoTo()));
			row.put("clientNo", safe(m.getMemberNoTo()));
			row.put("certificateNo", safe(m.getCertificateNoTo()));
			row.put("dnoFrom", dnoFrom);
			row.put("dnoTo", dnoTo);
			row.put("dnoRange", !serial.isEmpty() ? serial : "UNASSIGNED");
			row.put("hasDno", !serial.isEmpty());
			rows.add(row);
		}

		int missingDnoCount = 0;
		for (ClientMaster c : clientMasterRepo.findAll()) {
			BigDecimal shares = bd(c.getNoOfShares());
			if (shares.compareTo(BigDecimal.ZERO) <= 0) {
				continue;
			}
			String code = !safe(c.getCustomerId()).isEmpty() ? safe(c.getCustomerId())
					: (!safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : String.valueOf(c.getId()));
			String custNo = !safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : code;
			if (coveredKeys.contains(code.toLowerCase(Locale.ROOT))
					|| coveredKeys.contains(custNo.toLowerCase(Locale.ROOT))) {
				continue;
			}
			missingDnoCount++;
			BigDecimal amt = bd(c.getShareAmount());
			if (amt.compareTo(BigDecimal.ZERO) <= 0) {
				amt = shares.multiply(defaultFace).setScale(2, RoundingMode.HALF_UP);
			}

			Map<String, Object> row = new LinkedHashMap<>();
			row.put("sourceType", "CLIENT_PENDING_DNO");
			row.put("id", c.getId());
			row.put("memberName", safe(c.getCustomerName()));
			row.put("branchName", safe(c.getBranchName()));
			row.put("doj", safe(c.getRegistrationDate()));
			row.put("transferDate", safe(c.getRegistrationDate()));
			row.put("noOfShare", fmtQty(shares));
			row.put("faceValue", fmt2(defaultFace));
			row.put("shareBalance", fmt2(amt));
			row.put("paymode", !safe(c.getPaymentMode()).isEmpty() ? safe(c.getPaymentMode()) : "Cash");
			row.put("memberNo", custNo);
			row.put("clientNo", code);
			row.put("certificateNo", "PENDING");
			row.put("dnoFrom", "-");
			row.put("dnoTo", "-");
			row.put("dnoRange", "UNASSIGNED");
			row.put("hasDno", false);
			rows.add(row);
		}

		String br = safe(branchName);
		String fDt = safe(fromDate);
		String tDt = safe(toDate);
		String mName = safe(memberName).toLowerCase(Locale.ROOT);
		String mNo = safe(memberNo).toLowerCase(Locale.ROOT);
		String cNo = safe(clientNo).toLowerCase(Locale.ROOT);

		List<Map<String, Object>> filtered = rows.stream()
				.filter(r -> br.isEmpty() || "ALL".equalsIgnoreCase(br) || safe((String) r.get("branchName")).equalsIgnoreCase(br))
				.filter(r -> fDt.isEmpty() || safe((String) r.get("doj")).compareTo(fDt) >= 0)
				.filter(r -> tDt.isEmpty() || safe((String) r.get("doj")).compareTo(tDt) <= 0)
				.filter(r -> mName.isEmpty() || safe((String) r.get("memberName")).toLowerCase(Locale.ROOT).contains(mName))
				.filter(r -> mNo.isEmpty() || safe((String) r.get("memberNo")).toLowerCase(Locale.ROOT).contains(mNo))
				.filter(r -> cNo.isEmpty() || safe((String) r.get("clientNo")).toLowerCase(Locale.ROOT).contains(cNo))
				.collect(Collectors.toList());

		BigDecimal filteredShares = BigDecimal.ZERO;
		BigDecimal filteredCapital = BigDecimal.ZERO;
		for (Map<String, Object> r : filtered) {
			filteredShares = filteredShares.add(bd((String) r.get("noOfShare")));
			filteredCapital = filteredCapital.add(bd((String) r.get("shareBalance")));
		}

		Map<String, Object> result = new LinkedHashMap<>();
		result.put("rows", filtered);
		result.put("totalRecords", filtered.size());
		result.put("totalFilteredShares", fmtQty(filteredShares));
		result.put("totalFilteredCapital", fmt2(filteredCapital));
		result.put("totalDnoAssignedShares", totalAssignedShares);
		result.put("missingDnoCount", missingDnoCount);
		result.put("nextStartDno", computeNextStartSerial());
		return result;
	}

	@Transactional
	public Map<String, Object> generateMissingDnos(String branchName) {
		BigDecimal defaultFace = getDefaultFaceValue();
		long nextSerial = computeNextStartSerial();
		List<ShareTransferMaster> existingTransfers = shareTransferMasterRepo.findAll();

		// 1. Backfill any existing ShareTransferMaster rows missing shareSerialNo
		int backfilledTransfers = 0;
		for (ShareTransferMaster m : existingTransfers) {
			if (safe(m.getShareSerialNo()).isEmpty()) {
				long qty = Math.max(1L, bd(m.getNoOfShare()).longValue());
				long end = nextSerial + qty - 1L;
				m.setShareSerialNo(nextSerial + " - " + end);
				if (safe(m.getCertificateNoTo()).isEmpty()) {
					m.setCertificateNoTo("SH-" + String.format("%04d", m.getId()));
				}
				m.setUpdatedDt(nowTs());
				shareTransferMasterRepo.save(m);
				nextSerial = end + 1L;
				backfilledTransfers++;
			}
		}

		// 2. Assign sequential DNOs for any ClientMaster holding shares > 0 without a ShareTransferMaster DNO record
		List<String> coveredKeys = new ArrayList<>();
		for (ShareTransferMaster m : shareTransferMasterRepo.findAll()) {
			String toKey = safe(m.getMemberNoTo()).toLowerCase(Locale.ROOT);
			if (!toKey.isEmpty()) coveredKeys.add(toKey);
		}

		int generatedForCustomers = 0;
		String ym = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
		long seq = shareTransferMasterRepo.count() + 1;

		for (ClientMaster c : clientMasterRepo.findAll()) {
			if (!safe(branchName).isEmpty() && !"ALL".equalsIgnoreCase(safe(branchName))
					&& !safe(c.getBranchName()).equalsIgnoreCase(safe(branchName))) {
				continue;
			}
			BigDecimal shares = bd(c.getNoOfShares());
			if (shares.compareTo(BigDecimal.ZERO) <= 0) {
				continue;
			}
			String code = !safe(c.getCustomerId()).isEmpty() ? safe(c.getCustomerId())
					: (!safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : String.valueOf(c.getId()));
			String custNo = !safe(c.getCustomerNo()).isEmpty() ? safe(c.getCustomerNo()) : code;
			if (coveredKeys.contains(code.toLowerCase(Locale.ROOT))
					|| coveredKeys.contains(custNo.toLowerCase(Locale.ROOT))) {
				continue;
			}

			long qty = Math.max(1L, shares.longValue());
			long end = nextSerial + qty - 1L;
			BigDecimal amt = bd(c.getShareAmount());
			if (amt.compareTo(BigDecimal.ZERO) <= 0) {
				amt = shares.multiply(defaultFace).setScale(2, RoundingMode.HALF_UP);
			}

			ShareTransferMaster dnoEntry = new ShareTransferMaster();
			dnoEntry.setVoucherNo(String.format("DNO-%s-%04d", ym, seq));
			dnoEntry.setTransferType("BANK_TO_CUSTOMER");
			dnoEntry.setSourceType("BANK_CAPITAL");
			dnoEntry.setMemberNoFrom("BANK-CAPITAL");
			dnoEntry.setMemberNameFrom(!safe(c.getShareAllotedfrom()).isEmpty() ? safe(c.getShareAllotedfrom()) : "Bank Authorized Share Capital");
			dnoEntry.setMemberNoTo(code);
			dnoEntry.setMemberNameTo(safe(c.getCustomerName()));
			dnoEntry.setBranchName(safe(c.getBranchName()));
			dnoEntry.setMembershipDate(safe(c.getRegistrationDate()));
			dnoEntry.setTransferDate(!safe(c.getRegistrationDate()).isEmpty() ? safe(c.getRegistrationDate()) : LocalDate.now().toString());
			dnoEntry.setFaceValue(fmt2(defaultFace));
			dnoEntry.setNoOfShare(fmtQty(shares));
			dnoEntry.setShareAmount(fmt2(amt));
			dnoEntry.setTransferAmount(fmt2(amt));
			dnoEntry.setPreviousNoOfShare("0");
			dnoEntry.setPreviousBalance("0.00");
			dnoEntry.setTotalShare(fmtQty(shares));
			dnoEntry.setTotalAmount(fmt2(amt));
			dnoEntry.setReamingNoOfShare("N/A");
			dnoEntry.setReamingShareAmount("0.00");
			dnoEntry.setShareSerialNo(nextSerial + " - " + end);
			dnoEntry.setCertificateNoTo(String.format("SH-%04d", seq));
			dnoEntry.setPaymode(!safe(c.getPaymentMode()).isEmpty() ? safe(c.getPaymentMode()) : "Cash");
			dnoEntry.setRemarks("Distinctive numbers generated for existing member holding");
			dnoEntry.setStatus("COMPLETED");
			dnoEntry.setFlag("1");
			dnoEntry.setCreatedBy("Admin");
			dnoEntry.setCreatedDt(nowTs());
			dnoEntry.setUpdatedDt(nowTs());

			shareTransferMasterRepo.save(dnoEntry);
			coveredKeys.add(code.toLowerCase(Locale.ROOT));
			nextSerial = end + 1L;
			seq++;
			generatedForCustomers++;
		}

		Map<String, Object> summary = new LinkedHashMap<>();
		summary.put("backfilledTransfers", backfilledTransfers);
		summary.put("generatedForCustomers", generatedForCustomers);
		summary.put("totalGenerated", backfilledTransfers + generatedForCustomers);
		summary.put("nextStartDno", nextSerial);
		return summary;
	}
}
