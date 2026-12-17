package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AccountChequeClearing {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String voucherNo;
	private String entryDate;
	private String scrollNo;
	private String modeCashBank;
	private String bankOrCash;
	private Double sourceBalance;
	private String narration;
	private String branchCode;
	private String branchName;
	private String glHeadNo;
	private String glHeadName;
	private String accountNo;
	private String accountHolder;
	private Double balance;
	private Double transactionAmount;
	private String transactionType;
	private String chequeNo;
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
	public Double getSourceBalance() { return sourceBalance; }
	public void setSourceBalance(Double sourceBalance) { this.sourceBalance = sourceBalance; }
	public String getNarration() { return narration; }
	public void setNarration(String narration) { this.narration = narration; }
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
	public Double getBalance() { return balance; }
	public void setBalance(Double balance) { this.balance = balance; }
	public Double getTransactionAmount() { return transactionAmount; }
	public void setTransactionAmount(Double transactionAmount) { this.transactionAmount = transactionAmount; }
	public String getTransactionType() { return transactionType; }
	public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
	public String getChequeNo() { return chequeNo; }
	public void setChequeNo(String chequeNo) { this.chequeNo = chequeNo; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
}
