package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "account_transaction")
public class AccountTransaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String voucherNo;
	private String scrollNo;
	private String txnDate;
	private String sourceModule;
	private Long sourceId;
	private String branchCode;
	private String branchName;
	private String glHeadNo;
	private String glHeadName;
	private String contraGlHeadName;
	private String accountNo;
	private String accountHolder;
	private String transactionType;
	private Double debitAmount;
	private Double creditAmount;
	private Double penaltyAmount;
	private Double netAmount;
	private Double openingBalance;
	private Double closingBalance;
	private String paymentMode;
	private String status;
	private String narration;
	private String createdBy;
	private String createdAt;
	private String updatedAt;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getVoucherNo() { return voucherNo; }
	public void setVoucherNo(String voucherNo) { this.voucherNo = voucherNo; }
	public String getScrollNo() { return scrollNo; }
	public void setScrollNo(String scrollNo) { this.scrollNo = scrollNo; }
	public String getTxnDate() { return txnDate; }
	public void setTxnDate(String txnDate) { this.txnDate = txnDate; }
	public String getSourceModule() { return sourceModule; }
	public void setSourceModule(String sourceModule) { this.sourceModule = sourceModule; }
	public Long getSourceId() { return sourceId; }
	public void setSourceId(Long sourceId) { this.sourceId = sourceId; }
	public String getBranchCode() { return branchCode; }
	public void setBranchCode(String branchCode) { this.branchCode = branchCode; }
	public String getBranchName() { return branchName; }
	public void setBranchName(String branchName) { this.branchName = branchName; }
	public String getGlHeadNo() { return glHeadNo; }
	public void setGlHeadNo(String glHeadNo) { this.glHeadNo = glHeadNo; }
	public String getGlHeadName() { return glHeadName; }
	public void setGlHeadName(String glHeadName) { this.glHeadName = glHeadName; }
	public String getContraGlHeadName() { return contraGlHeadName; }
	public void setContraGlHeadName(String contraGlHeadName) { this.contraGlHeadName = contraGlHeadName; }
	public String getAccountNo() { return accountNo; }
	public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
	public String getAccountHolder() { return accountHolder; }
	public void setAccountHolder(String accountHolder) { this.accountHolder = accountHolder; }
	public String getTransactionType() { return transactionType; }
	public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
	public Double getDebitAmount() { return debitAmount; }
	public void setDebitAmount(Double debitAmount) { this.debitAmount = debitAmount; }
	public Double getCreditAmount() { return creditAmount; }
	public void setCreditAmount(Double creditAmount) { this.creditAmount = creditAmount; }
	public Double getPenaltyAmount() { return penaltyAmount; }
	public void setPenaltyAmount(Double penaltyAmount) { this.penaltyAmount = penaltyAmount; }
	public Double getNetAmount() { return netAmount; }
	public void setNetAmount(Double netAmount) { this.netAmount = netAmount; }
	public Double getOpeningBalance() { return openingBalance; }
	public void setOpeningBalance(Double openingBalance) { this.openingBalance = openingBalance; }
	public Double getClosingBalance() { return closingBalance; }
	public void setClosingBalance(Double closingBalance) { this.closingBalance = closingBalance; }
	public String getPaymentMode() { return paymentMode; }
	public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getNarration() { return narration; }
	public void setNarration(String narration) { this.narration = narration; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
	public String getCreatedAt() { return createdAt; }
	public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
	public String getUpdatedAt() { return updatedAt; }
	public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
