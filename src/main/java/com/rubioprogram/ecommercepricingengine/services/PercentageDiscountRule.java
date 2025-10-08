package com.rubioprogram.ecommercepricingengine.services;

import com.rubioprogram.ecommercepricingengine.entities.AppliedRule;
import com.rubioprogram.ecommercepricingengine.entities.PriceContext;
import com.rubioprogram.ecommercepricingengine.entities.PricingRule;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.MessageFormat;

@Component("PERCENTAGE")
@AllArgsConstructor
public class PercentageDiscountRule implements PriceRule {
    private final RuleJson ruleJson;

    @Override
    public PriceContext apply(PriceContext priceContext, PricingRule pricingRule) {
        var map = ruleJson.convertJsonStringToMap(pricingRule.getConfigJson());
        int minQuantity = map.containsKey("minQuantity") ? Integer.parseInt(map.get("minQuantity")) : 1;

        if (priceContext.getQuantity() < minQuantity) {
            return priceContext;
        }

        BigDecimal percentage = new BigDecimal(map.get("percentage"));

        BigDecimal initialTotalPrice = priceContext.getTotalPrice();
        priceContext.applyPercentageDiscount(percentage);


        BigDecimal deltaAmount = priceContext.getTotalPrice().subtract(initialTotalPrice);

        var appliedRule = new AppliedRule(pricingRule.getName(), pricingRule.getType(), deltaAmount, MessageFormat.format("Applied {0}% off.", percentage.multiply(BigDecimal.valueOf(100))));

        priceContext.addAppliedRule(appliedRule);

        return priceContext;
    }
}
