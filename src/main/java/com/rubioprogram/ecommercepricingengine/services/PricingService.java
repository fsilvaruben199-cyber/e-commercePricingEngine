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
                .productPrice(product.getBasePrice())
                .initialTotalPrice(product.getBasePrice().multiply(BigDecimal.valueOf(request.getQuantity())))
                .finalTotalPrice(product.getBasePrice().multiply(BigDecimal.valueOf(request.getQuantity())))
                .build();

        priceContext.recalculateTotalPrice();

        var pricingRule = pricingRuleRepository.findById(1L).orElse(null);
        if (pricingRule == null){
            throw new PricingRulesNotFound404Exception();
        }

        priceContext = taxRule.apply(priceContext, pricingRule);

        return new PriceResponse(priceContext.getInitialTotalPrice(), priceContext.getFinalTotalPrice(), appliedRuleMapper.toDtoList(priceContext.getAppliedRules()));

    }
}
