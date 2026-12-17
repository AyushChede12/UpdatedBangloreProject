package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "bank_transaction")
public class BankTransaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String voucherNo;
	private String txnDate;
	private String sourceModule;
	private Long sourceId;
	private String branchCode;
	private String branchName;
	private String bankId;
	private String bankName;
	private String bankAccountNo;
	private String customerAccountNo;
	private String customerName;
	private String glHeadNo;
	private String glHeadName;
	private String transactionType;
	private Double debitAmount;
	private Double creditAmount;
	private Double unclearedAmount;
	private Double openingBalance;
	private Double closingBalance;
	private String instrumentType;
	private String instrumentNo;
	private String instrumentDate;
	private String status;
	private String remarks;
	private String createdBy;
	private String createdAt;
	private String updatedAt;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getVoucherNo() { return voucherNo; }
	public void setVoucherNo(String voucherNo) { this.voucherNo = voucherNo; }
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
	public String getBankId() { return bankId; }
	public void setBankId(String bankId) { this.bankId = bankId; }
	public String getBankName() { return bankName; }
	public void setBankName(String bankName) { this.bankName = bankName; }
	public String getBankAccountNo() { return bankAccountNo; }
	public void setBankAccountNo(String bankAccountNo) { this.bankAccountNo = bankAccountNo; }
	public String getCustomerAccountNo() { return customerAccountNo; }
	public void setCustomerAccountNo(String customerAccountNo) { this.customerAccountNo = customerAccountNo; }
	public String getCustomerName() { return customerName; }
	public void setCustomerName(String customerName) { this.customerName = customerName; }
	public String getGlHeadNo() { return glHeadNo; }
	public void setGlHeadNo(String glHeadNo) { this.glHeadNo = glHeadNo; }
	public String getGlHeadName() { return glHeadName; }
	public void setGlHeadName(String glHeadName) { this.glHeadName = glHeadName; }
	public String getTransactionType() { return transactionType; }
	public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
	public Double getDebitAmount() { return debitAmount; }
	public void setDebitAmount(Double debitAmount) { this.debitAmount = debitAmount; }
	public Double getCreditAmount() { return creditAmount; }
	public void setCreditAmount(Double creditAmount) { this.creditAmount = creditAmount; }
	public Double getUnclearedAmount() { return unclearedAmount; }
	public void setUnclearedAmount(Double unclearedAmount) { this.unclearedAmount = unclearedAmount; }
	public Double getOpeningBalance() { return openingBalance; }
	public void setOpeningBalance(Double openingBalance) { this.openingBalance = openingBalance; }
	public Double getClosingBalance() { return closingBalance; }
	public void setClosingBalance(Double closingBalance) { this.closingBalance = closingBalance; }
	public String getInstrumentType() { return instrumentType; }
	public void setInstrumentType(String instrumentType) { this.instrumentType = instrumentType; }
	public String getInstrumentNo() { return instrumentNo; }
	public void setInstrumentNo(String instrumentNo) { this.instrumentNo = instrumentNo; }
	public String getInstrumentDate() { return instrumentDate; }
	public void setInstrumentDate(String instrumentDate) { this.instrumentDate = instrumentDate; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getRemarks() { return remarks; }
	public void setRemarks(String remarks) { this.remarks = remarks; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
	public String getCreatedAt() { return createdAt; }
	public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
	public String getUpdatedAt() { return updatedAt; }
	public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
