package com.rubioprogram.ecommercepricingengine.services;

import com.rubioprogram.ecommercepricingengine.entities.AppliedRule;
import com.rubioprogram.ecommercepricingengine.entities.PriceContext;
import com.rubioprogram.ecommercepricingengine.entities.PricingRule;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("FIXED")
@AllArgsConstructor
public class FixedAmountDiscountRule implements PriceRule {
    private final RuleJson ruleJson;

    @Override
    public PriceContext apply(PriceContext priceContext, PricingRule pricingRule) {

        var map = ruleJson.convertJsonStringToMap(pricingRule.getConfigJson());

        if(map.get("cupon").equals(priceContext.getCuponCode())){
            var amount = new BigDecimal(map.get("amount"));

            priceContext.subtractToTotalPrice(amount);
            System.out.println(priceContext.getUnitPrice());
            System.out.println(priceContext.getTotalPrice());

            var appliedRule = new AppliedRule(pricingRule.getName(), pricingRule.getType(),
                    amount.negate(), "Applied cupon " +
                    priceContext.getCuponCode() + " -" + amount + "€");

            priceContext.addAppliedRule(appliedRule);

            return priceContext;
        }
        return priceContext;
    }
}
