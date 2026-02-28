package com.society.application.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class SavingScheme {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	private String schemeName;
	private String annualROI;
	private String minOpeningAmount;
    private String monthlyAvgBal;
    private String lockInBalance;
    private String smsCharges;
    private String smsInterval;
    private String freeIfscCollectionpm;
    private String freeTransferspm;
	private String singleTxnLimit;
	private String dailyMaxLimit;
	private String weeklyMaxLimit;
	private String monthlyMaxLimit;
	private String serviceCharges;
	private String serviceInterval;
	private String cardCharge;
	private String cardLimitMonthly;
	private String cardTotalLimitYearly;

	private String createdBy;
	private String CreatedDt;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSchemeName() {
		return schemeName;
	}
	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}
	public String getAnnualROI() {
		return annualROI;
	}
	public void setAnnualROI(String annualROI) {
		this.annualROI = annualROI;
	}
	public String getMinOpeningAmount() {
		return minOpeningAmount;
	}
	public void setMinOpeningAmount(String minOpeningAmount) {
		this.minOpeningAmount = minOpeningAmount;
	}
	public String getMonthlyAvgBal() {
		return monthlyAvgBal;
	}
	public void setMonthlyAvgBal(String monthlyAvgBal) {
		this.monthlyAvgBal = monthlyAvgBal;
	}
	
	public String getLockInBalance() {
		return lockInBalance;
	}
	public void setLockInBalance(String lockInBalance) {
		this.lockInBalance = lockInBalance;
	}
	public String getSmsCharges() {
		return smsCharges;
	}
	public void setSmsCharges(String smsCharges) {
		this.smsCharges = smsCharges;
	}
	public String getSmsInterval() {
		return smsInterval;
	}
	public void setSmsInterval(String smsInterval) {
		this.smsInterval = smsInterval;
	}
	public String getFreeIfscCollectionpm() {
		return freeIfscCollectionpm;
	}
	public void setFreeIfscCollectionpm(String freeIfscCollectionpm) {
		this.freeIfscCollectionpm = freeIfscCollectionpm;
	}
	public String getFreeTransferspm() {
		return freeTransferspm;
	}
	public void setFreeTransferspm(String freeTransferspm) {
		this.freeTransferspm = freeTransferspm;
	}
	public String getSingleTxnLimit() {
		return singleTxnLimit;
	}
	public void setSingleTxnLimit(String singleTxnLimit) {
		this.singleTxnLimit = singleTxnLimit;
	}
	public String getDailyMaxLimit() {
		return dailyMaxLimit;
	}
	public void setDailyMaxLimit(String dailyMaxLimit) {
		this.dailyMaxLimit = dailyMaxLimit;
	}
	public String getWeeklyMaxLimit() {
		return weeklyMaxLimit;
	}
	public void setWeeklyMaxLimit(String weeklyMaxLimit) {
		this.weeklyMaxLimit = weeklyMaxLimit;
	}
	public String getMonthlyMaxLimit() {
		return monthlyMaxLimit;
	}
	public void setMonthlyMaxLimit(String monthlyMaxLimit) {
		this.monthlyMaxLimit = monthlyMaxLimit;
	}
	public String getServiceCharges() {
		return serviceCharges;
	}
	public void setServiceCharges(String serviceCharges) {
		this.serviceCharges = serviceCharges;
	}
	public String getServiceInterval() {
		return serviceInterval;
	}
	public void setServiceInterval(String serviceInterval) {
		this.serviceInterval = serviceInterval;
	}
	public String getCardCharge() {
		return cardCharge;
	}
	public void setCardCharge(String cardCharge) {
		this.cardCharge = cardCharge;
	}
	public String getCardLimitMonthly() {
		return cardLimitMonthly;
	}
	public void setCardLimitMonthly(String cardLimitMonthly) {
		this.cardLimitMonthly = cardLimitMonthly;
	}
	public String getCardTotalLimitYearly() {
		return cardTotalLimitYearly;
	}
	public void setCardTotalLimitYearly(String cardTotalLimitYearly) {
		this.cardTotalLimitYearly = cardTotalLimitYearly;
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
