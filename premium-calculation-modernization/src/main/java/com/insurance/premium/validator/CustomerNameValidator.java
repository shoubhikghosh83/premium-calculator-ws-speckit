package com.insurance.premium.validator;

import org.springframework.stereotype.Component;

/**
 * Validator for customer name field.
 */
@Component
public class CustomerNameValidator {
    public boolean isValid(String name) {
        return name != null && !name.trim().isEmpty();
    }
}

