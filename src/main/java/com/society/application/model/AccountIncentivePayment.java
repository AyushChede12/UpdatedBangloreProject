package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "account_incentive_payment")
public class AccountIncentivePayment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String voucherNo;
	private String monthname;
	private String code;
	private String name;
	private String position;
	private Double selfbusiness;
	private Double teambusiness;
	private Double totalbusiness;
	private Double totalincentive;
	private Double tds;
	private Double servicecharge;
	private Double allowance;
	private Double netpayable;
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
	public String getMonthname() { return monthname; }
	public void setMonthname(String monthname) { this.monthname = monthname; }
	public String getCode() { return code; }
	public void setCode(String code) { this.code = code; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getPosition() { return position; }
	public void setPosition(String position) { this.position = position; }
	public Double getSelfbusiness() { return selfbusiness; }
	public void setSelfbusiness(Double selfbusiness) { this.selfbusiness = selfbusiness; }
	public Double getTeambusiness() { return teambusiness; }
	public void setTeambusiness(Double teambusiness) { this.teambusiness = teambusiness; }
	public Double getTotalbusiness() { return totalbusiness; }
	public void setTotalbusiness(Double totalbusiness) { this.totalbusiness = totalbusiness; }
	public Double getTotalincentive() { return totalincentive; }
	public void setTotalincentive(Double totalincentive) { this.totalincentive = totalincentive; }
	public Double getTds() { return tds; }
	public void setTds(Double tds) { this.tds = tds; }
	public Double getServicecharge() { return servicecharge; }
	public void setServicecharge(Double servicecharge) { this.servicecharge = servicecharge; }
	public Double getAllowance() { return allowance; }
	public void setAllowance(Double allowance) { this.allowance = allowance; }
	public Double getNetpayable() { return netpayable; }
	public void setNetpayable(Double netpayable) { this.netpayable = netpayable; }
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
