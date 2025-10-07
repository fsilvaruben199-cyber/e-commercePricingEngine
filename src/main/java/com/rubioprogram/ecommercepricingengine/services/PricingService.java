package com.rubioprogram.ecommercepricingengine.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rubioprogram.ecommercepricingengine.dtos.PriceRequest;
import com.rubioprogram.ecommercepricingengine.dtos.PriceResponse;
import com.rubioprogram.ecommercepricingengine.entities.AppliedRule;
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
import java.math.RoundingMode;

@Service
@AllArgsConstructor
public class PricingService {
    private final ProductRepository productRepository;
    private final PricingRuleRepository pricingRuleRepository;
    private final AppliedRuleMapper appliedRuleMapper;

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
                .totalPrice(product.getBasePrice().multiply(BigDecimal.valueOf(request.getQuantity())))
                .build();

        priceContext.setTotalPrice(priceContext.getProductPrice().multiply(BigDecimal.valueOf(priceContext.getQuantity())));

        var pricingRule = pricingRuleRepository.findById(1L).orElse(null);
        if (pricingRule == null){
            throw new PricingRulesNotFound404Exception();
        }

        ObjectMapper mapper = new ObjectMapper();

        String json = pricingRule.getConfigJson();
        try {
            JsonNode node = mapper.readTree(json);
            BigDecimal percentage = new BigDecimal(node.get("percentage").asText());

            var deltaAmount = priceContext.getTotalPrice().multiply(percentage.add(BigDecimal.ONE)).subtract(priceContext.getTotalPrice()).setScale(2, RoundingMode.HALF_DOWN);
            var appliedRule = new AppliedRule(pricingRule.getName(), pricingRule.getType(),deltaAmount , "Taxa 23%");

            priceContext.getAppliedRules().add(appliedRule);
            priceContext.setProductPrice(priceContext.getProductPrice().multiply(percentage.add(BigDecimal.ONE)).setScale(2, RoundingMode.HALF_DOWN));
            priceContext.setTotalPrice(priceContext.getTotalPrice().multiply(percentage.add(BigDecimal.ONE)).setScale(2, RoundingMode.HALF_DOWN));

            return new PriceResponse(priceContext.getTotalPrice().subtract(appliedRule.getDeltaAmount()), priceContext.getTotalPrice(), appliedRuleMapper.toDtoList(priceContext.getAppliedRules()));

        } catch (Exception e) {
            throw new RuntimeException("Erro a processar JSON");
        }
    }
}
