package com.rubioprogram.ecommercepricingengine.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class PriceResponse {
    private BigDecimal baseUnitPrice;
    private BigDecimal finalUnitPrice;
    private BigDecimal baseTotalPrice;
    private BigDecimal finalTotalPrice;
    private List<AppliedRulesDto> appliedRules;
}
