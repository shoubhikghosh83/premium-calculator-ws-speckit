package com.insurance.premium.validator;

import org.springframework.stereotype.Component;

/**
 * Validator for customer address field.
 */
@Component
public class CustomerAddressValidator {
    public boolean isValid(String address) {
        return address != null && !address.trim().isEmpty();
    }
}

