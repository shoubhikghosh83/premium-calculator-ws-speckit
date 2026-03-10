package com.insurance.premium.rules;

import com.insurance.premium.model.entity.InsuranceApplication;
import com.insurance.premium.util.PremiumConstants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PremiumCalculatorTest {
    private NameDiscountRule nameDiscountRule;
    private MetroSurchargeRule metroSurchargeRule;
    private PremiumCalculator calculator;
    private InsuranceApplication app;

    @BeforeEach
    void setUp() {
        nameDiscountRule = Mockito.spy(new NameDiscountRule());
        metroSurchargeRule = Mockito.spy(new MetroSurchargeRule());
        calculator = new PremiumCalculator(nameDiscountRule, metroSurchargeRule);
        app = new InsuranceApplication();
        app.setCustomerName("Alexanderson");
        app.setCustomerAddress("123 Metro City");
        app.setInsuranceType(PremiumConstants.INSURANCE_TYPE_AUTO);
    }

    @Test
    void calculatesPremiumWithBothModifiers() {
        calculator.calculate(app);
        assertEquals(BigDecimal.valueOf(5000.00), app.getBasePremium());
        assertEquals(0, app.getDiscountAmount().compareTo(BigDecimal.valueOf(250.0)));
        assertEquals(0, app.getSurchargeAmount().compareTo(BigDecimal.valueOf(500.0)));
        assertEquals(0, app.getTotalPremium().compareTo(BigDecimal.valueOf(5250.0)));
    }

    @Test
    void calculatesPremiumWithNoModifiers() {
        app.setCustomerName("John");
        app.setCustomerAddress("123 Main St");
        calculator.calculate(app);
        assertEquals(BigDecimal.valueOf(5000.00), app.getBasePremium());
        assertEquals(BigDecimal.ZERO, app.getDiscountAmount());
        assertEquals(BigDecimal.ZERO, app.getSurchargeAmount());
        assertEquals(BigDecimal.valueOf(5000.00), app.getTotalPremium());
    }
}
