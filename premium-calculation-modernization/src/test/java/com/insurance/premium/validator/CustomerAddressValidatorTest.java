package com.insurance.premium.validator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerAddressValidatorTest {
    private final CustomerAddressValidator validator = new CustomerAddressValidator();

    @Test
    void validAddressReturnsTrue() {
        assertTrue(validator.isValid("123 Main St"));
    }

    @Test
    void nullAddressReturnsFalse() {
        assertFalse(validator.isValid(null));
    }

    @Test
    void emptyAddressReturnsFalse() {
        assertFalse(validator.isValid("   "));
    }
}

