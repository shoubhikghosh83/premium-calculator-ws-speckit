package com.insurance.premium.validator;

import com.insurance.premium.util.PremiumConstants;
import org.springframework.stereotype.Component;

/**
 * Validator for insurance type field.
 */
@Component
public class InsuranceTypeValidator {
    public boolean isValid(String insuranceType) {
        return PremiumConstants.INSURANCE_TYPE_AUTO.equals(insuranceType);
    }
}

