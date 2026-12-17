package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "account_mis_interest_payment")
public class AccountMisInterestPayment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String voucherNo;
	private String policyno;
	private String applicantname;
	private String policydate;
	private Double policyamount;
	private Double interestRate;
	private Double intrestamount;
	private String schemename;
	private String policybranch;
	private String membercode;
	private Double payamount;
	private String paybranch;
	private String paydate;
	private String paymentby;
	private String bankOrCash;
	private String accountNo;
	private String remarks;
	private String status;
	private String createdBy;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getVoucherNo() { return voucherNo; }
	public void setVoucherNo(String voucherNo) { this.voucherNo = voucherNo; }
	public String getPolicyno() { return policyno; }
	public void setPolicyno(String policyno) { this.policyno = policyno; }
	public String getApplicantname() { return applicantname; }
	public void setApplicantname(String applicantname) { this.applicantname = applicantname; }
	public String getPolicydate() { return policydate; }
	public void setPolicydate(String policydate) { this.policydate = policydate; }
	public Double getPolicyamount() { return policyamount; }
	public void setPolicyamount(Double policyamount) { this.policyamount = policyamount; }
	public Double getInterestRate() { return interestRate; }
	public void setInterestRate(Double interestRate) { this.interestRate = interestRate; }
	public Double getIntrestamount() { return intrestamount; }
	public void setIntrestamount(Double intrestamount) { this.intrestamount = intrestamount; }
	public String getSchemename() { return schemename; }
	public void setSchemename(String schemename) { this.schemename = schemename; }
	public String getPolicybranch() { return policybranch; }
	public void setPolicybranch(String policybranch) { this.policybranch = policybranch; }
	public String getMembercode() { return membercode; }
	public void setMembercode(String membercode) { this.membercode = membercode; }
	public Double getPayamount() { return payamount; }
	public void setPayamount(Double payamount) { this.payamount = payamount; }
	public String getPaybranch() { return paybranch; }
	public void setPaybranch(String paybranch) { this.paybranch = paybranch; }
	public String getPaydate() { return paydate; }
	public void setPaydate(String paydate) { this.paydate = paydate; }
	public String getPaymentby() { return paymentby; }
	public void setPaymentby(String paymentby) { this.paymentby = paymentby; }
	public String getBankOrCash() { return bankOrCash; }
	public void setBankOrCash(String bankOrCash) { this.bankOrCash = bankOrCash; }
	public String getAccountNo() { return accountNo; }
	public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
	public String getRemarks() { return remarks; }
	public void setRemarks(String remarks) { this.remarks = remarks; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getCreatedBy() { return createdBy; }
	public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
}
