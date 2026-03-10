package com.insurance.premium.model.dto;

import java.math.BigDecimal;

/**
 * DTO for premium calculation response.
 * Contains premium breakdown and calculation details.
 */
public class PremiumCalculationResponse {
    private BigDecimal totalPremium;
    private BigDecimal basePremium;
    private BigDecimal discountAmount;
    private BigDecimal surchargeAmount;
    private CalculationDetails calculation;

    public PremiumCalculationResponse() {}

    public PremiumCalculationResponse(BigDecimal totalPremium, BigDecimal basePremium, BigDecimal discountAmount, BigDecimal surchargeAmount, CalculationDetails calculation) {
        this.totalPremium = totalPremium;
        this.basePremium = basePremium;
        this.discountAmount = discountAmount;
        this.surchargeAmount = surchargeAmount;
        this.calculation = calculation;
    }

    public BigDecimal getTotalPremium() {
        return totalPremium;
    }

    public void setTotalPremium(BigDecimal totalPremium) {
        this.totalPremium = totalPremium;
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

    public CalculationDetails getCalculation() {
        return calculation;
    }

    public void setCalculation(CalculationDetails calculation) {
        this.calculation = calculation;
    }

    /**
     * Inner DTO for calculation details.
     */
    public static class CalculationDetails {
        private Integer nameLength;
        private Boolean nameDiscountApplied;
        private Boolean metroLocationDetected;

        public CalculationDetails() {}

        public CalculationDetails(Integer nameLength, Boolean nameDiscountApplied, Boolean metroLocationDetected) {
            this.nameLength = nameLength;
            this.nameDiscountApplied = nameDiscountApplied;
            this.metroLocationDetected = metroLocationDetected;
        }

        public Integer getNameLength() {
            return nameLength;
        }

        public void setNameLength(Integer nameLength) {
            this.nameLength = nameLength;
        }

        public Boolean getNameDiscountApplied() {
            return nameDiscountApplied;
        }

        public void setNameDiscountApplied(Boolean nameDiscountApplied) {
            this.nameDiscountApplied = nameDiscountApplied;
        }

        public Boolean getMetroLocationDetected() {
            return metroLocationDetected;
        }

        public void setMetroLocationDetected(Boolean metroLocationDetected) {
            this.metroLocationDetected = metroLocationDetected;
        }
    }
}

