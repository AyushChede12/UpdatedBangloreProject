package com.society.application.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

public class FinancialConsultantDTO {

	private Long id;
	
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)

	private LocalDate joiningDate;

	private String financialCode;

	private String financialName;
	
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)

	private LocalDate dob;
	private Integer age;
	private String contactNo;

	private String branchName;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}

	public String getFinancialCode() {
		return financialCode;
	}

	public void setFinancialCode(String financialCode) {
		this.financialCode = financialCode != null ? financialCode.trim() : null;
	}

	public String getFinancialName() {
		return financialName;
	}

	public void setFinancialName(String financialName) {
		this.financialName = financialName;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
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

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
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

	public String getProfession() {
		return profession;
	}

	public void setProfession(String profession) {
		this.profession = profession;
	}

	public String getAcademicBackground() {
		return academicBackground;
	}

	public void setAcademicBackground(String academicBackground) {
		this.academicBackground = academicBackground;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getReferenceCode() {
		return referenceCode;
	}

	public void setReferenceCode(String referenceCode) {
		this.referenceCode = referenceCode;
	}

	public String getReferenceName() {
		return referenceName;
	}

	public void setReferenceName(String referenceName) {
		this.referenceName = referenceName;
	}

	public Double getFeesIfAny() {
		return feesIfAny;
	}

	public void setFeesIfAny(Double feesIfAny) {
		this.feesIfAny = feesIfAny;
	}

	public String getModeOfPayment() {
		return modeOfPayment;
	}

	public void setModeOfPayment(String modeOfPayment) {
		this.modeOfPayment = modeOfPayment;
	}

	public Boolean getFinancialStatus() {
		return financialStatus;
	}

	public void setFinancialStatus(Boolean financialStatus) {
		this.financialStatus = financialStatus;
	}

	public Boolean getSmsSend() {
		return smsSend;
	}

	public void setSmsSend(Boolean smsSend) {
		this.smsSend = smsSend;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public MultipartFile getPhotoPath() {
		return photoPath;
	}

	public void setPhotoPath(MultipartFile photoPath) {
		this.photoPath = photoPath;
	}

	public MultipartFile getSignaturePath() {
		return signaturePath;
	}

	public void setSignaturePath(MultipartFile signaturePath) {
		this.signaturePath = signaturePath;
	}

	private String address;

	private String district;
	private String state;
	private String pinCode;
	private String profession;
	private String academicBackground;

	private String position;
	private String referenceCode;
	private String referenceName;

	private Double feesIfAny;
	private String modeOfPayment;

	private Boolean financialStatus;
	private Boolean smsSend;

	private String remarks;

	private MultipartFile photoPath;
	private MultipartFile signaturePath;

	// getters setters
}
