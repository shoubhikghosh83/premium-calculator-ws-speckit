package com.insurance.premium.service;

import com.insurance.premium.exception.ValidationException;
import com.insurance.premium.model.dto.PremiumCalculationRequest;
import com.insurance.premium.model.dto.PremiumCalculationResponse;
import com.insurance.premium.model.dto.PremiumCalculationResponse.CalculationDetails;
import com.insurance.premium.model.entity.InsuranceApplication;
import com.insurance.premium.model.error.FieldError;
import com.insurance.premium.rules.PremiumCalculator;
import com.insurance.premium.util.PremiumConstants;
import com.insurance.premium.validator.CustomerAddressValidator;
import com.insurance.premium.validator.CustomerNameValidator;
import com.insurance.premium.validator.InsuranceTypeValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class PremiumCalculationServiceImpl implements PremiumCalculationService {
    private final PremiumCalculator premiumCalculator;
    private final CustomerNameValidator nameValidator;
    private final CustomerAddressValidator addressValidator;
    private final InsuranceTypeValidator typeValidator;

    @Autowired
    public PremiumCalculationServiceImpl(
            PremiumCalculator premiumCalculator,
            CustomerNameValidator nameValidator,
            CustomerAddressValidator addressValidator,
            InsuranceTypeValidator typeValidator) {
        this.premiumCalculator = premiumCalculator;
        this.nameValidator = nameValidator;
        this.addressValidator = addressValidator;
        this.typeValidator = typeValidator;
    }

    @Override
    public PremiumCalculationResponse calculatePremium(PremiumCalculationRequest request) {
        List<FieldError> errors = new ArrayList<>();
        if (!nameValidator.isValid(request.getCustomerName())) {
            errors.add(new FieldError("customerName", "Customer name is required"));
        }
        if (!addressValidator.isValid(request.getCustomerAddress())) {
            errors.add(new FieldError("customerAddress", "Customer address is required"));
        }
        if (!typeValidator.isValid(request.getInsuranceType())) {
            errors.add(new FieldError("insuranceType", "Insurance type must be 'Auto'"));
        }
        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }

        InsuranceApplication application = new InsuranceApplication();
        application.setCustomerName(request.getCustomerName());
        application.setCustomerAddress(request.getCustomerAddress());
        application.setInsuranceType(request.getInsuranceType());

        premiumCalculator.calculate(application);

        CalculationDetails details = new CalculationDetails(
                application.getCustomerName() != null ? application.getCustomerName().length() : 0,
                application.getDiscountAmount() != null && application.getDiscountAmount().compareTo(BigDecimal.ZERO) > 0,
                application.getCustomerAddress() != null && application.getCustomerAddress().contains(PremiumConstants.METRO_KEYWORD)
        );

        return new PremiumCalculationResponse(
                application.getTotalPremium(),
                application.getBasePremium(),
                application.getDiscountAmount(),
                application.getSurchargeAmount(),
                details
        );
    }
}

