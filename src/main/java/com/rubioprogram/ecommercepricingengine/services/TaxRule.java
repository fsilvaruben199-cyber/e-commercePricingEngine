package com.rubioprogram.ecommercepricingengine.services;

import com.rubioprogram.ecommercepricingengine.entities.AppliedRule;
import com.rubioprogram.ecommercepricingengine.entities.PriceContext;
import com.rubioprogram.ecommercepricingengine.entities.PricingRule;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
@AllArgsConstructor
public class TaxRule implements PriceRule {
    private final RuleJson ruleJson;

    @Override
    public PriceContext apply(PriceContext priceContext, PricingRule pricingRule) {

        var node = ruleJson.extractJson(pricingRule);

        BigDecimal percentage = new BigDecimal(node.get("percentage").asText());

        priceContext.setProductPrice(priceContext.getProductPrice().multiply(percentage.add(BigDecimal.ONE)).setScale(2, RoundingMode.HALF_DOWN));
        priceContext.setFinalTotalPrice(priceContext.getFinalTotalPrice().multiply(percentage.add(BigDecimal.ONE)).setScale(2, RoundingMode.HALF_DOWN));

        var deltaAmount = priceContext.calculateDelta();
        var appliedRule = new AppliedRule(pricingRule.getName(), pricingRule.getType(),deltaAmount , "Taxa 23%");

        priceContext.addAppliedRule(appliedRule);

        return priceContext;
    }
}
