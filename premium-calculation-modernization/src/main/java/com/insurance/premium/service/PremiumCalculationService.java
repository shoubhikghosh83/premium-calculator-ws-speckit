package com.insurance.premium.service;

import com.insurance.premium.model.dto.PremiumCalculationRequest;
import com.insurance.premium.model.dto.PremiumCalculationResponse;

/**
 * Service interface for premium calculation.
 */
public interface PremiumCalculationService {
    PremiumCalculationResponse calculatePremium(PremiumCalculationRequest request);
}

