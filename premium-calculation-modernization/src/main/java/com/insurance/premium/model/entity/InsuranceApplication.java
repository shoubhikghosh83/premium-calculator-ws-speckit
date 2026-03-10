package com.insurance.premium.model.entity;

import java.math.BigDecimal;

/**
 * Entity representing an insurance application (for future persistence).
 */
public class InsuranceApplication {
    private String customerName;
    private String customerAddress;
    private String insuranceType;
    private BigDecimal basePremium;
    private BigDecimal discountAmount;
    private BigDecimal surchargeAmount;
    private BigDecimal totalPremium;

    public InsuranceApplication() {}

    public InsuranceApplication(String customerName, String customerAddress, String insuranceType, BigDecimal basePremium, BigDecimal discountAmount, BigDecimal surchargeAmount, BigDecimal totalPremium) {
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.insuranceType = insuranceType;
        this.basePremium = basePremium;
        this.discountAmount = discountAmount;
        this.surchargeAmount = surchargeAmount;
        this.totalPremium = totalPremium;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public BigDecimal getBasePremium() {
        return basePremium;
    }

    public void setBasePremium(BigDecimal basePremium) {
        this.basePremium = basePremium;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }

    public BigDecimal getSurchargeAmount() {
        return surchargeAmount;
    }

    public void setSurchargeAmount(BigDecimal surchargeAmount) {
        this.surchargeAmount = surchargeAmount;
    }

    public BigDecimal getTotalPremium() {
        return totalPremium;
    }

    public void setTotalPremium(BigDecimal totalPremium) {
        this.totalPremium = totalPremium;
    }
}

