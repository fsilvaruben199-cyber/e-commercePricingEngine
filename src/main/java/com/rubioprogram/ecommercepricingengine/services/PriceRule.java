package com.rubioprogram.ecommercepricingengine.services;

import com.rubioprogram.ecommercepricingengine.entities.PriceContext;
import com.rubioprogram.ecommercepricingengine.entities.PricingRule;

public interface PriceRule {
    PriceContext apply(PriceContext priceContext, PricingRule pricingRule);
}
