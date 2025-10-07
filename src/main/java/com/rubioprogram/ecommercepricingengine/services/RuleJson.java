package com.rubioprogram.ecommercepricingengine.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rubioprogram.ecommercepricingengine.entities.PricingRule;
import com.rubioprogram.ecommercepricingengine.exceptions.ErrorProcessingJson500Exception;
import org.springframework.stereotype.Component;

@Component
public class RuleJson {

    public JsonNode extractJson(PricingRule pricingRule){

        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = pricingRule.getConfigJson();

            return mapper.readTree(json);

        } catch (Exception e) {
            throw new ErrorProcessingJson500Exception();
        }

    }
}
