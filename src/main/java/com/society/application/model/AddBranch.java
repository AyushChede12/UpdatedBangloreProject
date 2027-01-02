package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Transient;

@Entity
public class AddBranch {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long id;

	private String bankId;
	private String bankName;
	private String bankAccoununtNo;

	private String branchCode;
	private String branchName;
	private String address;
	private String branchAccountType;
	private String branchOpeningDate;
	private String status;
	private String pin;
	private String state;
	private String contactPerson;
	private String contactNo;
	private String ifscCode;
	private String balance;

	@Transient
	private String bankCurrentBalance;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getBankId() {
		return bankId;
	}

	public void setBankId(String bankId) {
		this.bankId = bankId;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getBankAccoununtNo() {
		return bankAccoununtNo;
	}

	public void setBankAccoununtNo(String bankAccoununtNo) {
		this.bankAccoununtNo = bankAccoununtNo;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBranchAccountType() {
		return branchAccountType;
	}

	public void setBranchAccountType(String branchAccountType) {
		this.branchAccountType = branchAccountType;
	}

	public String getBranchOpeningDate() {
		return branchOpeningDate;
	}

	public void setBranchOpeningDate(String branchOpeningDate) {
		this.branchOpeningDate = branchOpeningDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getBalance() {
		return balance;
	}

	public void setBalance(String balance) {
		this.balance = balance;
	}

	public String getBankCurrentBalance() {
		return bankCurrentBalance;
	}

	public void setBankCurrentBalance(String bankCurrentBalance) {
		this.bankCurrentBalance = bankCurrentBalance;
	}

}
