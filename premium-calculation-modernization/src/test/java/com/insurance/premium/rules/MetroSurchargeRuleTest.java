package com.insurance.premium.rules;

import com.insurance.premium.model.entity.InsuranceApplication;
import com.insurance.premium.util.PremiumConstants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MetroSurchargeRuleTest {
    private MetroSurchargeRule rule;
    private InsuranceApplication app;

    @BeforeEach
    void setUp() {
        rule = new MetroSurchargeRule();
        app = new InsuranceApplication();
        app.setBasePremium(BigDecimal.valueOf(PremiumConstants.BASE_PREMIUM_AUTO));
    }

    @Test
    void appliesSurchargeWhenAddressContainsMetro() {
        app.setCustomerAddress("123 Metro City");
        assertTrue(rule.isApplicable(app));
        BigDecimal surcharge = rule.apply(app);
        assertEquals(0, surcharge.compareTo(BigDecimal.valueOf(500.0)));
    }

    @Test
    void noSurchargeWhenAddressDoesNotContainMetro() {
        app.setCustomerAddress("123 Main St");
        assertFalse(rule.isApplicable(app));
        assertEquals(BigDecimal.ZERO, rule.apply(app));
    }

    @Test
    void noSurchargeWhenAddressIsNull() {
        app.setCustomerAddress(null);
        assertFalse(rule.isApplicable(app));
        assertEquals(BigDecimal.ZERO, rule.apply(app));
    }
}
