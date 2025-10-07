package com.rubioprogram.ecommercepricingengine.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class PriceResponse {
    private BigDecimal initialPrice;
    private BigDecimal finalPrice;
    private List<AppliedRulesDto> appliedRules;
}
