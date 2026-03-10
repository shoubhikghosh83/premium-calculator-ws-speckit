package com.insurance.premium.validator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerNameValidatorTest {
    private final CustomerNameValidator validator = new CustomerNameValidator();

    @Test
    void validNameReturnsTrue() {
        assertTrue(validator.isValid("John Doe"));
    }

    @Test
    void nullNameReturnsFalse() {
        assertFalse(validator.isValid(null));
    }

    @Test
    void emptyNameReturnsFalse() {
        assertFalse(validator.isValid("   "));
    }
}

