package com.rubioprogram.ecommercepricingengine.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rubioprogram.ecommercepricingengine.exceptions.ErrorProcessingJson500Exception;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class RuleJson {

    /**
     * Convert the json string into a Map<String, String>
     * @param json string with the json we want to extract
     * @return Map<String, String>
     */
    public Map<String, String> convertJsonStringToMap(String json){

        try {
            ObjectMapper mapper = new ObjectMapper();

            return mapper.readValue(json, new TypeReference<Map<String, String>>(){});

        } catch (Exception e) {
            throw new ErrorProcessingJson500Exception();
        }

    }
}
