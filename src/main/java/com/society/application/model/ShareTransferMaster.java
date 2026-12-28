package com.society.application.model;

import javax.annotation.Generated;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Transient;

@Entity
public class ShareTransferMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String memberNoFrom;
	private String memberNoTo;
	private String memberNameFrom;
	private String memberNameTo;
	private String certificateNoFrom;
	private String certificateNoTo;
	private String noOfShare;
	private String shareAmount;
	private String transferDate;
	private String transferAmount;
	private String shareTransfer;
	private String reamingNoOfShare;
	private String previousNoOfShare;
	private String totalShare;
	private String createdBy;
	private String createdDt;
	private String flag;
	private String totalAmount;
	private String reamingShareAmount;
	private String voucherNo;
	private String transferType;
	private String sourceType;
	private String branchName;
	private String faceValue;
	private String shareSerialNo;
	private String previousBalance;
	private String membershipDate;
	private String paymode;
	private String bankOrCash;
	private String bankAccountNo;
	private String sbAccountNo;
	private String remarks;
	private String status;
	private String updatedDt;

	@Transient
	private String memberNo;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getMemberNoFrom() {
		return memberNoFrom;
	}

	public void setMemberNoFrom(String memberNoFrom) {
		this.memberNoFrom = memberNoFrom;
	}

	public String getMemberNoTo() {
		return memberNoTo;
	}

	public void setMemberNoTo(String memberNoTo) {
		this.memberNoTo = memberNoTo;
	}

	public String getMemberNameFrom() {
		return memberNameFrom;
	}

	public void setMemberNameFrom(String memberNameFrom) {
		this.memberNameFrom = memberNameFrom;
	}

	public String getMemberNameTo() {
		return memberNameTo;
	}

	public void setMemberNameTo(String memberNameTo) {
		this.memberNameTo = memberNameTo;
	}

	public String getCertificateNoFrom() {
		return certificateNoFrom;
	}

	public void setCertificateNoFrom(String certificateNoFrom) {
		this.certificateNoFrom = certificateNoFrom;
	}

	public String getCertificateNoTo() {
		return certificateNoTo;
	}

	public void setCertificateNoTo(String certificateNoTo) {
		this.certificateNoTo = certificateNoTo;
	}

	public String getTransferDate() {
		return transferDate;
	}

	public void setTransferDate(String transferDate) {
		this.transferDate = transferDate;
	}

	public String getNoOfShare() {
		return noOfShare;
	}

	public void setNoOfShare(String noOfShare) {
		this.noOfShare = noOfShare;
	}

	public String getTransferAmount() {
		return transferAmount;
	}

	public void setTransferAmount(String transferAmount) {
		this.transferAmount = transferAmount;
	}

	public String getShareAmount() {
		return shareAmount;
	}

	public void setShareAmount(String shareAmount) {
		this.shareAmount = shareAmount;
	}

	public String getShareTransfer() {
		return shareTransfer;
	}

	public void setShareTransfer(String shareTransfer) {
		this.shareTransfer = shareTransfer;
	}

	public String getMemberNo() {
		return memberNo;
	}

	public void setMemberNo(String memberNo) {
		this.memberNo = memberNo;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDt() {
		return createdDt;
	}

	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getReamingNoOfShare() {
		return reamingNoOfShare;
	}

	public void setReamingNoOfShare(String reamingNoOfShare) {
		this.reamingNoOfShare = reamingNoOfShare;
	}

	public String getTotalShare() {
		return totalShare;
	}

	public void setTotalShare(String totalShare) {
		this.totalShare = totalShare;
	}

	public String getPreviousNoOfShare() {
		return previousNoOfShare;
	}

	public void setPreviousNoOfShare(String previousNoOfShare) {
		this.previousNoOfShare = previousNoOfShare;
	}

	public String getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getReamingShareAmount() {
		return reamingShareAmount;
	}

	public void setReamingShareAmount(String reamingShareAmount) {
		this.reamingShareAmount = reamingShareAmount;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public String getTransferType() {
		return transferType;
	}

	public void setTransferType(String transferType) {
		this.transferType = transferType;
	}

	public String getSourceType() {
		return sourceType;
	}

	public void setSourceType(String sourceType) {
		this.sourceType = sourceType;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getFaceValue() {
		return faceValue;
	}

	public void setFaceValue(String faceValue) {
		this.faceValue = faceValue;
	}

	public String getShareSerialNo() {
		return shareSerialNo;
	}

	public void setShareSerialNo(String shareSerialNo) {
		this.shareSerialNo = shareSerialNo;
	}

	public String getPreviousBalance() {
		return previousBalance;
	}

	public void setPreviousBalance(String previousBalance) {
		this.previousBalance = previousBalance;
	}

	public String getMembershipDate() {
		return membershipDate;
	}

	public void setMembershipDate(String membershipDate) {
		this.membershipDate = membershipDate;
	}

	public String getPaymode() {
		return paymode;
	}

	public void setPaymode(String paymode) {
		this.paymode = paymode;
	}

	public String getBankOrCash() {
		return bankOrCash;
	}

	public void setBankOrCash(String bankOrCash) {
		this.bankOrCash = bankOrCash;
	}

	public String getBankAccountNo() {
		return bankAccountNo;
	}

	public void setBankAccountNo(String bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}

	public String getSbAccountNo() {
		return sbAccountNo;
	}

	public void setSbAccountNo(String sbAccountNo) {
		this.sbAccountNo = sbAccountNo;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUpdatedDt() {
		return updatedDt;
	}

	public void setUpdatedDt(String updatedDt) {
		this.updatedDt = updatedDt;
	}

}
