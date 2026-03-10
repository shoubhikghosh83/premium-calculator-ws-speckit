package com.insurance.premium.rules;

import com.insurance.premium.model.entity.InsuranceApplication;
import com.insurance.premium.util.PremiumConstants;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Rule for applying a surcharge if the address contains the metro keyword.
 */
@Component
public class MetroSurchargeRule implements PremiumRule {
    @Override
    public boolean isApplicable(InsuranceApplication application) {
        return application.getCustomerAddress() != null &&
               application.getCustomerAddress().contains(PremiumConstants.METRO_KEYWORD);
    }

    @Override
    public BigDecimal apply(InsuranceApplication application) {
        if (!isApplicable(application)) {
            return BigDecimal.ZERO;
        }
        BigDecimal base = application.getBasePremium();
        if (base == null) base = BigDecimal.ZERO;
        return base.multiply(BigDecimal.valueOf(PremiumConstants.METRO_SURCHARGE_RATE));
    }
}
