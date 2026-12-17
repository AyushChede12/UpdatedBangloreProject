package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AccountTransfer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String voucherNo;
	private String entryDate;
	private String branchCode;
	private String branchName;
	private String glHeadNo;
	private String glHeadName;
	private String accountNo;
	private String accountHolder;
	private Double balance;
	private Double unclearBalance;
	private Double transAmount;
	private String toAccountNo;
	private String toGlHead;
	private String status;
	private String remarks;
	private String createdBy;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getVoucherNo() { return voucherNo; }
	public void setVoucherNo(String voucherNo) { this.voucherNo = voucherNo; }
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
	public Double getUnclearBalance() { return unclearBalance; }
	public void setUnclearBalance(Double unclearBalance) { this.unclearBalance = unclearBalance; }
	public Double getTransAmount() { return transAmount; }
	public void setTransAmount(Double transAmount) { this.transAmount = transAmount; }
	public String getToAccountNo() { return toAccountNo; }
	public void setToAccountNo(String toAccountNo) { this.toAccountNo = toAccountNo; }
	public String getToGlHead() { return toGlHead; }
	public void setToGlHead(String toGlHead) { this.toGlHead = toGlHead; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getRemarks() { return remarks; }
	public void setRemarks(String remarks) { this.remarks = remarks; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
}
