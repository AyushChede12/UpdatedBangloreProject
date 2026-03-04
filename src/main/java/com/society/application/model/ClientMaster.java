package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class ClientMaster
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	//basic details
	private String authenticateFor;
	private String customerId;
	private String customerNo;
	private String customerNamePrefix;
	private String customerName;
	private String registrationDate;
	private String gender;
	private String dob;
	private String age;
	private String maritalStatus;
	private String address;
	private String state;
	private String district;
	private String taluka;
	private String village;
	private String pinCode;
	
	private String relativeName;
	private String relativeRelation;
	
	private String aadharNo;
	private String panNo;
	private String voterNo;
	private String branchName;
	private String mobileNo;
	private String emailId;
	private String occupation;
	private String education;
	private String customerPurpose;
	private String religion;
	private String category;
	private String caste;
	private String riskCategory;
	private String nationality;

	//nominee details
	private String nomineeName;
	private String nomineeRelation;
	private String nomineeAddress;
	private String nomineeKycNumber;
	private String nomineeMobileNo;
	private String nomineeAge;
	private String nomineeDOB;
	private String nomineePanNo;
	private String nomineeKycType;
	
	//fees details
	private String customerFees;
	private String shareAllotedfrom;
	private String noOfShares;
	private String shareAmount;
	private String paymentMode;
	private String remark;
	
	//status
	private String clientStatusIsActive;
	private String chkNetBanking;
	private String chkmobileBanking;
	private String chkSmsSend;
	private String chkMinor;
	
	//images
	private String photo;
	private String signature;
	private String panCardImage;
	private String aadharCardImage;
	
	private String fromDate;
	private String toDate;
	
	
	private boolean isVerified;
	private boolean isApproved;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	
	public String getAuthenticateFor() {
		return authenticateFor;
	}
	public void setAuthenticateFor(String authenticateFor) {
		this.authenticateFor = authenticateFor;
	}
	public String getCustomerNamePrefix() {
		return customerNamePrefix;
	}
	public void setCustomerNamePrefix(String customerNamePrefix) {
		this.customerNamePrefix = customerNamePrefix;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public String getCustomerNo() {
		return customerNo;
	}
	public void setCustomerNo(String customerNo) {
		this.customerNo = customerNo;
	}
	public String getRegistrationDate() {
		return registrationDate;
	}
	public void setRegistrationDate(String registrationDate) {
		this.registrationDate = registrationDate;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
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
	public String getMaritalStatus() {
		return maritalStatus;
	}
	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getTaluka() {
		return taluka;
	}
	public void setTaluka(String taluka) {
		this.taluka = taluka;
	}
	public String getVillage() {
		return village;
	}
	public void setVillage(String village) {
		this.village = village;
	}
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	public String getRelativeName() {
		return relativeName;
	}
	public void setRelativeName(String relativeName) {
		this.relativeName = relativeName;
	}
	public String getRelativeRelation() {
		return relativeRelation;
	}
	public void setRelativeRelation(String relativeRelation) {
		this.relativeRelation = relativeRelation;
	}
	public String getAadharNo() {
		return aadharNo;
	}
	public void setAadharNo(String aadharNo) {
		this.aadharNo = aadharNo;
	}
	public String getPanNo() {
		return panNo;
	}
	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}
	public String getVoterNo() {
		return voterNo;
	}
	public void setVoterNo(String voterNo) {
		this.voterNo = voterNo;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getOccupation() {
		return occupation;
	}
	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}
	public String getEducation() {
		return education;
	}
	public void setEducation(String education) {
		this.education = education;
	}
	public String getCustomerPurpose() {
		return customerPurpose;
	}
	public void setCustomerPurpose(String customerPurpose) {
		this.customerPurpose = customerPurpose;
	}
	public String getReligion() {
		return religion;
	}
	public void setReligion(String religion) {
		this.religion = religion;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getCaste() {
		return caste;
	}
	public void setCaste(String caste) {
		this.caste = caste;
	}
	public String getRiskCategory() {
		return riskCategory;
	}
	public void setRiskCategory(String riskCategory) {
		this.riskCategory = riskCategory;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getNomineeName() {
		return nomineeName;
	}
	public void setNomineeName(String nomineeName) {
		this.nomineeName = nomineeName;
	}
	public String getNomineeRelation() {
		return nomineeRelation;
	}
	public void setNomineeRelation(String nomineeRelation) {
		this.nomineeRelation = nomineeRelation;
	}
	public String getNomineeAddress() {
		return nomineeAddress;
	}
	public void setNomineeAddress(String nomineeAddress) {
		this.nomineeAddress = nomineeAddress;
	}
	public String getNomineeKycNumber() {
		return nomineeKycNumber;
	}
	public void setNomineeKycNumber(String nomineeKycNumber) {
		this.nomineeKycNumber = nomineeKycNumber;
	}
	public String getNomineeMobileNo() {
		return nomineeMobileNo;
	}
	public void setNomineeMobileNo(String nomineeMobileNo) {
		this.nomineeMobileNo = nomineeMobileNo;
	}
	public String getNomineeAge() {
		return nomineeAge;
	}
	public void setNomineeAge(String nomineeAge) {
		this.nomineeAge = nomineeAge;
	}
	public String getNomineeDOB() {
		return nomineeDOB;
	}
	public void setNomineeDOB(String nomineeDOB) {
		this.nomineeDOB = nomineeDOB;
	}
	public String getNomineePanNo() {
		return nomineePanNo;
	}
	public void setNomineePanNo(String nomineePanNo) {
		this.nomineePanNo = nomineePanNo;
	}
	public String getNomineeKycType() {
		return nomineeKycType;
	}
	public void setNomineeKycType(String nomineeKycType) {
		this.nomineeKycType = nomineeKycType;
	}
	public String getCustomerFees() {
		return customerFees;
	}
	public void setCustomerFees(String customerFees) {
		this.customerFees = customerFees;
	}
	public String getShareAllotedfrom() {
		return shareAllotedfrom;
	}
	public void setShareAllotedfrom(String shareAllotedfrom) {
		this.shareAllotedfrom = shareAllotedfrom;
	}
	public String getNoOfShares() {
		return noOfShares;
	}
	public void setNoOfShares(String noOfShares) {
		this.noOfShares = noOfShares;
	}
	public String getShareAmount() {
		return shareAmount;
	}
	public void setShareAmount(String shareAmount) {
		this.shareAmount = shareAmount;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getClientStatusIsActive() {
		return clientStatusIsActive;
	}
	public void setClientStatusIsActive(String clientStatusIsActive) {
		this.clientStatusIsActive = clientStatusIsActive;
	}
	public String getChkNetBanking() {
		return chkNetBanking;
	}
	public void setChkNetBanking(String chkNetBanking) {
		this.chkNetBanking = chkNetBanking;
	}
	public String getChkmobileBanking() {
		return chkmobileBanking;
	}
	public void setChkmobileBanking(String chkmobileBanking) {
		this.chkmobileBanking = chkmobileBanking;
	}
	public String getChkSmsSend() {
		return chkSmsSend;
	}
	public void setChkSmsSend(String chkSmsSend) {
		this.chkSmsSend = chkSmsSend;
	}
	public String getChkMinor() {
		return chkMinor;
	}
	public void setChkMinor(String chkMinor) {
		this.chkMinor = chkMinor;
	}
	public String getPhoto() {
		return photo;
	}
	public void setPhoto(String photo) {
		this.photo = photo;
	}
	public String getSignature() {
		return signature;
	}
	public void setSignature(String signature) {
		this.signature = signature;
	}
	public String getPanCardImage() {
		return panCardImage;
	}
	public void setPanCardImage(String panCardImage) {
		this.panCardImage = panCardImage;
	}
	public String getAadharCardImage() {
		return aadharCardImage;
	}
	public void setAadharCardImage(String aadharCardImage) {
		this.aadharCardImage = aadharCardImage;
	}
	public boolean isVerified() {
		return isVerified;
	}
	public void setVerified(boolean isVerified) {
		this.isVerified = isVerified;
	}
	
	
	public boolean isApproved() {
		return isApproved;
	}
	public void setApproved(boolean isApproved) {
		this.isApproved = isApproved;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	
	
	
      
}
