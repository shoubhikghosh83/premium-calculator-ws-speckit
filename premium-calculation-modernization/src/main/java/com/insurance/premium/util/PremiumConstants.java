package com.insurance.premium.util;

/**
 * Constants for premium calculation rules and values.
 */
public class PremiumConstants {
    public static final String INSURANCE_TYPE_AUTO = "Auto";
    public static final int NAME_LENGTH_DISCOUNT_THRESHOLD = 10;
    public static final double NAME_LENGTH_DISCOUNT_RATE = 0.05;
    public static final double METRO_SURCHARGE_RATE = 0.10;
    public static final String METRO_KEYWORD = "Metro";
    public static final double BASE_PREMIUM_AUTO = 5000.00;
    private PremiumConstants() {}
}

