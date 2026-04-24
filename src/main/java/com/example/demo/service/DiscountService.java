package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Rule-based discount logic built with a long if/else ladder — ideal for
 * migration to Java 17 switch expressions (arrow form with exhaustive cases).
 */
@Service
public class DiscountService {

    public BigDecimal discountRate(String tier) {
        if (tier == null) {
            return BigDecimal.ZERO;
        } else if (tier.equals("BRONZE")) {
            return new BigDecimal("0.05");
        } else if (tier.equals("SILVER")) {
            return new BigDecimal("0.10");
        } else if (tier.equals("GOLD")) {
            return new BigDecimal("0.15");
        } else if (tier.equals("PLATINUM")) {
            return new BigDecimal("0.20");
        } else if (tier.equals("DIAMOND")) {
            return new BigDecimal("0.25");
        } else {
            return BigDecimal.ZERO;
        }
    }

    public String shippingBand(int weightGrams) {
        // Range-based if/else — could be switch with when-guards (pattern matching preview) or simple if/else
        if (weightGrams < 0) {
            throw new IllegalArgumentException("negative weight");
        } else if (weightGrams < 500) {
            return "LETTER";
        } else if (weightGrams < 2000) {
            return "SMALL_PARCEL";
        } else if (weightGrams < 10000) {
            return "STANDARD_PARCEL";
        } else if (weightGrams < 30000) {
            return "LARGE_PARCEL";
        } else {
            return "FREIGHT";
        }
    }
}
