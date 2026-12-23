
package com.society.application.model;

import java.math.BigDecimal;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "mis_deposit")
public class MISDeposit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private BigDecimal minimumAmount;
    private BigDecimal interestRate;
    private String termMode;
    private Integer term;
    private BigDecimal commNew;
    private BigDecimal commRenew;
    private String compoundInterval;

    // Additional Fields
    private BigDecimal totalDeposit;
    private BigDecimal interest;
    private BigDecimal maturityAmount;
    private Boolean flexi;
    private Integer grace;
    private BigDecimal latefine;
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public BigDecimal getMinimumAmount() {
        return minimumAmount;
    }

    public void setMinimumAmount(BigDecimal minimumAmount) {
        this.minimumAmount = minimumAmount;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public String getTermMode() {
        return termMode;
    }

    public void setTermMode(String termMode) {
        this.termMode = termMode;
    }

    public Integer getTerm() {
        return term;
    }

    public void setTerm(Integer term) {
        this.term = term;
    }

    public BigDecimal getCommNew() {
        return commNew;
    }

    public void setCommNew(BigDecimal commNew) {
        this.commNew = commNew;
    }

    public BigDecimal getCommRenew() {
        return commRenew;
    }

    public void setCommRenew(BigDecimal commRenew) {
        this.commRenew = commRenew;
    }

    public String getCompoundInterval() {
        return compoundInterval;
    }

    public void setCompoundInterval(String compoundInterval) {
        this.compoundInterval = compoundInterval;
    }

    public BigDecimal getTotalDeposit() {
        return totalDeposit;
    }

    public void setTotalDeposit(BigDecimal totalDeposit) {
        this.totalDeposit = totalDeposit;
    }

    public BigDecimal getInterest() {
        return interest;
    }

    public void setInterest(BigDecimal interest) {
        this.interest = interest;
    }

    public BigDecimal getMaturityAmount() {
        return maturityAmount;
    }

    public void setMaturityAmount(BigDecimal maturityAmount) {
        this.maturityAmount = maturityAmount;
    }

    public Boolean getFlexi() {
        return flexi;
    }

    public void setFlexi(Boolean flexi) {
        this.flexi = flexi;
    }

    public Integer getGrace() {
        return grace;
    }

    public void setGrace(Integer grace) {
        this.grace = grace;
    }

    public BigDecimal getLatefine() {
        return latefine;
    }

    public void setLatefine(BigDecimal latefine) {
        this.latefine = latefine;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
