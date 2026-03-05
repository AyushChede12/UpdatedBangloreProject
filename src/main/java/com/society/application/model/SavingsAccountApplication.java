package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class SavingsAccountApplication {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String openingDate;
	private String searchMemberCode;
	private String customerName;
	private String dob;
	private String age;
	private String relativeName;
	private String mobileNo;
	private String nomineeName;
	private String nomineeAge;
	private String nomineeRelation;
	private String address;
	private String district;
	private String branchName;
	private String state;
	private String pinCode;
	private String modeOfOperation;
	private String jointCode;
	private String jointName;
	private String jointRelation;
	private String sbPlan;
	private String openingAmount;
	private String advisorCode;
	private String advisorName;
	private String openingFees;
	private String paymentMode;
	private String remarks;
	private String chkisactive;
	private String chkisSms;
	private String chkdebitcard;
	private String txtTDate;
	private String accountNo;
	private String transactionFor;
	private String transactionType;
	private String txtAmount;
	private String createdBy;
	private String CreatedDt;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getOpeningDate() {
		return openingDate;
	}
	public void setOpeningDate(String openingDate) {
		this.openingDate = openingDate;
	}
	public String getSearchMemberCode() {
		return searchMemberCode;
	}
	public void setSearchMemberCode(String searchMemberCode) {
		this.searchMemberCode = searchMemberCode;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getRelativeName() {
		return relativeName;
	}
	public void setRelativeName(String relativeName) {
		this.relativeName = relativeName;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getNomineeName() {
		return nomineeName;
	}
	public void setNomineeName(String nomineeName) {
		this.nomineeName = nomineeName;
	}
	public String getNomineeAge() {
		return nomineeAge;
	}
	public void setNomineeAge(String nomineeAge) {
		this.nomineeAge = nomineeAge;
	}
	public String getNomineeRelation() {
		return nomineeRelation;
	}
	public void setNomineeRelation(String nomineeRelation) {
		this.nomineeRelation = nomineeRelation;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	public String getModeOfOperation() {
		return modeOfOperation;
	}
	public void setModeOfOperation(String modeOfOperation) {
		this.modeOfOperation = modeOfOperation;
	}
	public String getJointCode() {
		return jointCode;
	}
	public void setJointCode(String jointCode) {
		this.jointCode = jointCode;
	}
	public String getJointName() {
		return jointName;
	}
	public void setJointName(String jointName) {
		this.jointName = jointName;
	}
	public String getJointRelation() {
		return jointRelation;
	}
	public void setJointRelation(String jointRelation) {
		this.jointRelation = jointRelation;
	}
	public String getSbPlan() {
		return sbPlan;
	}
	public void setSbPlan(String sbPlan) {
		this.sbPlan = sbPlan;
	}
	public String getOpeningAmount() {
		return openingAmount;
	}
	public void setOpeningAmount(String openingAmount) {
		this.openingAmount = openingAmount;
	}
	public String getAdvisorCode() {
		return advisorCode;
	}
	public void setAdvisorCode(String advisorCode) {
		this.advisorCode = advisorCode;
	}
	public String getAdvisorName() {
		return advisorName;
	}
	public void setAdvisorName(String advisorName) {
		this.advisorName = advisorName;
	}
	public String getOpeningFees() {
		return openingFees;
	}
	public void setOpeningFees(String openingFees) {
		this.openingFees = openingFees;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getChkisactive() {
		return chkisactive;
	}
	public void setChkisactive(String chkisactive) {
		this.chkisactive = chkisactive;
	}
	public String getChkisSms() {
		return chkisSms;
	}
	public void setChkisSms(String chkisSms) {
		this.chkisSms = chkisSms;
	}
	public String getChkdebitcard() {
		return chkdebitcard;
	}
	public void setChkdebitcard(String chkdebitcard) {
		this.chkdebitcard = chkdebitcard;
	}
	public String getTxtTDate() {
		return txtTDate;
	}
	public void setTxtTDate(String txtTDate) {
		this.txtTDate = txtTDate;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getTransactionFor() {
		return transactionFor;
	}
	public void setTransactionFor(String transactionFor) {
		this.transactionFor = transactionFor;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public String getTxtAmount() {
		return txtAmount;
	}
	public void setTxtAmount(String txtAmount) {
		this.txtAmount = txtAmount;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedDt() {
		return CreatedDt;
	}
	public void setCreatedDt(String createdDt) {
		CreatedDt = createdDt;
	}

	
	
	

}
