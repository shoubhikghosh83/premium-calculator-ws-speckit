package com.insurance.premium.controller;

import com.insurance.premium.model.dto.PremiumCalculationRequest;
import com.insurance.premium.model.dto.PremiumCalculationResponse;
import com.insurance.premium.model.error.ErrorResponse;
import com.insurance.premium.exception.ValidationException;
import com.insurance.premium.service.PremiumCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
@RequestMapping("/api/v1/premium")
public class PremiumCalculationController {
    private final PremiumCalculationService premiumCalculationService;

    @Autowired
    public PremiumCalculationController(PremiumCalculationService premiumCalculationService) {
        this.premiumCalculationService = premiumCalculationService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<PremiumCalculationResponse> calculatePremium(@RequestBody PremiumCalculationRequest request) {
        PremiumCalculationResponse response = premiumCalculationService.calculatePremium(request);
        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(ValidationException ex) {
        ErrorResponse error = new ErrorResponse("VALIDATION_ERROR", "Validation failed", ex.getErrors());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {
        ErrorResponse error = new ErrorResponse("INTERNAL_ERROR", ex.getMessage(), Collections.emptyList());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}

