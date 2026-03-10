package com.insurance.premium.service;

import com.insurance.premium.exception.ValidationException;
import com.insurance.premium.model.dto.PremiumCalculationRequest;
import com.insurance.premium.model.dto.PremiumCalculationResponse;
import com.insurance.premium.model.entity.InsuranceApplication;
import com.insurance.premium.rules.PremiumCalculator;
import com.insurance.premium.util.PremiumConstants;
import com.insurance.premium.validator.CustomerAddressValidator;
import com.insurance.premium.validator.CustomerNameValidator;
import com.insurance.premium.validator.InsuranceTypeValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PremiumCalculationServiceImplTest {
    private PremiumCalculator premiumCalculator;
    private CustomerNameValidator nameValidator;
    private CustomerAddressValidator addressValidator;
    private InsuranceTypeValidator typeValidator;
    private PremiumCalculationServiceImpl service;

    @BeforeEach
    void setUp() {
        premiumCalculator = mock(PremiumCalculator.class);
        nameValidator = mock(CustomerNameValidator.class);
        addressValidator = mock(CustomerAddressValidator.class);
        typeValidator = mock(InsuranceTypeValidator.class);
        service = new PremiumCalculationServiceImpl(premiumCalculator, nameValidator, addressValidator, typeValidator);
    }

    @Test
    void throwsValidationExceptionForInvalidInput() {
        when(nameValidator.isValid(any())).thenReturn(false);
        when(addressValidator.isValid(any())).thenReturn(false);
        when(typeValidator.isValid(any())).thenReturn(false);
        PremiumCalculationRequest req = new PremiumCalculationRequest("", "", "");
        assertThrows(ValidationException.class, () -> service.calculatePremium(req));
    }

    @Test
    void returnsResponseForValidInput() {
        when(nameValidator.isValid(any())).thenReturn(true);
        when(addressValidator.isValid(any())).thenReturn(true);
        when(typeValidator.isValid(any())).thenReturn(true);
        doAnswer(invocation -> {
            InsuranceApplication app = invocation.getArgument(0);
            app.setBasePremium(BigDecimal.valueOf(PremiumConstants.BASE_PREMIUM_AUTO));
            app.setDiscountAmount(BigDecimal.valueOf(250.00));
            app.setSurchargeAmount(BigDecimal.valueOf(500.00));
            app.setTotalPremium(BigDecimal.valueOf(5250.00));
            return null;
        }).when(premiumCalculator).calculate(any(InsuranceApplication.class));
        PremiumCalculationRequest req = new PremiumCalculationRequest("Alexanderson", "123 Metro City", PremiumConstants.INSURANCE_TYPE_AUTO);
        PremiumCalculationResponse resp = service.calculatePremium(req);
        assertEquals(BigDecimal.valueOf(5250.00), resp.getTotalPremium());
        assertEquals(BigDecimal.valueOf(250.00), resp.getDiscountAmount());
        assertEquals(BigDecimal.valueOf(500.00), resp.getSurchargeAmount());
    }
}

