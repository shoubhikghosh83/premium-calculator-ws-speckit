package com.insurance.premium.exception;

/**
 * Exception thrown for general premium calculation errors.
 */
public class PremiumCalculationException extends RuntimeException {
    public PremiumCalculationException(String message) {
        super(message);
    }
    public PremiumCalculationException(String message, Throwable cause) {
        super(message, cause);
    }
}

