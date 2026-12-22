package com.society.application.model;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class AddFinancialConsultant {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate joiningDate;
	@Column(name = "financial_code")
	private String financialCode;

	@Column(name = "financial_name")
	private String financialName;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dob;
	private Integer age;
	private String contactNo;

	private String branchName;


@DateTimeFormat(pattern = "yyyy-MM-dd")
private LocalDate promotionDate;

public LocalDate getPromotionDate() {
	return promotionDate;
}

public void setPromotionDate(LocalDate promotionDate) {
	this.promotionDate = promotionDate;
}

public String getSeniorCode() {
	return seniorCode;
}

public void setSeniorCode(String seniorCode) {
	this.seniorCode = seniorCode;
}

public String getSeniorName() {
	return seniorName;
}

public void setSeniorName(String seniorName) {
	this.seniorName = seniorName;
}

public String getSeniorPosition() {
	return seniorPosition;
}

public void setSeniorPosition(String seniorPosition) {
	this.seniorPosition = seniorPosition;
}

private String seniorCode;

private String seniorName;

private String seniorPosition;

	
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

	public String getPhotoPath() {
		return photoPath;
	}

	public void setPhotoPath(String photoPath) {
		this.photoPath = photoPath;
	}

	public String getSignaturePath() {
		return signaturePath;
	}

	public void setSignaturePath(String signaturePath) {
		this.signaturePath = signaturePath;
	}

	@Lob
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

	@Lob
	private String remarks;

	private String photoPath;
	private String signaturePath;

	// getters setters
}
