package com.rubioprogram.ecommercepricingengine.services;

import com.rubioprogram.ecommercepricingengine.entities.AppliedRule;
import com.rubioprogram.ecommercepricingengine.entities.PriceContext;
import com.rubioprogram.ecommercepricingengine.entities.PricingRule;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component("TAX")
@AllArgsConstructor
public class TaxRule implements PriceRule {
    private final RuleJson ruleJson;

    /**
     * Apply the pricing rules to priceContext object.
     * @param priceContext - object with data of pricing
     * @param pricingRule - object of pricing rule
     * @return PriceContext object
     */
    @Override
    public PriceContext apply(PriceContext priceContext, PricingRule pricingRule) {

        var map = ruleJson.convertJsonStringToMap(pricingRule.getConfigJson());

        BigDecimal percentage = new BigDecimal(map.getOrDefault("percentage","0"));
        BigDecimal initialTotalPrice = priceContext.getTotalPrice();

        priceContext.setUnitPrice(priceContext.getUnitPrice().multiply(percentage.add(BigDecimal.ONE)).setScale(2, RoundingMode.HALF_UP));
        priceContext.setTotalPrice(priceContext.getTotalPrice().multiply(percentage.add(BigDecimal.ONE)).setScale(2, RoundingMode.HALF_UP));

        var deltaAmount = priceContext.getTotalPrice().subtract(initialTotalPrice);
        var appliedRule = new AppliedRule(pricingRule.getName(), pricingRule.getType(),deltaAmount , "Taxa 23%");

        priceContext.addAppliedRule(appliedRule);

        return priceContext;
    }
}
