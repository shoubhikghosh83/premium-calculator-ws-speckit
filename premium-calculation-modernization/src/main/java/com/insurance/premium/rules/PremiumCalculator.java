package com.insurance.premium.rules;

import com.insurance.premium.model.entity.InsuranceApplication;
import com.insurance.premium.util.PremiumConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Orchestrates the application of premium rules in sequence.
 */
@Component
public class PremiumCalculator {
    private final NameDiscountRule nameDiscountRule;
    private final MetroSurchargeRule metroSurchargeRule;

    @Autowired
    public PremiumCalculator(NameDiscountRule nameDiscountRule, MetroSurchargeRule metroSurchargeRule) {
        this.nameDiscountRule = nameDiscountRule;
        this.metroSurchargeRule = metroSurchargeRule;
    }

    /**
     * Calculates the premium for the given insurance application.
     * Applies rules in order: base → discount → surcharge.
     * @param application the insurance application
     */
    public void calculate(InsuranceApplication application) {
        // Set base premium
        application.setBasePremium(BigDecimal.valueOf(PremiumConstants.BASE_PREMIUM_AUTO));

        // Apply name discount
        BigDecimal discount = nameDiscountRule.apply(application);
        application.setDiscountAmount(discount);

        // Apply metro surcharge
        BigDecimal surcharge = metroSurchargeRule.apply(application);
        application.setSurchargeAmount(surcharge);

        // Calculate total premium: base - discount + surcharge
        BigDecimal total = application.getBasePremium()
                .subtract(discount)
                .add(surcharge);
        application.setTotalPremium(total);
    }
}

