package com.insurance.premium.model.dto;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PremiumCalculationResponseTest {
    @Test
    void testGettersAndSetters() {
        PremiumCalculationResponse.CalculationDetails details = new PremiumCalculationResponse.CalculationDetails(5, true, false);
        PremiumCalculationResponse resp = new PremiumCalculationResponse();
        resp.setTotalPremium(BigDecimal.valueOf(100));
        resp.setBasePremium(BigDecimal.valueOf(90));
        resp.setDiscountAmount(BigDecimal.valueOf(5));
        resp.setSurchargeAmount(BigDecimal.valueOf(15));
        resp.setCalculation(details);
        assertEquals(BigDecimal.valueOf(100), resp.getTotalPremium());
        assertEquals(BigDecimal.valueOf(90), resp.getBasePremium());
        assertEquals(BigDecimal.valueOf(5), resp.getDiscountAmount());
        assertEquals(BigDecimal.valueOf(15), resp.getSurchargeAmount());
        assertEquals(details, resp.getCalculation());
    }

    @Test
    void testCalculationDetails() {
        PremiumCalculationResponse.CalculationDetails details = new PremiumCalculationResponse.CalculationDetails();
        details.setNameLength(10);
        details.setNameDiscountApplied(true);
        details.setMetroLocationDetected(false);
        assertEquals(10, details.getNameLength());
        assertTrue(details.getNameDiscountApplied());
        assertFalse(details.getMetroLocationDetected());
    }
}

