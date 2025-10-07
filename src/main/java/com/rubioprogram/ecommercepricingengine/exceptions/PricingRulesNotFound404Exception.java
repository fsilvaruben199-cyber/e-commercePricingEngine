package com.rubioprogram.ecommercepricingengine.exceptions;

public class PricingRulesNotFound404Exception extends RuntimeException {
    public PricingRulesNotFound404Exception() {
        super("Pricing rules not found");
    }
}
