package com.insurance.premium.rules;

import com.insurance.premium.model.entity.InsuranceApplication;
import java.math.BigDecimal;

/**
 * Interface for premium calculation rules.
 */
public interface PremiumRule {
    /**
     * Applies the rule to the insurance application and returns the calculated amount (discount or surcharge).
     * @param application the insurance application
     * @return the calculated amount (positive for surcharge, negative for discount, zero if not applicable)
     */
    BigDecimal apply(InsuranceApplication application);

    /**
     * Checks if the rule is applicable to the given insurance application.
     * @param application the insurance application
     * @return true if applicable, false otherwise
     */
    boolean isApplicable(InsuranceApplication application);
}

