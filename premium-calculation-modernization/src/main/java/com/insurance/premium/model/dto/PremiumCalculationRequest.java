package com.insurance.premium.model.dto;

/**
 * DTO for premium calculation request.
 * Contains customer and insurance details.
 */
public class PremiumCalculationRequest {
    private String customerName;
    private String customerAddress;
    private String insuranceType;

    public PremiumCalculationRequest() {}

    public PremiumCalculationRequest(String customerName, String customerAddress, String insuranceType) {
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.insuranceType = insuranceType;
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
}

