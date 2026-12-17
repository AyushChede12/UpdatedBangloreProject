package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AccountLedgerEntry {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String voucherNo;
	private String scrollNo;
	private String entryDate;
	private String branchCode;
	private String branchName;
	private String glHeadNo;
	private String glHeadName;
	private String accountNo;
	private String accountHolder;
	private Double balance;
	private String panAadhar;
	private Double amount;
	private Double penaltyAmount;
	private String paymentType;
	private String pendingTransaction;
	private String specialInstruction;
	private String narration;
	private String createdBy;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getVoucherNo() { return voucherNo; }
	public void setVoucherNo(String voucherNo) { this.voucherNo = voucherNo; }
	public String getScrollNo() { return scrollNo; }
	public void setScrollNo(String scrollNo) { this.scrollNo = scrollNo; }
	public String getEntryDate() { return entryDate; }
	public void setEntryDate(String entryDate) { this.entryDate = entryDate; }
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
	public String getPanAadhar() { return panAadhar; }
	public void setPanAadhar(String panAadhar) { this.panAadhar = panAadhar; }
	public Double getAmount() { return amount; }
	public void setAmount(Double amount) { this.amount = amount; }
	public Double getPenaltyAmount() { return penaltyAmount; }
	public void setPenaltyAmount(Double penaltyAmount) { this.penaltyAmount = penaltyAmount; }
	public String getPaymentType() { return paymentType; }
	public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
	public String getPendingTransaction() { return pendingTransaction; }
	public void setPendingTransaction(String pendingTransaction) { this.pendingTransaction = pendingTransaction; }
	public String getSpecialInstruction() { return specialInstruction; }
	public void setSpecialInstruction(String specialInstruction) { this.specialInstruction = specialInstruction; }
	public String getNarration() { return narration; }
	public void setNarration(String narration) { this.narration = narration; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
}
