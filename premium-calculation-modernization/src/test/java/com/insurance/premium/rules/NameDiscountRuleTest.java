package com.insurance.premium.rules;

import com.insurance.premium.model.entity.InsuranceApplication;
import com.insurance.premium.util.PremiumConstants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class NameDiscountRuleTest {
    private NameDiscountRule rule;
    private InsuranceApplication app;

    @BeforeEach
    void setUp() {
        rule = new NameDiscountRule();
        app = new InsuranceApplication();
        app.setBasePremium(BigDecimal.valueOf(PremiumConstants.BASE_PREMIUM_AUTO));
    }

    @Test
    void appliesDiscountWhenNameLengthGreaterThanThreshold() {
        app.setCustomerName("Alexanderson"); // length > 10
        assertTrue(rule.isApplicable(app));
        BigDecimal discount = rule.apply(app);
        assertEquals(0, discount.compareTo(BigDecimal.valueOf(250.0)));
    }

    @Test
    void noDiscountWhenNameLengthAtThreshold() {
        app.setCustomerName("ABCDEFGHIJ"); // length = 10
        assertFalse(rule.isApplicable(app));
        assertEquals(BigDecimal.ZERO, rule.apply(app));
    }

    @Test
    void noDiscountWhenNameIsNull() {
        app.setCustomerName(null);
        assertFalse(rule.isApplicable(app));
        assertEquals(BigDecimal.ZERO, rule.apply(app));
    }
}
