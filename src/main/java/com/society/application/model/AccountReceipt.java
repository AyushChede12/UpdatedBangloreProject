package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AccountReceipt {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String voucherNo;
	private String entryDate;
	private String scrollNo;
	private String modeCashBank;
	private String bankOrCash;
	private String glHeadNoSource;
	private Double sourceBalance;
	private String details;
	private String branchCode;
	private String branchName;
	private String glHeadNo;
	private String glHeadName;
	private String accountNo;
	private String accountHolder;
	private Double accountBalance;
	private Double unclearBalance;
	private Double amount;
	private String transactionType;
	private String instrumentType;
	private Double instrumentAmount;
	private String amountInWords;
	private String instrumentDate;
	private String instrumentNo;
	private String inFavourOf;
	private String bankName;
	private String bankBranch;
	private String drawnOnBank;
	private String drawnOnBranch;
	private String status;
	private String createdBy;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getVoucherNo() { return voucherNo; }
	public void setVoucherNo(String voucherNo) { this.voucherNo = voucherNo; }
	public String getEntryDate() { return entryDate; }
	public void setEntryDate(String entryDate) { this.entryDate = entryDate; }
	public String getScrollNo() { return scrollNo; }
	public void setScrollNo(String scrollNo) { this.scrollNo = scrollNo; }
	public String getModeCashBank() { return modeCashBank; }
	public void setModeCashBank(String modeCashBank) { this.modeCashBank = modeCashBank; }
	public String getBankOrCash() { return bankOrCash; }
	public void setBankOrCash(String bankOrCash) { this.bankOrCash = bankOrCash; }
	public String getGlHeadNoSource() { return glHeadNoSource; }
	public void setGlHeadNoSource(String glHeadNoSource) { this.glHeadNoSource = glHeadNoSource; }
	public Double getSourceBalance() { return sourceBalance; }
	public void setSourceBalance(Double sourceBalance) { this.sourceBalance = sourceBalance; }
	public String getDetails() { return details; }
	public void setDetails(String details) { this.details = details; }
	public String getBranchCode() { return branchCode; }
	public void setBranchCode(String branchCode) { this.branchCode = branchCode; }
	public String getBranchName() { return branchName; }
	public void setBranchName(String branchName) { this.branchName = branchName; }
	public String getGlHeadNo() { return glHeadNo; }
	public void setGlHeadNo(String glHeadNo) { this.glHeadNo = glHeadNo; }
	public String getGlHeadName() { return glHeadName; }
	public void setGlHeadName(String glHeadName) { this.glHeadName = glHeadName; }
	public String getAccountNo() { return accountNo; }
	public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
	public String getAccountHolder() { return accountHolder; }
	public void setAccountHolder(String accountHolder) { this.accountHolder = accountHolder; }
	public Double getAccountBalance() { return accountBalance; }
	public void setAccountBalance(Double accountBalance) { this.accountBalance = accountBalance; }
	public Double getUnclearBalance() { return unclearBalance; }
	public void setUnclearBalance(Double unclearBalance) { this.unclearBalance = unclearBalance; }
	public Double getAmount() { return amount; }
	public void setAmount(Double amount) { this.amount = amount; }
	public String getTransactionType() { return transactionType; }
	public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
	public String getInstrumentType() { return instrumentType; }
	public void setInstrumentType(String instrumentType) { this.instrumentType = instrumentType; }
	public Double getInstrumentAmount() { return instrumentAmount; }
	public void setInstrumentAmount(Double instrumentAmount) { this.instrumentAmount = instrumentAmount; }
	public String getAmountInWords() { return amountInWords; }
	public void setAmountInWords(String amountInWords) { this.amountInWords = amountInWords; }
	public String getInstrumentDate() { return instrumentDate; }
	public void setInstrumentDate(String instrumentDate) { this.instrumentDate = instrumentDate; }
	public String getInstrumentNo() { return instrumentNo; }
	public void setInstrumentNo(String instrumentNo) { this.instrumentNo = instrumentNo; }
	public String getInFavourOf() { return inFavourOf; }
	public void setInFavourOf(String inFavourOf) { this.inFavourOf = inFavourOf; }
	public String getBankName() { return bankName; }
	public void setBankName(String bankName) { this.bankName = bankName; }
	public String getBankBranch() { return bankBranch; }
	public void setBankBranch(String bankBranch) { this.bankBranch = bankBranch; }
	public String getDrawnOnBank() { return drawnOnBank; }
	public void setDrawnOnBank(String drawnOnBank) { this.drawnOnBank = drawnOnBank; }
	public String getDrawnOnBranch() { return drawnOnBranch; }
	public void setDrawnOnBranch(String drawnOnBranch) { this.drawnOnBranch = drawnOnBranch; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
}
