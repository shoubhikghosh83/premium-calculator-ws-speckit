package com.insurance.premium.rules;

import com.insurance.premium.model.entity.InsuranceApplication;
import com.insurance.premium.util.PremiumConstants;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Rule for applying a discount if the customer's name length exceeds the threshold.
 */
@Component
public class NameDiscountRule implements PremiumRule {
    @Override
    public boolean isApplicable(InsuranceApplication application) {
        return application.getCustomerName() != null &&
               application.getCustomerName().length() > PremiumConstants.NAME_LENGTH_DISCOUNT_THRESHOLD;
    }

    @Override
    public BigDecimal apply(InsuranceApplication application) {
        if (!isApplicable(application)) {
            return BigDecimal.ZERO;
        }
        BigDecimal base = application.getBasePremium();
        if (base == null) base = BigDecimal.ZERO;
        return base.multiply(BigDecimal.valueOf(PremiumConstants.NAME_LENGTH_DISCOUNT_RATE));
    }
}
