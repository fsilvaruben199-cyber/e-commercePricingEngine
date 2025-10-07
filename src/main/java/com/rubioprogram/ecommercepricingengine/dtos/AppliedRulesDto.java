package com.rubioprogram.ecommercepricingengine.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class AppliedRulesDto {
    private String name;
    private String type;
    private BigDecimal deltaAmount;
    private String description;
}
