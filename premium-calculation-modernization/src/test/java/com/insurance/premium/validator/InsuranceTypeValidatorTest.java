package com.insurance.premium.validator;

import com.insurance.premium.util.PremiumConstants;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InsuranceTypeValidatorTest {
    private final InsuranceTypeValidator validator = new InsuranceTypeValidator();

    @Test
    void validTypeReturnsTrue() {
        assertTrue(validator.isValid(PremiumConstants.INSURANCE_TYPE_AUTO));
    }

    @Test
    void invalidTypeReturnsFalse() {
        assertFalse(validator.isValid("Medical"));
        assertFalse(validator.isValid(""));
        assertFalse(validator.isValid(null));
    }
}

