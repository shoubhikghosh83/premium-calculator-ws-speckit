package com.insurance.premium.model.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PremiumCalculationRequestTest {
    @Test
    void testGettersAndSetters() {
        PremiumCalculationRequest req = new PremiumCalculationRequest();
        req.setCustomerName("John");
        req.setCustomerAddress("Addr");
        req.setInsuranceType("Auto");
        assertEquals("John", req.getCustomerName());
        assertEquals("Addr", req.getCustomerAddress());
        assertEquals("Auto", req.getInsuranceType());
    }

    @Test
    void testAllArgsConstructor() {
        PremiumCalculationRequest req = new PremiumCalculationRequest("Jane", "Addr2", "Auto");
        assertEquals("Jane", req.getCustomerName());
        assertEquals("Addr2", req.getCustomerAddress());
        assertEquals("Auto", req.getInsuranceType());
    }
}

