package com.rubioprogram.ecommercepricingengine.services;

import com.rubioprogram.ecommercepricingengine.dtos.PriceRequest;
import com.rubioprogram.ecommercepricingengine.dtos.PriceResponse;
import com.rubioprogram.ecommercepricingengine.entities.CustomerGroup;
import com.rubioprogram.ecommercepricingengine.entities.PriceContext;
import com.rubioprogram.ecommercepricingengine.exceptions.PricingRulesNotFound404Exception;
import com.rubioprogram.ecommercepricingengine.exceptions.ProductNotFound404Exception;
import com.rubioprogram.ecommercepricingengine.mappers.AppliedRuleMapper;
import com.rubioprogram.ecommercepricingengine.repositories.PricingRuleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.rubioprogram.ecommercepricingengine.repositories.ProductRepository;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class PricingService {
    private final ProductRepository productRepository;
    private final PricingRuleRepository pricingRuleRepository;
    private final AppliedRuleMapper appliedRuleMapper;
    private final TaxRule taxRule;
    private final FixedAmountDiscountRule fixedAmountDiscountRule;

    public PriceResponse calculatePrice(PriceRequest request){
        var product = productRepository.findById(request.getProductId()).orElse(null);
        if (product == null){
            throw new ProductNotFound404Exception();
        }

        CustomerGroup group = request.getCustomerGroup() != null ? CustomerGroup.valueOf(request.getCustomerGroup()): null;

        var priceContext = PriceContext.builder()
                .product(product)
                .quantity(request.getQuantity())
                .customerGroup(group)
                .cuponCode(request.getCuponCode())
                .unitPrice(product.getBasePrice())
                .totalPrice(product.getBasePrice().multiply(BigDecimal.valueOf(request.getQuantity())))
                .build();

        var pricingRule = pricingRuleRepository.findById(1L).orElse(null);
        if (pricingRule == null){
            throw new PricingRulesNotFound404Exception();
        }

        var pricingRule2 = pricingRuleRepository.findById(2L).orElse(null);
        if (pricingRule2 == null){
            throw new PricingRulesNotFound404Exception();
        }

        priceContext = fixedAmountDiscountRule.apply(priceContext, pricingRule2);
        System.out.println(priceContext);
        priceContext = taxRule.apply(priceContext, pricingRule);


        return new PriceResponse(product.getBasePrice(), priceContext.getUnitPrice(),product.getBasePrice().multiply(BigDecimal.valueOf(request.getQuantity())), priceContext.getTotalPrice(), appliedRuleMapper.toDtoList(priceContext.getAppliedRules()));

    }
}
